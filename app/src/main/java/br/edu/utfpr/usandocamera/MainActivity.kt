package br.edu.utfpr.usandocamera

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var ivFoto: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        ivFoto = findViewById(R.id.ivFoto)
    }

    fun btTirarFotoOnClick(view: View) {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        register.launch(null)

    }

    val register = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { foto: Bitmap? ->
        ivFoto.setImageBitmap(foto)
    }

}