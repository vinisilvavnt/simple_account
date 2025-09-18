package com.ppiflutter.classeseobjetos

class House {
    val numberOfWindows = 2
    var color = "White"
    var isForSale = false

    fun updateColor(newColor: String) {
        if (color != newColor) color = newColor
        else println("color is already $color. New color $newColor not applied")
    }

    override fun toString(): String {
        return "House(numberOfWindows=$numberOfWindows, color='$color', isForSale=$isForSale)"
    }


}

fun main() {
    val myHouse = House()
    println(myHouse)
}