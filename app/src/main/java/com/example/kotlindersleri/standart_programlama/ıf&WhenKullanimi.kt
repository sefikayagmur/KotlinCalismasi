package com.example.kotlindersleri.standart_programlama

fun main() {
   val yas = 19
   val isim ="Yağmur"

   if (yas >= 18){//swift : if yas >= {   }
       println("Reşitsiniz")
   }else {
       println("Reşit değilsiniz")
   }

    if(isim == "Yağmur"){
        println("Merhaba Yağmur")
    }else if(isim =="Şefika"){
        println("Merhaba Şefika")
    }else{
        println("Tanınmayan kişi")
    }

    val ka = "admin"
    val s = 12345

    if (ka == "admin"&& s == 12345){
        println("Hosgeldiniz")
    }else{
        println("Hatalı Giriş")
    }

    val sayi = 11

    if (sayi == 10 || sayi == 20 ) {
        println("Sayı 10 veye 20dir ")
    }else{
        println("Sayı 10 veya 20 değildir")
    }

    //when : switch
    val gun = 3

    when(gun){
        1 -> println("pazartesi")
        2 -> println("salı")
        3 -> println("çarşamba")
        4 -> println("perşembe")
        5 -> println("cuma")
        6 -> println("cumartesi")
        7 -> println("pazar")
        else -> println("Böyle bir gün yok")
    }

}