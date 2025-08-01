package com.example.kotlindersleri.collections

fun main() {
    val meyveler  = HashSet<String>()
//içeriği karıştırıyor
    meyveler.add("Elma")
    meyveler.add("Kiraz")
    meyveler.add("Muz")
    println(meyveler)

    meyveler.add("Amasya Elma")
    println(meyveler)

    println(meyveler.elementAt(1))
    println(meyveler.size)
    println(meyveler.isEmpty)

    for (m in meyveler){
        println("sonuc : $m")
    }

    for ((i,m)in meyveler.withIndex()){
        println("$i.->$m")
    }

    meyveler.remove("Elma")//içerik bazlı silme
    println(meyveler)

    meyveler.clear()//Temizleme
    println(meyveler)
}