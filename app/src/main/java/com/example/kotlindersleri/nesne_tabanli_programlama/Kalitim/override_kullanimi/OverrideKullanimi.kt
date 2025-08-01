package com.example.kotlindersleri.nesne_tabanli_programlama.Kalitim.override_kullanimi

fun main() {
    val hayvan= Hayvan()
    val memeli = Memeli()
    val kedi = Kedi()
    val köpek = Köpek()

    hayvan.sesCikar()//Kalıtım yok,kendi sınıfına erişti
    memeli.sesCikar()//Kalıtım var, üst sınıfın metodunu kullandı
    kedi.sesCikar()//Kalıtım var ,kendş metodunu kullandı
    köpek.sesCikar()//Kalıtım var ,kendş metodunu kullandı
}