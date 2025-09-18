package com.ppiflutter.classeseobjetos

class House(
    val numberOfWindows: Int = 2,
    var color: String = "White",
    var forSale: Boolean = false,
) {
    constructor(hasGutter: Boolean) : this() {
        println("secondary constructor: hasGutter=$hasGutter")
        gutter = hasGutter
    }

    var salePrice = 0
        set(newSalePrice) {
            if (newSalePrice > 0) field = newSalePrice
        }
    var gutter = false

    init {
        if (forSale) salePrice = 1000000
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
                "isForSale=$forSale, " +
                "salePrice=$salePrice, " +
                (if (gutter) "has gutter" else "doesn't have gutter") +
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

//    val myHouse2 = House(forSale = true)
//    println(myHouse2)
//    myHouse2.updateSalePrice(800000)
//    println(myHouse2)

//    val myHouse3 = House(hasGutter = true)
//    println(myHouse3)

    val myHouse4 = House()
    myHouse4.color = "red"

}