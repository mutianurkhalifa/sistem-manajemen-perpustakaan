- Proyek ini merupakan implementasi konsep Pemrograman Berorientasi Objek (OOP) dalam bahasa Kotlin, berdasarkan UML Class Diagram → Code → Analisis.
Tujuannya untuk menunjukkan penerapan inheritance, abstraction, polymorphism, encapsulation, dan interface dalam konteks sistem perpustakaan sederhana.

- struktur proyek 
com.polman.oop.diagram2code/
│
├── Person.kt          # Kelas abstrak dasar untuk Member dan Librarian
├── MemberLevel.kt     # Enum berisi level keanggotaan (REGULAR, GOLD, PLATINUM)
├── Member.kt          # Subclass Person dengan perhitungan denda
├── Librarian.kt       # Subclass Person untuk pustakawan
├── Loanable.kt        # Interface yang dapat dipinjam (dipakai oleh Book)
├── Book.kt            # Representasi buku yang bisa dipinjam/dikembalikan
└── Main.kt            # Program utama untuk simulasi sistem

🧠 Contoh Output Program
=== SISTEM MANAJEMEN PERPUSTAKAAN ===

1️⃣ Hasil showInfo():
Member[M001]: Mutia Nur Khalifa (Level: GOLD)
Librarian[L001]: Fariz (Staff: STF-01)

2️⃣ Tabel Denda (calculateFee)
DaysLate   REGULAR    GOLD       PLATINUM
0          0          0          0
1          2000       1500       1000
3          6000       4500       3000
10         20000      15000      10000

3️⃣ Simulasi Peminjaman Buku
Book[id=B001, title=Kotlin OOP, author=Polman, year=2023, stock=2/2]
Loan attempt 1 → true
Loan attempt 2 → true
Loan attempt 3 → false (stok habis)
Setelah peminjaman: Book[id=B001, title=Kotlin OOP, author=Polman, year=2023, stock=0/2]

4️⃣ Simulasi Pengembalian Buku
Return 1 → sukses
Return 2 → sukses
Return 3 → ERROR: Tidak dapat mengembalikan, stok sudah penuh (over-capacity)

👩‍💻 Pengembang
Nama: Mutia Nur Khalifa
Kelas: 2AEC1
NIM: 224443016
Jurusan: Teknik Otomasi Manufaktur dan Mekatronika Informatika
Mata Kuliah: Pemrograman Berorientasi Objek (OOP)

