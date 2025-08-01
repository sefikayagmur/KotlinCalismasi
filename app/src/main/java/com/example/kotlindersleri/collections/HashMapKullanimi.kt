package com.example.kotlindersleri.collections

fun main() {
    //Dictionary
    val iller = HashMap<Int, String>()
    iller.put(7,"Antalya")
    iller.put(34,"İstanbul")
    iller[6]="Ankara"
    iller.put(16,"Bursa")

    println(iller)

    println(iller.get(7))

    iller.put(16,"Yeni Bursa")
    println(iller)

    println(iller.size)
    println(iller.isEmpty())

    for ((anahtar,deger)in iller){
        println("$anahtar -> $deger")
    }

    iller.remove(16)
    println(iller)

    iller.clear()
    println(iller)
}