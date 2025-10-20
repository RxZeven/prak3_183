package com.rija.prak3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rija.prak3.HasilActivity.Companion.DATA_AGE
import com.rija.prak3.HasilActivity.Companion.DATA_EMAIL
import com.rija.prak3.HasilActivity.Companion.DATA_KELAMIN
import com.rija.prak3.HasilActivity.Companion.DATA_NAMA
import com.rija.prak3.HasilActivity.Companion.DATA_USERNAME
import com.rija.prak3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var jenisKelamin = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.apply {
            btnSubmit.setOnClickListener {
                val nama = isinama.text.toString()
                val username = isiusername.text.toString()
                val age = isiage.text.toString()
                val email = isiemail.text.toString()
                val password = isipassword.text.toString()
                val confirmPassword = isiconfirmpassword.text.toString()

                // Validasi input
                when {
                    nama.isEmpty() -> {
                        isinama.error = "Nama tidak boleh kosong"
                        isinama.requestFocus()
                        return@setOnClickListener
                    }
                    username.isEmpty() -> {
                        isiusername.error = "Username tidak boleh kosong"
                        isiusername.requestFocus()
                        return@setOnClickListener
                    }
                    age.isEmpty() -> {
                        isiage.error = "Age tidak boleh kosong"
                        isiage.requestFocus()
                        return@setOnClickListener
                    }
                    email.isEmpty() -> {
                        isiemail.error = "Email tidak boleh kosong"
                        isiemail.requestFocus()
                        return@setOnClickListener
                    }
                    password.isEmpty() -> {
                        isipassword.error = "Password tidak boleh kosong"
                        isipassword.requestFocus()
                        return@setOnClickListener
                    }
                    confirmPassword.isEmpty() -> {
                        isiconfirmpassword.error = "Confirm Password tidak boleh kosong"
                        isiconfirmpassword.requestFocus()
                        return@setOnClickListener
                    }
                    password != confirmPassword -> {
                        isiconfirmpassword.error = "Password tidak sama"
                        isiconfirmpassword.requestFocus()
                        return@setOnClickListener
                    }
                }

                // Cek jenis kelamin
                jenisKelamin = if (rdb1.isChecked) {
                    "Laki-laki"
                } else {
                    "Perempuan"
                }

                val intent = Intent(this@MainActivity, HasilActivity::class.java)
                intent.putExtra(DATA_NAMA, nama)
                intent.putExtra(DATA_KELAMIN, jenisKelamin)
                intent.putExtra(DATA_USERNAME, username)
                intent.putExtra(DATA_AGE, age)
                intent.putExtra(DATA_EMAIL, email)
                startActivity(intent)

            }
        }
    }
}