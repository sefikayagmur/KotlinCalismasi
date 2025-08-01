package com.example.kotlindersleri.nesne_tabanli_programlama.paket1

open class A {
    var varsayilanDegisken = 1
    public var publicDegisken = 2 //her yerden erişilebilir
    private var privateDegisken = 3 //sadece clas içinde erişilebilir
    internal var internalDegisken = 4 //modül yapılarında
    protected var protectedDegisken =5 //kalıtım yoluyla erişilebilen yapılarda

    fun  fonksiyon1(){
        println(privateDegisken)
    }

}