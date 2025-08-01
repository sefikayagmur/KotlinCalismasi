package com.example.kotlindersleri.nesne_tabanli_programlama

fun main() {
    val f = Foksiyonlar()

    f.selamla()

    val gelenSonuc= f.selamla2()
    println("Gelen Sonuç : $gelenSonuc")

    f.selamla3("Mercan")

    val gelenToplam = f.toplama(10,20)
    println("Gelen Toplam : $gelenToplam")



}