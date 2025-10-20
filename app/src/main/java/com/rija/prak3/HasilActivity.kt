package com.rija.prak3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.rija.prak3.databinding.ActivityHasilBinding

class HasilActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHasilBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHasilBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USERNAME)
        val age = intent.getStringExtra(DATA_AGE)
        val email = intent.getStringExtra(DATA_EMAIL)
        val kelamin = intent.getStringExtra(DATA_KELAMIN)

        binding.apply {
            txtNama.text = "Full Name: $nama"
            txtUsername.text = "Username: $username"
            txtAge.text = "Age: $age"
            txtEmail.text = "Email: $email"
            txtKelamin.text = "Gender: $kelamin"
        }
    }

    companion object {
        const val DATA_NAMA = "data_nama"
        const val DATA_USERNAME = "data_username"
        const val DATA_AGE = "data_age"
        const val DATA_EMAIL = "data_email"
        const val DATA_KELAMIN = "data_kelamin"
    }
}
