package com.example.kotlindersleri.nesne_tabanli_programlama

fun main() {
    //nesne oluşturma
    val bmw = Araba("Kırmızı",0,false)

    // okuma
    bmw.bilgiAl()

    //veri atama
    bmw.renk ="Mavi"
    bmw.hiz =10
    bmw.calisiyorMu = true

  bmw.bilgiAl()
    bmw.durdur()
    bmw.bilgiAl()
    bmw.calistir()
    bmw.bilgiAl()
    bmw.hizlan(50)
    bmw.bilgiAl()
    bmw.yavasla(15)
    bmw.bilgiAl()

    val sahin = Araba("Beyaz",100,true)

sahin.bilgiAl()
}