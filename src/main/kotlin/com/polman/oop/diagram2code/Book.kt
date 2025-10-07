package com.polman.oop.diagram2code

class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: Int,
    val totalCount: Int
) : Loanable {

    private var availableCount: Int = totalCount

    init {
        require(id.isNotBlank()) { "ID tidak boleh kosong" }
        require(title.isNotBlank()) { "Judul tidak boleh kosong" }
        require(author.isNotBlank()) { "Author tidak boleh kosong" }
        require(year in 1400..2100) { "year harus antara 1400 dan 2100" } // ✅ Ini yang diubah
        require(totalCount >= 0) { "Total count harus >= 0" }
        availableCount = totalCount
    }

    fun inStock(): Boolean {
        return availableCount > 0
    }

    override fun loan(to: Member): Boolean {
        return if (inStock()) {
            availableCount--
            true
        } else {
            false
        }
    }

    fun returnOne() {
        if (availableCount == totalCount) {
            throw IllegalArgumentException("Tidak dapat mengembalikan, stok sudah penuh (over-capacity)")
        }
        availableCount++
    }

    fun available(): Int {
        return availableCount
    }

    fun info(): String {
        return "Book[id=$id, title=$title, author=$author, year=$year, stock=$availableCount/$totalCount]"
    }
}
