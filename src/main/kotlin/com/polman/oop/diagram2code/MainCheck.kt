package com.polman.oop.diagram2code

fun main(){

//    println("=== TEMPLATE OOP: Lengkapi TODO di kelas-kelas terlebih dahulu ===")
//
//    val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
//    val m2 = Member("M002", "Budi", MemberLevel.PLATINUM)
//    val lib = Librarian("L001", "Sari", "LIB-777")
//    println(m1.showInfo())
//    println(m2.showInfo())
//    println(lib.showInfo())
//
//    m1.name = "  Ani Putri  "
//    println("Nama m1: '${m1.name}'")
//
//    println("Fee REGULAR (3 hari): ${m1.calculateFee(3)}")
//    println("Fee PLATINUM (3 hari): ${m2.calculateFee(3)}")
//    println("Fee Librarian (3 hari): ${lib.calculateFee(0)}")
//
//    val b1 = Book("B001", "Clean Code", "Robert C. Martin", 2008, 2)
//    println(b1.info())
//    println("loan(m1) = ${b1.loan(m1)} -> stok=${b1.available()}")
//    println("loan(m2) = ${b1.loan(m2)} -> stok=${b1.available()}")
//    println("loan(m1) (habis) = ${b1.loan(m1)} -> stok=${b1.available()}")
//    b1.returnOne()
//    println("Setelah returnOne -> stok=${b1.available()}")
//    try {
//        b1.returnOne()
//    } catch (e: IllegalArgumentException){
//        println("OK: exception over-capacity -> ${e.message}")
//    }
//

    // STUDI KASUS 1 : REGISTRASI PERAN & INFORMASI DASAR

//    println("STUDI KASUS 1 : REGISTRASI PERAN & INFORMASI DASAR")
//    val m1 = Member("M005", "Mutia", MemberLevel.PLATINUM)
//    val m2 = Member("M006", "Arlisya", MemberLevel.GOLD)
//    val lib = Librarian("L002", "Nutri", "LIB-101")
//
//    println(m1.showInfo())
//    println(m2.showInfo())
//    println(lib.showInfo())
//
//    m1.name = " Mutia "
//    println("Nama m1: '${m1.name}'")
//
//    try {
//        val invalid = Member("M999", "   ", MemberLevel.REGULAR)
//        println("GAGAL: Harusnya throw exception!")
//    } catch (e: IllegalArgumentException) {
//        println("BERHASIL menangkap exception: ${e.message}")
//    }

    // STUDI KASUS 2 : DENDA POLIMORFIK

//    println("STUDI KASUS 2 : DENDA POLIMORFIK")
//
//    val regular = Member("M001", "Ani", MemberLevel.REGULAR)
//    val gold = Member("M002", "Budi", MemberLevel.GOLD)
//    val platinum = Member("M003", "Citra", MemberLevel.PLATINUM)
//    val lib = Librarian("L001", "Sari", "LIB-777")
//
//    // Test berbagai daysLate
//    val testDays = listOf(0, 1, 3, 10)
//
//    testDays.forEach { days ->
//        println("=== Hari keterlambatan: $days ===")
//        println("REGULAR: ${regular.calculateFee(days)}")
//        println("GOLD: ${gold.calculateFee(days)}")
//        println("PLATINUM: ${platinum.calculateFee(days)}")
//        println("Librarian: ${lib.calculateFee(days)}")
//    }

    // STUDI KASUS 3 : PRMINJAMAN BUKU

//    println("STUDI KASUS 3 : PEMINJAMAN BUKU")
//    val b1 = Book("B001", "Clean Code", "Martin", 2008, 2) // total=2
//    val b2 = Book("B002", "Refactoring", "Fowler", 1999, 1) // total=1
//    val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
//
//    // b1: dipinjam sampai habis
//    println("b1 stok awal: ${b1.available()}, inStock: ${b1.inStock()}")
//    println("Pinjam 1: ${b1.loan(m1)} -> stok: ${b1.available()}")
//    println("Pinjam 2: ${b1.loan(m1)} -> stok: ${b1.available()}")
//    println("Pinjam 3 (habis): ${b1.loan(m1)} -> stok: ${b1.available()}")
//
//    // b2: dipinjam sekali langsung habis
//    println("\nb2 stok awal: ${b2.available()}, inStock: ${b2.inStock()}")
//    println("Pinjam 1: ${b2.loan(m1)} -> stok: ${b2.available()}, inStock: ${b2.inStock()}")

//      STUDI KASUS 4 : PENGEMBALIAN & OVER-CAPACITY
//
//    println("STUDI KASUS 4 : PENGEMBALIAN & OVER-CAPACITY")
//    val book = Book("B001", "Clean Code", "Martin", 2008, 2) // total=2
//    val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
//
//    // Pinjam 2x sampai habis
//    book.loan(m1)
//    book.loan(m1)
//    println("Stok setelah dipinjam 2x: ${book.available()}") // 0
//
//    // Return 1x
//    book.returnOne()
//    println("Stok setelah return 1x: ${book.available()}") // 1
//
//    // Return 2x (stok penuh)
//    book.returnOne()
//    println("Stok setelah return 2x: ${book.available()}") // 2
//
//    // Return 3x (over-capacity, harus throw exception!)
//    try {
//        book.returnOne()
//        println("❌ GAGAL: Harusnya throw exception!")
//    } catch (e: IllegalArgumentException) {
//        println("✅ BERHASIL tangkap over-capacity: ${e.message}")
//    }
//
//    // Cek invariant
//    println("Invariant OK: 0 ≤ ${book.available()} ≤ ${book.totalCount}")

    //  STUDI KASUS 5 : LAPORAN RINGKAS & KONSISTENSI

    println("STUDI KASUS 5 : LAPORAN RINGKAS & KONSISTENSI")

    val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
    val m2 = Member("M002", "Budi", MemberLevel.GOLD)
    val lib = Librarian("L001", "Sari", "LIB-777")
    val b1 = Book("B001", "Clean Code", "Martin", 2008, 2)
    val b2 = Book("B002", "Refactoring", "Fowler", 1999, 1)

    b1.loan(m1)
    b1.loan(m2)
    b2.loan(m1)

    println("=== PERSONS ===")
    println(m1.showInfo())
    println(m2.showInfo())
    println(lib.showInfo())

    println("\n=== BOOKS ===")
    println(b1.info())
    println(b2.info())
}
