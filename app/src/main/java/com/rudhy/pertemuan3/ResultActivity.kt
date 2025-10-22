package com.rudhy.pertemuan3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rudhy.pertemuan3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    companion object {
        const val DATA_NAMA = "data_nama"
        const val DATA_USERNAME = "data_username"
        const val DATA_EMAIL = "data_email"
        const val DATA_UMUR = "data_umur"
        const val DATA_JK = "data_jk"
        const val DATA_PASS = "data_pass"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USERNAME)
        val email = intent.getStringExtra(DATA_EMAIL)
        val umur = intent.getStringExtra(DATA_UMUR)
        val jk = intent.getStringExtra(DATA_JK)
        val pass = intent.getStringExtra(DATA_PASS)

        binding.apply {
            tampilNama.text = nama
            tampilUsername.text = username
            tampilEmail.text = email
            tampilUmur.text = umur
            tampilJenisKelamin.text = jk
            tampilPassword.text = pass
        }
    }
}
