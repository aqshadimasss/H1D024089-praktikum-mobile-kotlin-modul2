package com.pemmob.aqsha.data.dummy

import com.pemmob.aqsha.data.model.Category
import com.pemmob.aqsha.data.model.Product

object DummyData {
    val categories = listOf(
        Category(id = 1, name = "Makanan", description = "Aneka Makanan Lokal", products_count = 5),
        Category(id = 2, name = "Minuman", description = "Minuman Segar", products_count = 5),
        Category(id = 3, name = "Kerajinan", description = "Kerajinan Tangan", products_count = 5)
    )

    val products = listOf(
        Product(id = 1, category_id = 1, category = categories[0], name = "Kripik Singkong", description = "Kripik Gurih", price = 15000.0, stock = 20, img = "dummy_product"),
        Product(id = 2, category_id = 1, category = categories[0], name = "Mendoan", description = "Tempe Asli Tradisional", price = 20000.0, stock = 15, img = "dummy_product"),
        Product(id = 3, category_id = 1, category = categories[0], name = "Sale Pisang", description = "Manis Legit", price = 25000.0, stock = 10, img = "dummy_product"),
        Product(id = 4, category_id = 1, category = categories[0], name = "Getuk Goreng", description = "Getuk Khas", price = 30000.0, stock = 40, img = "dummy_product"),
        Product(id = 5, category_id = 1, category = categories[0], name = "Nopia", description = "Bahan Isi Gula Merah", price = 25000.0, stock = 20, img = "dummy_product"),

        Product(id = 6, category_id = 2, category = categories[1], name = "Es Badeg", description = "Segar Alami", price = 5000.0, stock = 50, img = "dummy_product"),
        Product(id = 7, category_id = 2, category = categories[1], name = "Kopi Banyumas", description = "Kopi Lokal", price = 15000.0, stock = 30, img = "dummy_product"),
        Product(id = 8, category_id = 2, category = categories[1], name = "Wedang Jahe", description = "Hangat di Badan", price = 10000.0, stock = 20, img = "dummy_product"),
        Product(id = 9, category_id = 2, category = categories[1], name = "Teh Poci", description = "Teh Wangi", price = 12000.0, stock = 25, img = "dummy_product"),
        Product(id = 10, category_id = 2, category = categories[1], name = "Jamu Beras Kencur", description = "Sehat Badan", price = 10000.0, stock = 40, img = "dummy_product"),

        Product(id = 11, category_id = 3, category = categories[2], name = "Batik Banyumasan", description = "Khas Batik", price = 150000.0, stock = 10, img = "dummy_product"),
        Product(id = 12, category_id = 3, category = categories[2], name = "Sandal Bandol", description = "Awet Kuat", price = 35000.0, stock = 20, img = "dummy_product"),
        Product(id = 13, category_id = 3, category = categories[2], name = "Sapu Glagah", description = "Sapu Lantai", price = 25000.0, stock = 50, img = "dummy_product"),
        Product(id = 14, category_id = 3, category = categories[2], name = "Kentongan Bambu", description = "Kentongan Seni", price = 75000.0, stock = 5, img = "dummy_product"),
        Product(id = 15, category_id = 3, category = categories[2], name = "Peci Rajut", description = "Rajutan Rapih", price = 40000.0, stock = 15, img = "dummy_product")
    )
}