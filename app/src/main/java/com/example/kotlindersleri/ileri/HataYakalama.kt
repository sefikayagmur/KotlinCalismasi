package com.example.kotlindersleri.ileri

fun main() {
    //1.Compile eror (Çalıştırmadan önce)
    val x =10
   // x=300


    //2.Exception:Runtime Eror(Çalıştırma sırasında)
// (uygulamyaı çökerten yapılara deniyor)
    val a =10
    val b =0

    try {
        println("sonuc :${a/b}")
        println("İşlem Tamam")
    }catch (e: Exception){
        println("İkinci sayı sıfır olamaz.")
    }

}