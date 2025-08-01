package com.example.kotlindersleri.degiskenler

fun main() {
    var ogrenciAdi ="Yagmur"
    var ogrenciYas = 21
    var ogrenciBoy = 1.63
    var ogrenciBasharf = "Y"
    var ogrenciDevamEdiyorMu = true

    println(ogrenciAdi)
    println(ogrenciYas)
    println(ogrenciBoy)
    println(ogrenciBasharf)
    println(ogrenciDevamEdiyorMu)

    var urun_id : Int =3416
    var urun_adi : String ="Macbook Pro"
    var urun_adet : Int = 100
    var urun_fiyat : Double =42999.99
    var urun_tedarikci : String = "Apple"

    println("Ürün id : $urun_id")
    println("Ürün adı : $urun_adi")
    println("Ürün adet : $urun_adet")
    println("Ürün fiyat : $urun_fiyat ₺")
    println("Ürün tedarikçi : $urun_tedarikci")

    var a = 10
    var b = 20

    println("$a * $b : ${ a*b }")

    // Sabitler - Constant
    //val(Kotlin) - let(Swift) - final(Java)
    var sayi = 30
    println(sayi)
    sayi=100
    println(sayi)
    // var ifadesi tanımlandıktan sonra değiştirebiliriz

    val numara = 40
    println(numara)
    // numaraya 40 değerini kullandım ve daha sonra değerini değiştiremem hata alırım.

    // Tür dönüşümü - Type Casting
    //bir ara yüzde birşeyler göstereceksem bu string olması gerekiyor
    val i = 42
    val d = 78.95

    //1.sayısaldan sayısala dönüşüm
    val sonuc1 = i.toDouble()
    val sonuc2 = d.toInt()// sayısaldan sayısala çevrilirken veri kaybına uğrayabilir bu yüzden tehliklidir  dikkat edilmesi lazım
    println(sonuc1)
    println(sonuc2)

    //2.sayısaldan metine dönüşüm
    val sonuc3 =i.toString()
    val sonuc4 =d.toString()
    println(sonuc3)
    println(sonuc4)

    //3.metinden sayısala dönüşüm
    val yazi ="67.54"

    val sonuc5 = yazi.toDoubleOrNull()
    println(sonuc5)

    if(sonuc5 != null){
        println(sonuc5)
    }else{
        println("Dönüşüm hatası oluştu ve sayınızı kontrol ediniz")
    }

    sonuc5?.let{
        println(it)
    }


    // exception uygulama çökmesi hatası


}