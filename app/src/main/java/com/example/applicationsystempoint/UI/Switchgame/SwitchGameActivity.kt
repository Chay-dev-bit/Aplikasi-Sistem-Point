package com.example.applicationsystempoint.UI.Switchgame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.applicationsystempoint.InputTeamActivity
import com.example.applicationsystempoint.R

class SwitchGameActivity : AppCompatActivity() {

    private lateinit var rvSwitchGame: RecyclerView
    private lateinit var btnPlay: Button
    private lateinit var typeGame: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_switch_game)

        rvSwitchGame = findViewById<RecyclerView>(R.id.rv_switch_game)
        btnPlay = findViewById<Button>(R.id.btn_play)

        val adapter = SwitchGameAdapter(
            onItemSelection = {
            btnPlay.isEnabled = it.isSelection
            typeGame = it.title
            }
        )

        adapter.submitList(
            listOf(
                SwitchGameUIModel.GameBasket,
                SwitchGameUIModel.GameVolly
            )
        )

        val layoutManager = LinearLayoutManager(this)
        rvSwitchGame.apply {
            setLayoutManager(layoutManager)
            setAdapter(adapter)
        }

        btnPlay.setOnClickListener {
            val intent = Intent(this, InputTeamActivity::class.java)
            intent.putExtra("type_game", typeGame)
            startActivity(intent)
        }
    }
}