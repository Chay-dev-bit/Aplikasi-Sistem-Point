package com.example.applicationsystempoint.UI.BasketBall

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.applicationsystempoint.R

class BasketBallActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ball_game)

        val teamA = intent.getStringExtra("team_a") ?: ""
        val teamB = intent.getStringExtra("team_b") ?: ""

//        team A
        val btnScoreA1 = findViewById<Button>(R.id.btn_score_a_1)
        val btnScoreA2 = findViewById<Button>(R.id.btn_score_a_2)
        val btnScoreA3 = findViewById<Button>(R.id.btn_score_a_3)
        val tvNamaTeamA = findViewById<TextView>(R.id.tv_nama_team_a)
        val tvScoreTeamA = findViewById<TextView>(R.id.tv_score_team_a)

//        team b
        val btnScoreB1 = findViewById<Button>(R.id.btn_score_b_1)
        val btnScoreB2 = findViewById<Button>(R.id.btn_score_b_2)
        val btnScoreB3 = findViewById<Button>(R.id.btn_score_b_3)
        val tvNamaTeamB = findViewById<TextView>(R.id.tv_nama_team_b)
        val tvScoreTeamB = findViewById<TextView>(R.id.tv_score_team_b)

        val btnReset = findViewById<Button>(R.id.btn_reset)

        tvNamaTeamA.text = teamA
        btnScoreA1.setOnClickListener {
            val currentScore = tvScoreTeamA.text.toString().toIntOrNull() ?: 0
            tvScoreTeamA.text = (currentScore + 1).toString()
        }
        btnScoreA2.setOnClickListener {
            val currentScore = tvScoreTeamA.text.toString().toIntOrNull() ?: 0
            tvScoreTeamA.text = (currentScore + 2).toString()
        }
        btnScoreA3.setOnClickListener {
            val currentScore = tvScoreTeamA.text.toString().toIntOrNull() ?: 0
            tvScoreTeamA.text = (currentScore + 3).toString()
        }

        tvNamaTeamB.text = teamB
        btnScoreB1.setOnClickListener {
            val currentScore = tvScoreTeamB.text.toString().toIntOrNull() ?: 0
            tvScoreTeamB.text = (currentScore + 1).toString()
        }
        btnScoreB2.setOnClickListener {
            val currentScore = tvScoreTeamB.text.toString().toIntOrNull() ?: 0
            tvScoreTeamB.text = (currentScore + 2).toString()
        }
        btnScoreB3.setOnClickListener {
            val currentScore = tvScoreTeamB.text.toString().toIntOrNull() ?: 0
            tvScoreTeamB.text = (currentScore + 3).toString()
        }
        btnReset.setOnClickListener {
            tvScoreTeamA.text = "0"
            tvScoreTeamB.text = "0"
        }
    }
}