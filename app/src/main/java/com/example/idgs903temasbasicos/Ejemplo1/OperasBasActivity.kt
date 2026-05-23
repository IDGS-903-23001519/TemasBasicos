package com.example.idgs903temasbasicos.Ejemplo1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.idgs903temasbasicos.R

class OperasBasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        lateinit var edtNumero1: EditText
        lateinit var edtNumero2: EditText
        lateinit var btnSumar: Button
        lateinit var btnRestar: Button
        lateinit var btnMulti: Button
        lateinit var btnDivi: Button
        lateinit var txtResultado: TextView

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_operas_bas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtNumero1=findViewById(R.id.edt1)
        edtNumero2=findViewById(R.id.edt2)
        btnSumar=findViewById(R.id.btn1)
        btnRestar=findViewById(R.id.btn2)
        btnMulti=findViewById(R.id.btn3)
        btnDivi=findViewById(R.id.btn4)
        txtResultado=findViewById(R.id.txtResultado)

        btnSumar.setOnClickListener {
            val num1=Integer.parseInt(edtNumero1.text.toString())
            val num2=Integer.parseInt(edtNumero2.text.toString())
            txtResultado.setText("Resultado: "+sumar(num1,num2))

        }

        btnRestar.setOnClickListener {
            val num1=Integer.parseInt(edtNumero1.text.toString())
            val num2=Integer.parseInt(edtNumero2.text.toString())
            txtResultado.setText("Resultado: "+restar(num1,num2))

        }

        btnMulti.setOnClickListener {
            val num1=Integer.parseInt(edtNumero1.text.toString())
            val num2=Integer.parseInt(edtNumero2.text.toString())
            txtResultado.setText("Resultado: "+multi(num1,num2))

        }

        btnDivi.setOnClickListener {
            val num1=Integer.parseInt(edtNumero1.text.toString())
            val num2=Integer.parseInt(edtNumero2.text.toString())
            txtResultado.setText("Resultado: "+divi(num1,num2))

        }

    }
    fun sumar(numero1:Int,numero2:Int):Int{
        return numero1+numero2
    }

    fun restar(numero1:Int,numero2:Int):Int{
        return numero1-numero2
    }

    fun multi(numero1:Int,numero2:Int):Int{
        return numero1*numero2
    }

    fun divi(numero1:Int,numero2:Int):Int{
        return numero1/numero2
    }
}