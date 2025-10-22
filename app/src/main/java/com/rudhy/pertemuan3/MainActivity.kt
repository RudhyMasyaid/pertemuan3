package com.rudhy.pertemuan3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.rudhy.pertemuan3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.apply {
            simpan.setOnClickListener {
                val namaa = nama.text.toString()
                val usernamee = username.text.toString()
                val emaill = email.text.toString()
                val umurr = umur.text.toString()
                val pass = pas.text.toString()
                val konpass = konpas.text.toString()

                val jk = if (rdb1.isChecked) {
                    "Laki-laki"
                } else {
                    "Perempuan"
                }

                if (pass == konpass) {
                    // Kirim data ke ResultActivity
                    val intent = Intent(this@MainActivity, ResultActivity::class.java)
                        .putExtra(ResultActivity.DATA_NAMA, namaa)
                        .putExtra(ResultActivity.DATA_USERNAME, usernamee)
                        .putExtra(ResultActivity.DATA_EMAIL, emaill)
                        .putExtra(ResultActivity.DATA_UMUR, umurr)
                        .putExtra(ResultActivity.DATA_JK, jk)
                        .putExtra(ResultActivity.DATA_PASS, pass)

                    startActivity(intent)
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Password dan Konfirmasi Password tidak sama!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}