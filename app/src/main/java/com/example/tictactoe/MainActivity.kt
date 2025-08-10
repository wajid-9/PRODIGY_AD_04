package com.example.tictactoe

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.graphics.drawable.toDrawable
import androidx.core.graphics.toColorInt

class MainActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var cells: Array<AppCompatButton>
    private lateinit var statusText: TextView
    private lateinit var resetButton: AppCompatButton

    private var board = IntArray(9) { 0 }
    private var currentPlayer = 1
    private var moves = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.tvStatus)
        resetButton = findViewById(R.id.btnReset)

        cells = Array(9) { i ->
            val id = resources.getIdentifier("btn${i}", "id", packageName)
            findViewById<AppCompatButton>(id).apply { setOnClickListener(this@MainActivity) }
        }

        resetButton.setOnClickListener { resetBoard() }
        updateStatus()
        window.statusBarColor = "#00000000".toColorInt()

    }

    override fun onClick(v: View?) {
        if (v !is AppCompatButton) return
        val idx = cells.indexOf(v)
        if (idx == -1 || board[idx] != 0) return

        board[idx] = currentPlayer
        v.text = if (currentPlayer == 1) "X" else "O"
        v.isEnabled = false
        moves++

        if (checkWin()) {
            statusText.text = if (currentPlayer == 1) "Player X wins!" else "Player O wins!"
            disableAll()
        } else if (moves == 9) {
            statusText.text = "It's a draw!"
        } else {
            currentPlayer = 3 - currentPlayer
            updateStatus()
        }
    }


    private fun updateStatus() {
        statusText.text = "Turn: ${if (currentPlayer == 1) "X" else "O"}"
    }

    private fun disableAll() {
        cells.forEach { it.isEnabled = false }
    }

    private fun resetBoard() {
        for (i in board.indices) {
            board[i] = 0
            cells[i].text = ""
            cells[i].isEnabled = true
            cells[i].setBackgroundResource(R.drawable.button_bg) // restore original background
        }
        currentPlayer = 1
        moves = 0
        updateStatus()
    }


    private fun checkWin(): Boolean {
        val wins = arrayOf(
            intArrayOf(0, 1, 2), intArrayOf(3, 4, 5), intArrayOf(6, 7, 8),
            intArrayOf(0, 3, 6), intArrayOf(1, 4, 7), intArrayOf(2, 5, 8),
            intArrayOf(0, 4, 8), intArrayOf(2, 4, 6)
        )
        for (w in wins) {
            if (board[w[0]] != 0 && board[w[0]] == board[w[1]] && board[w[1]] == board[w[2]]) {
                w.forEach { cells[it].setBackgroundResource(R.drawable.button_bg_win) }
                return true
            }
        }
        return false
    }
}