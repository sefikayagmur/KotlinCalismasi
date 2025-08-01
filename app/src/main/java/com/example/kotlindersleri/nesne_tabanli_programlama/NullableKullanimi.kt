package com.example.kotlindersleri.nesne_tabanli_programlama

fun main() {
    // Nullable - Null safety - Optional(Swift)
    var x = "Merhaba"

    //Tanımlama
    var str: String? = null

    //str = "Merhaba"

    //Yöntem1
    println("Yöntem 1 : ${str?.trim()}") //içindeki boşlukları siler.

    //Yöntem 2
    //println("Yöntem 2 : ${str!!.trim()}")
//iki ünlem burası  anlamı null olamaz en kodum güveniyorum

    //Yöntwm 3
    if (str !=null){
        println("Yöntem 3 : ${str.trim()}")
    }else{
        println("Sonuş nulldur")
    }

    //Yöntem 4
    str?.let {
        println("Yöntem 4 : ${it.trim()}")
    }



}