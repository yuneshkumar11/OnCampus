package com.example.oncampus

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegisterActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etMobile: EditText
    private lateinit var etPassword: EditText
    private lateinit var spRole: Spinner
    private lateinit var btnRegister: Button
    private lateinit var tvLogin: TextView

    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()

        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etMobile = findViewById(R.id.etMobile)
        etPassword = findViewById(R.id.etPassword)
        spRole = findViewById(R.id.spRole)
        btnRegister = findViewById(R.id.btnRegister)
        tvLogin = findViewById(R.id.tvLogin)

        // Role Dropdown
        val roles = arrayOf("Select your role", "Student", "Teacher", "Admin")

        val adapter = ArrayAdapter(
            this,
            R.layout.spinner_item,
            roles
        )
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item)
        spRole.adapter = adapter


        // Navigate to Login
        tvLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        // Register User
        btnRegister.setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val phone = etMobile.text.toString().trim()
            val pass = etPassword.text.toString().trim()
            val role = spRole.selectedItem.toString()

            if (TextUtils.isEmpty(name)) { etName.error = "Enter name"; return@setOnClickListener }
            if (TextUtils.isEmpty(email)) { etEmail.error = "Enter email"; return@setOnClickListener }
            if (TextUtils.isEmpty(phone)) { etMobile.error = "Enter number"; return@setOnClickListener }
            if (TextUtils.isEmpty(pass)) { etPassword.error = "Enter password"; return@setOnClickListener }

            auth.createUserWithEmailAndPassword(email, pass)
                .addOnSuccessListener {
                    val uid = auth.currentUser!!.uid

                    val userMap = hashMapOf(
                        "name" to name,
                        "email" to email,
                        "mobile" to phone,
                        "role" to role,
                        "uid" to uid
                    )

                    firestore.collection("users")
                        .document(uid)
                        .set(userMap)
                        .addOnSuccessListener {
                            Toast.makeText(this, "Account Created!", Toast.LENGTH_SHORT).show()
                            startActivity(Intent(this, LoginActivity::class.java))
                            finish()
                        }
                        .addOnFailureListener {
                            Toast.makeText(this, "Firestore Error: ${it.message}", Toast.LENGTH_LONG).show()
                        }
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Register Failed: ${it.message}", Toast.LENGTH_LONG).show()
                }
        }
    }
}
