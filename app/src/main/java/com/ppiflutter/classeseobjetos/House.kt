package com.ppiflutter.classeseobjetos

class House(
    val numberOfWindows: Int = 2,
    var color: String = "White",
    var isForSale: Boolean = false,
) {
    var salePrice = 0

    init {
        if (isForSale) salePrice = 1000000
    }

    fun updateColor(newColor: String) {
        if (newColor.lowercase() != color.lowercase()) color = newColor
        else println("color is already $color. New color $newColor not applied")
    }

    fun updateSalePrice(newSalePrice: Int) {
        salePrice = newSalePrice
    }

    override fun toString(): String {
        return "House(" +
                "numberOfWindows=$numberOfWindows, " +
                "color='$color', " +
                "isForSale=$isForSale, " +
                "salePrice=$salePrice" +
                ")"
    }


}

fun main() {
//    val myHouse = House()
//    println(myHouse)
//
//    myHouse.updateColor(newColor = "white")
//    myHouse.updateColor(newColor = "red")
//
//    println(myHouse)

    val myHouse2 = House(isForSale = true)
    println(myHouse2)
    myHouse2.updateSalePrice(800000)
    println(myHouse2)
}