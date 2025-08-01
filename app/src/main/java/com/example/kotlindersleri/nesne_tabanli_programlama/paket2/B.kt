package com.example.kotlindersleri.nesne_tabanli_programlama.paket2

import com.example.kotlindersleri.nesne_tabanli_programlama.paket1.A

class B :A() {
    fun fonksiyon(){
        val nesne = A()

        println(publicDegisken)
        println(internalDegisken)
        println(varsayilanDegisken)
        println(protectedDegisken)


    }
}