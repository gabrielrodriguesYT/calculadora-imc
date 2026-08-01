package com.rcleap.imcapp.datasource

import android.annotation.SuppressLint


object Calculation {

    @SuppressLint("DefaultLocale")
    fun calculateIMC(height: String, weight: String, response :(String, Boolean) -> Unit){

        if(height.isNotEmpty() && weight.isNotEmpty()){
            val weightFormated = weight.replace(",",".").toDoubleOrNull()
            val heightFormated = height.toDoubleOrNull()

            if(weightFormated != null && heightFormated != null){
                val imc = weightFormated / (heightFormated /100 * heightFormated/100)
                val imcFormated = String.format("%.2f",imc)

                when{
                    imc < 18.5 -> response("IMC : $imcFormated \n Abaixo do peso",false)
                    imc in 18.5 .. 24.9-> response("IMC : $imcFormated \n peso normal",false)
                    imc in 25.0 .. 29.9-> response("IMC : $imcFormated \n Sobrepeso",false)
                    imc in 30.0 .. 34.9-> response("IMC : $imcFormated \n Obesidade (Grau 1)",false)
                    imc in 35.0 .. 39.9-> response("IMC : $imcFormated \n Obesidade (Grau 2)",false)
                    else -> response("IMC : $imcFormated \n Obesidade morbida (Grau 3)",false)
                }
            }

        }else{
            response("Preencha todos os campos",true)
        }
    }
}