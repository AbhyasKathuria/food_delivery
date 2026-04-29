package com.example.food_delivery

importandroid.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Linking buttons from XML
        val aboutBtn = findViewById<Button>(R.id.About)
        val contactBtn = findViewById<Button>(R.id.Contact)

        // About College button
        aboutBtn.setOnClickListener {
            showDialog(
                "About College",
                "Our college provides quality education with a focus on innovation.\n" +
                        "We support students with modern facilities and expert faculty.\n" +
                        "The campus encourages creativity, discipline, and excellence."
            )
        }

        // Contact / Report button
        contactBtn.setOnClickListener {
            showDialog(
                "Report",
                "This app is created as a college navigation project.\n" +
                        "Report by Abhyas Kathuria."
            )
        }
    }

    private fun showDialog(title: String, message: String) {
        val dialog = AlertDialog.Builder(this)
        dialog.setTitle(title)
        dialog.setMessage(message)
        dialog.setPositiveButton("OK") { d, _ -> d.dismiss() }
        dialog.show()
    }
}
