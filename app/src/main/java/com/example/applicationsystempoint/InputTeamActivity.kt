package com.example.applicationsystempoint

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import com.example.applicationsystempoint.UI.BasketBall.BasketBallActivity
import com.example.applicationsystempoint.UI.VollyBall.VollyBallActivity
import com.google.android.material.textfield.TextInputEditText

class InputTeamActivity : AppCompatActivity() {
    private lateinit var typeGame: String
    private lateinit var btnNext: Button
    private lateinit var etTeamA: EditText
    private lateinit var etTeamB: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input_team)

        typeGame = intent.getStringExtra("type_game") ?: ""

        btnNext = findViewById<Button>(R.id.btn_next)
        etTeamA = findViewById<EditText>(R.id.et_team_a)
        etTeamB = findViewById<EditText>(R.id.et_team_b)

        etTeamA.addTextChangedListener {
            btnNext.isEnabled = it.toString().isNotEmpty() && etTeamB.text.toString().isNotEmpty()
        }
        etTeamB.addTextChangedListener {
            btnNext.isEnabled = it.toString().isNotEmpty() && etTeamB.text.toString().isNotEmpty()
        }

        btnNext.setOnClickListener {
            when (typeGame) {
                "Bola Basket" -> {
                    val intent = Intent(this, BasketBallActivity::class.java)
                    intent.putExtra("team_a", etTeamA.text.toString())
                    intent.putExtra("team_b", etTeamB.text.toString())
                    startActivity(intent)
                }
                "Bola Volly" -> {
                    val intent = Intent(this, VollyBallActivity::class.java)
                    intent.putExtra("team_a", etTeamA.text.toString())
                    intent.putExtra("team_b", etTeamB.text.toString())
                    startActivity(intent)
                }
                else -> {}
            }
        }

    }

}