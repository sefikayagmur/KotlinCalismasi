package com.example.kotlindersleri.nesne_tabanli_programlama

class Foksiyonlar {
    // void - geri dönüş olmayan fonksiyonlar
    fun selamla(){
        val sonuc ="Merhaba sefika"
        println(sonuc)
        // bir ckastaki değişkene veya fonkisyona erişebilmemiz için nesne oluşturmamız lazım olusturmaksaulasamayız
    }

    // return - geri dönüş değeri olan
    fun selamla2() : String {
        val sonuc = "Merhaba sefika"
        return sonuc
    }

    // parametre
    fun selamla3(isim: String) {
        val sonuc = "Merhaba $isim"
        println(sonuc)
    }

    fun toplama(sayi1: Int,sayi2: Int): Int{
        val toplam = sayi1 +sayi2
        return toplam
    }

    //Overloading
    fun carp(sayi1: Int,sayi2: Int){
       println("Çarpma : ${sayi1*sayi2}")
    }

    fun carp(sayi1: Double,sayi2: Int){
        println("Çarpma : ${sayi1*sayi2}")
    }
    fun carp(sayi1: Double,sayi2: Double){
        println("Çarpma : ${sayi1*sayi2}")
    }
    fun carp(sayi1: Int,sayi2: Double){
        println("Çarpma : ${sayi1*sayi2}")
    }
}