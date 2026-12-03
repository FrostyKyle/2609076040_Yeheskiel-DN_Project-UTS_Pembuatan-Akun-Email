# 2609076040_Yeheskiel-DN_Project-UTS_Pembuatan-Akun-Email
Program Pembuatan Akun Email
Nama: Yeheskiel Driobalanop Ngindra
NIM: 2609076040
Prodi: Teknik Elektro
Studi Kasus

Sebuah perusahaan penyedia layanan email bernama mail.com berencana membuka layanan pendaftaran akun baru bagi masyarakat umum. Perusahaan ini ingin sistem pendaftarannya berjalan aman, teratur, dan mampu menyaring data yang tidak layak sebelum akun dibuat. Untuk itu, pihak perusahaan meminta dibuatkan rancangan proses pendaftaran yang jelas dan dapat langsung diimplementasikan menjadi program. Pendaftaran dilakukan melalui antarmuka teks, dan setiap calon pengguna diminta mengisi nama lengkap, tanggal lahir, username, password, dan nomor HP secara berurutan.

Pada tahap pertama, sistem membaca daftar username yang sudah tersimpan di database untuk digunakan sebagai pembanding. Calon pengguna kemudian mengisi nama lengkap. Jika kolom nama dibiarkan kosong, sistem menampilkan pesan kesalahan dan meminta pengisian ulang. Selanjutnya calon pengguna mengisi tanggal lahir dengan format hari-bulan-tahun. Sistem menolak tanggal yang formatnya salah, tanggal yang tidak ada di kalender, maupun tanggal yang berada di masa depan. Jika tanggal valid tetapi usia pendaftar kurang dari 13 tahun, proses pendaftaran dibatalkan karena layanan hanya diperuntukkan bagi pengguna dengan usia minimal tersebut.

Tahap berikutnya adalah penentuan username. Username harus diawali huruf kecil, terdiri atas 6 sampai 30 karakter, dan hanya boleh memuat huruf kecil, angka, titik, atau garis bawah. Sistem juga memeriksa apakah username tersebut sudah ada di daftar username yang tersimpan. Jika format salah atau username sudah dipakai, pengguna diminta memasukkan username lain sampai memenuhi syarat. Setelah username diterima, sistem menampilkan alamat email lengkap, yaitu username yang digabung dengan domain layanan. Setelah itu pengguna membuat password yang harus memiliki minimal 8 karakter dengan kombinasi huruf besar, huruf kecil, angka, dan simbol, serta tidak boleh memuat username. Password kemudian diketik ulang sebagai konfirmasi dan harus sama persis dengan yang pertama. Jika salah satu syarat tidak terpenuhi, pengguna kembali diminta membuat password.

Pada tahap verifikasi, pengguna memasukkan nomor HP yang diawali angka 08 dan terdiri atas 10 sampai 13 digit. Sistem lalu membuat kode OTP enam digit secara acak dan mengirimkannya ke nomor tersebut. Pengguna diberi kesempatan paling banyak tiga kali untuk memasukkan kode yang benar. Apabila ketiganya salah, verifikasi dinyatakan gagal dan pendaftaran dibatalkan. Jika verifikasi berhasil, pengguna diminta membaca dan menyetujui syarat dan ketentuan layanan. Penolakan terhadap syarat dan ketentuan juga mengakibatkan pendaftaran dibatalkan.

Pada tahap akhir, demi menjaga keamanan data, password tidak disimpan dalam bentuk aslinya. Sistem membuat salt acak, menggabungkannya dengan password, lalu mengubahnya menjadi nilai hash menggunakan algoritma SHA-256. Data berupa nama, tanggal lahir, username, alamat email, nomor HP, salt, dan hash selanjutnya disimpan ke database. Jika penyimpanan berhasil, sistem menampilkan pemberitahuan bahwa akun berhasil dibuat beserta nama dan alamat emailnya. Jika penyimpanan gagal, sistem menampilkan pesan kegagalan dan proses berakhir tanpa membuat akun.

Permasalahan yang harus diselesaikan adalah bagaimana menyusun seluruh aturan tersebut menjadi algoritma yang berurutan, lengkap, dan tidak ambigu, termasuk setiap percabangan keputusan, perulangan saat data salah, dan jalur pembatalan. Algoritma tersebut kemudian digambarkan dalam flowchart agar alurnya mudah ditelusuri, lalu diimplementasikan ke dalam program Java yang berjalan sesuai rancangan.

Latar Belakang

Perkembangan teknologi informasi telah mengubah cara manusia berkomunikasi, bekerja, dan belajar. Salah satu sarana komunikasi digital yang paling luas penggunaannya adalah surat elektronik atau email. Email dipakai untuk mengirim tugas dan laporan, melamar pekerjaan, berkorespondensi secara resmi, hingga menerima informasi penting dari instansi. Selain sebagai alat komunikasi, email juga berfungsi sebagai identitas digital. Hampir semua layanan daring, seperti media sosial, marketplace, aplikasi perbankan, dan platform pembelajaran, mensyaratkan calon penggunanya memiliki alamat email aktif untuk mendaftar dan memulihkan akun. Dengan peran sepenting itu, proses pembuatan akun email tidak boleh dirancang sembarangan.

