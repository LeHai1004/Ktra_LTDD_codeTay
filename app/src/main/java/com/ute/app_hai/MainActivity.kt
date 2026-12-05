package com.ute.app_hai

import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var edtMaQuay: EditText
    private lateinit var edtHoTen: EditText
    private lateinit var edtSoLuot: EditText
    private lateinit var txtDangChon: TextView

    edtMaQuay = findViewById(R.id.edtMaQuay)
    edtHoTen = findViewById(R.id.edtHoTen)
    edtSoLuot = findViewById(R.id.edtSoLuot)
    txtDangChon = findViewById(R.id.txtDangChon)
    val rvThe = findViewById<RecyclerView>(R.id.rvThe)
    val btnThem = findViewById<Button>(R.id.btnThem)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}