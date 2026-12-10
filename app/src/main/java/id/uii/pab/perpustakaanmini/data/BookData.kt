package id.uii.pab.perpustakaanmini.data

import id.uii.pab.perpustakaanmini.model.Book
import kotlin.collections.List

// TODO T1: Isi daftar ini dengan minimal 5 book buatan Anda sendiri.
//  - Gunakan data class Book(id, title, author, year, synopsis).
//  - id unik, dimulai dari 1.
//  - year berisi tahun terbit, misalnya 2015.
//  - synopsis cukup satu kalimat.
//  Contoh format satu baris (jangan dipakai apa adanya):
//  Book(1, "Judul Buku", "Nama Penulis", 2015, "Sinopsis singkat buku."),
val dummyBooks: List<Book> = listOf(
    Book(1, "Mtk", "Author 1", 2015, "ini buku MTK"),
    Book(2, "fisika", "Author 2", 2015, "ini buku Fisika"),
    Book(3, "biologi", "Author 3", 2015, "ini buku Biologi"),
    Book(4, "penjas", "author 4", 2015, "ini buku Penjas"),
    Book(5, "Bahasa", "Author 5", 2015, "ini buku Bahasa")
)
