package com.example.kotlindersleri.collections

fun main() {
    //Tanımlama
    val sayilar = ArrayList<Int>()
    val meyveler = ArrayList<String>()

    //Veri Ekleme
    meyveler.add("Elma")//0.index
    meyveler.add("Muz")//1.index
    meyveler.add("Kiraz")//2.index
    println(meyveler)

    //Güncelleme
    meyveler[1]="Yeni Muz"
    println(meyveler)

    //Insert
    meyveler.add(1,"Portakal")
    println(meyveler)

    //Okuma işlemi
    println(meyveler[3])
    println(meyveler.get(2))

    println("Boyut : ${meyveler.size}")
    println("Boyut : ${meyveler.count()}")
    println("Boş kontrol : ${meyveler.isEmpty()}")
    println("İçeriyor mu : ${meyveler.contains("Kiraz")}")

    meyveler.reverse()//terse çevirir
    println(meyveler)

    meyveler.sort()//sıralama yapar
    println(meyveler)

    for (meyve in meyveler){
        println("Sonuç :$meyve")
    }

    for((indeks,meyve)in meyveler.withIndex()){//enumareted()
        println("$indeks. -> $meyve")
    }

    meyveler.removeAt(2)//indexteki veriyi silme
    println(meyveler)

    meyveler.clear()//komple temizler
    println(meyveler)

}