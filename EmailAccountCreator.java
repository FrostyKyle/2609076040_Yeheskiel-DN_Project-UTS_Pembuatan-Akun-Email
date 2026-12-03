import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Base64;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Program pembuatan akun email (konsol) - versi lengkap.
 * Nomor komentar [n] sama dengan nomor langkah pada algoritma & flowchart.
 */
public class EmailAccountCreator {

    private static final String DOMAIN = "@mail.com";
    private static final Path DB_FILE = Paths.get("akun_email.csv");
    private static final int MIN_AGE = 13;      // usia minimal pendaftar
    private static final int MAX_OTP_TRIES = 3; // batas percobaan OTP

    // Username: diawali huruf kecil, 6-30 karakter, hanya a-z, 0-9, titik, underscore
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-z][a-z0-9._]{5,29}$");
    // Nomor HP: diawali 08, total 10-13 digit
    private static final Pattern PHONE_PATTERN = Pattern.compile("^08\\d{8,11}$");
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);

    private static final Scanner input = new Scanner(System.in);

    // ---------- Validasi ----------

    static boolean isUsernameValid(String u) {
        return USERNAME_PATTERN.matcher(u).matches();
    }

    // Mengembalikan pesan kesalahan, atau null jika password sudah kuat
    static String checkPassword(String p) {
        if (p.length() < 8) return "Minimal 8 karakter.";
        if (!p.matches(".*[A-Z].*")) return "Harus memuat huruf besar.";
        if (!p.matches(".*[a-z].*")) return "Harus memuat huruf kecil.";
        if (!p.matches(".*\\d.*")) return "Harus memuat angka.";
        if (!p.matches(".*[^A-Za-z0-9].*")) return "Harus memuat simbol (contoh: ! @ # $).";
        return null;
    }

    // Mengembalikan tanggal, atau null jika format salah / tanggal tidak ada / di masa depan
    static LocalDate parseDate(String s) {
        try {
            LocalDate d = LocalDate.parse(s, DATE_FORMAT);
            return d.isAfter(LocalDate.now()) ? null : d;
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    // ---------- Database sederhana (file CSV) ----------
    // Format baris: nama,tglLahir,username,email,noHp,salt,hash

    static Set<String> loadUsernames() {
        Set<String> usernames = new HashSet<>();
        if (!Files.exists(DB_FILE)) {
            return usernames;
        }
        try {
            List<String> lines = Files.readAllLines(DB_FILE, StandardCharsets.UTF_8);
            for (String line : lines) {
                String[] cols = line.split(",");
                if (cols.length >= 3) {
                    usernames.add(cols[2]);
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca database: " + e.getMessage());
        }
        return usernames;
    }

    static boolean saveAccount(String name, LocalDate birth, String username,
                               String phone, String salt, String hash) {
        String line = String.join(",", name, birth.format(DATE_FORMAT), username,
                username + DOMAIN, phone, salt, hash) + System.lineSeparator();
        try {
            Files.write(DB_FILE, line.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            return true;
        } catch (IOException e) {
            System.out.println("  [!] Gagal menyimpan akun: " + e.getMessage());
            return false;
        }
    }

    // ---------- Keamanan ----------

    static String generateSalt() {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    static String hashPassword(String password, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest((salt + password).getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 tidak tersedia", e);
        }
    }

    // ---------- Input pengguna ----------

    // [3]-[4]
    static String readName() {
        while (true) {
            System.out.print("Nama lengkap: ");
            String name = input.nextLine().trim().replace(",", " ");
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("  [!] Nama tidak boleh kosong.");
        }
    }

    // [5]-[7] : mengembalikan null jika usia di bawah batas (pendaftaran dibatalkan)
    static LocalDate readBirthDate() {
        while (true) {
            System.out.print("Tanggal lahir (dd-MM-yyyy): ");
            LocalDate birth = parseDate(input.nextLine().trim());
            if (birth == null) {
                System.out.println("  [!] Tanggal tidak valid.");
                continue;
            }
            if (Period.between(birth, LocalDate.now()).getYears() < MIN_AGE) {
                System.out.println("  [!] Usia minimal pendaftar " + MIN_AGE + " tahun.");
                return null;
            }
            return birth;
        }
    }

    // [8]-[10]
    static String readUsername(Set<String> existing) {
        while (true) {
            System.out.print("Username (6-30 karakter, huruf kecil/angka/./_): ");
            String username = input.nextLine().trim().toLowerCase();
            if (!isUsernameValid(username)) {
                System.out.println("  [!] Format username tidak valid.");
            } else if (existing.contains(username)) {
                System.out.println("  [!] Username sudah dipakai, coba yang lain.");
            } else {
                return username;
            }
        }
    }

    // [12]-[16]
    static String readPassword(String username) {
        while (true) {
            System.out.print("Password: ");
            String pass = input.nextLine();

            String error = checkPassword(pass);
            if (error != null) {
                System.out.println("  [!] Password lemah. " + error);
                continue;
            }
            if (pass.toLowerCase().contains(username)) {
                System.out.println("  [!] Password tidak boleh mengandung username.");
                continue;
            }

            System.out.print("Ulangi password: ");
            if (pass.equals(input.nextLine())) {
                return pass;
            }
            System.out.println("  [!] Konfirmasi password tidak cocok.");
        }
    }

    // [17]-[18]
    static String readPhone() {
        while (true) {
            System.out.print("Nomor HP (contoh 081234567890): ");
            String phone = input.nextLine().trim();
            if (PHONE_PATTERN.matcher(phone).matches()) {
                return phone;
            }
            System.out.println("  [!] Nomor HP tidak valid.");
        }
    }

    // [19]-[22] : true jika OTP benar, false jika percobaan habis
    static boolean verifyOtp(String phone) {
        String otp = String.format("%06d", new SecureRandom().nextInt(1_000_000));
        int tries = 0;                                                    // [19]
        System.out.println("  (Simulasi SMS) Kode OTP ke " + phone + ": " + otp);

        while (true) {
            System.out.print("Masukkan kode OTP: ");                      // [20]
            String code = input.nextLine().trim();
            tries++;

            if (code.equals(otp)) {                                       // [21]
                return true;
            }
            System.out.println("  [!] Kode OTP salah.");
            if (tries >= MAX_OTP_TRIES) {                                 // [22]
                System.out.println("  [!] Verifikasi gagal, percobaan habis.");
                return false;
            }
        }
    }

    // [23]-[25]
    static boolean agreeToTerms() {
        System.out.println("\n--- Syarat & Ketentuan ---");
        System.out.println("1. Anda bertanggung jawab atas keamanan akun Anda.");
        System.out.println("2. Dilarang menggunakan akun untuk spam atau penipuan.");
        System.out.println("3. Data Anda disimpan sesuai kebijakan privasi layanan.");
        System.out.print("Apakah Anda setuju? (y/n): ");
        return input.nextLine().trim().equalsIgnoreCase("y");
    }

    // ---------- Program utama ----------

    static void run() {
        Set<String> existing = loadUsernames();                           // [2]

        String name = readName();                                         // [3]-[4]

        LocalDate birth = readBirthDate();                                // [5]-[7]
        if (birth == null) {
            return;
        }

        String username = readUsername(existing);                         // [8]-[10]
        System.out.println("  Alamat email Anda: " + username + DOMAIN);  // [11]

        String password = readPassword(username);                         // [12]-[16]

        String phone = readPhone();                                       // [17]-[18]
        if (!verifyOtp(phone)) {                                          // [19]-[22]
            return;
        }

        if (!agreeToTerms()) {                                            // [23]-[25]
            System.out.println("Pendaftaran dibatalkan karena syarat tidak disetujui.");
            return;
        }

        String salt = generateSalt();                                     // [26]
        String hash = hashPassword(password, salt);                       // [27]

        if (saveAccount(name, birth, username, phone, salt, hash)) {      // [28]-[29]
            System.out.println("\nAkun berhasil dibuat!");                // [30]
            System.out.println("Nama  : " + name);
            System.out.println("Email : " + username + DOMAIN);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== PEMBUATAN AKUN EMAIL ===");               // [1]
        run();
        input.close();                                                    // [31]
    }
}