Proses pembuatan akun email tampak sederhana bagi pengguna, tetapi di balik layar terdapat banyak aturan yang harus dipenuhi. Setiap data yang dimasukkan harus diperiksa kebenaran dan kesesuaian formatnya. Nama tidak boleh kosong, tanggal lahir harus benar-benar ada dan sesuai dengan batas usia pengguna, dan nomor telepon harus berformat benar. Username tidak boleh sama dengan milik pengguna lain karena setiap alamat email harus unik. Dari sisi keamanan, password harus cukup kuat, tidak mudah ditebak, dan tidak boleh disimpan dalam bentuk teks asli agar data pengguna tetap aman jika terjadi kebocoran. Kesalahan dalam merancang tahapan ini dapat menyebabkan akun ganda, data tidak valid, bahkan celah penyalahgunaan akun oleh pihak yang tidak bertanggung jawab.

Karena banyaknya aturan dan percabangan keputusan tersebut, sebuah program tidak dapat langsung ditulis tanpa perencanaan. Pemrogram perlu lebih dulu menyusun algoritma, yaitu urutan langkah penyelesaian masalah yang tersusun secara logis, jelas, dan berhingga. Algoritma yang baik memastikan setiap kemungkinan, baik data yang benar maupun salah, sudah dipikirkan sejak awal. Agar lebih mudah dipahami, algoritma dilengkapi flowchart yang menggambarkan alur proses secara visual menggunakan simbol dan garis penghubung. Flowchart membantu menelusuri jalannya program, menemukan kekeliruan logika sebelum penulisan kode, dan memudahkan orang lain memahami rancangan tanpa harus membaca kode program.

Berdasarkan hal tersebut, pada tugas ini dilakukan perancangan algoritma dan flowchart untuk proses pembuatan akun email, kemudian rancangan tersebut diimplementasikan menjadi program berbahasa Java berbasis konsol. Java dipilih karena merupakan bahasa pemrograman berorientasi objek yang banyak dipelajari, memiliki pustaka standar yang lengkap untuk pengolahan teks, tanggal, dan keamanan, serta dapat dijalankan di berbagai sistem operasi. Dengan menyelesaikan kasus ini, diharapkan penulis dapat memahami keterkaitan antara perancangan algoritma, penyajian flowchart, dan implementasi program, serta menerapkan konsep percabangan, perulangan, fungsi, validasi masukan, dan penyimpanan data dalam satu permasalahan yang nyata.

Algoritma:

1. Mulai.
2. Baca semua username dari database, simpan ke daftarUsername.
3. Masukkan nama lengkap.
4. Jika nama kosong, tampilkan pesan, lalu kembali ke langkah 3.
5. Masukkan tanggal lahir.
6. Jika tanggal tidak valid, tampilkan pesan, lalu kembali ke langkah 5.
7. Jika usia kurang dari USIA_MIN, tampilkan pesan, lalu lanjut ke langkah 31.
8. Masukkan username, lalu ubah ke huruf kecil.
9. Jika username tidak valid, tampilkan pesan, lalu kembali ke langkah 8.
10. Jika username ada di daftarUsername, tampilkan pesan, lalu kembali ke langkah 8.
11. Tampilkan alamat email, yaitu username + DOMAIN.
12. Masukkan password.
13. Jika password tidak kuat, tampilkan pesan, lalu kembali ke langkah 12.
14. Jika password berisi username, tampilkan pesan, lalu kembali ke langkah 12.
15. Masukkan konfirmasi password.
16. Jika password tidak sama dengan konfirmasi, tampilkan pesan, lalu kembali ke langkah 12.
17. Masukkan nomor HP.
18. Jika nomor HP tidak valid, tampilkan pesan, lalu kembali ke langkah 17.
19. Buat OTP 6 digit acak, kirim ke nomor HP, dan set percobaan = 0.
20. Masukkan kode OTP, lalu percobaan = percobaan + 1.
21. Jika kode OTP benar, lanjut ke langkah 23. Jika salah, tampilkan pesan, lalu lanjut ke langkah 22.
22. Jika percobaan < MAKS_OTP, kembali ke langkah 20. Jika tidak, tampilkan pesan verifikasi gagal, lalu lanjut ke langkah 31.
23. Tampilkan syarat & ketentuan.
24. Masukkan persetujuan (y/n).
25. Jika tidak setuju, tampilkan pesan pembatalan, lalu lanjut ke langkah 31.
26. Buat salt acak.
27. Hitung hash = SHA-256(salt + password).
28. Simpan nama, tanggal lahir, username, email, nomor HP, salt, dan hash ke database.
29. Jika penyimpanan tidak berhasil, tampilkan pesan gagal, lalu lanjut ke langkah 31.
30. Tampilkan "Akun berhasil dibuat" beserta nama dan alamat email.
31. Selesai.

<img width="801" height="2452" alt="image" src="https://github.com/user-attachments/assets/c94c624c-8fd2-4af1-91a8-fc8c6dd8f5c5" />
