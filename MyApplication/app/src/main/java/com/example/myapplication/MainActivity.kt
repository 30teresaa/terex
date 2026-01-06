package com.example.myapplication

import android.annotation.SuppressLint
import android.content.ContentValues
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txtcodigo =findViewById<EditText>(R.id.txtcodigo)
        val txtdescripcion =findViewById<EditText>(R.id.txtdescripcion)
        val txtprecio =findViewById<EditText>(R.id.txtprecio)
        val btng = findViewById<Button>(R.id.btng)
        val btnb = findViewById<Button>(R.id.btnb)
        val btnm = findViewById<Button>(R.id.btnm)
        val btnl = findViewById<Button>(R.id.btnl)

        btng.setOnClickListener {
            val admin = AdminSQLiveOpenHelper(this, "administracion",null,1)
            val bd = admin.writableDatabase
            val registro = ContentValues()

            registro.put("codigo", txtcodigo.text.toString())
            registro.put("descripcion", txtdescripcion.text.toString())
            registro.put("precio", txtprecio.text.toString())

            bd.insert("productos",null, registro)
            bd.close()

            txtcodigo.setText("")
            txtdescripcion.setText("")
            txtprecio.setText("")
            Toast.makeText(this, "Se guardò.....", Toast.LENGTH_SHORT).show()
        }

        btnb.setOnClickListener {
            val admin = AdminSQLiveOpenHelper(this, "administracion", null, 1)
            val bd = admin.writableDatabase
            val fila = bd.rawQuery("select descripcion, precio from productos where codigo=${txtcodigo.text.toString()}",null)
            if (fila.moveToFirst()){
                txtdescripcion.setText(fila.getString(0))
                txtprecio.setText(fila.getString(1))
            }
            else {
                Toast.makeText(this, "No existe el producto", Toast.LENGTH_SHORT).show()
            }
            bd.close()
        }
    }
}