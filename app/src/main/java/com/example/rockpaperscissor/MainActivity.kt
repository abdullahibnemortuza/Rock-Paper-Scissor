package com.example.rockpaperscissor

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rockpaperscissor.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var playerScore = 0
    private var computerScore = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRock.setOnClickListener { play("rock") }
        binding.btnPaper.setOnClickListener { play("paper") }
        binding.btnScissors.setOnClickListener { play("scissors") }

        binding.btnPlayAgain.setOnClickListener { resetGame() }
    }

    private fun play(playerChoice: String) {
        val choices = listOf("rock", "paper", "scissors")
        val computerChoice = choices.random()

        // Update UI images
        binding.ivPlayer.setImageResource(getImage(playerChoice))
        binding.ivComputer.setImageResource(getImage(computerChoice))

        val result = getResult(playerChoice, computerChoice)

        when (result) {
            "win" -> {
                playerScore++
                binding.tvResult.text = "😊 You Win!"
            }
            "lose" -> {
                computerScore++
                binding.tvResult.text = "😔 You Lose!"
            }
            else -> {
                binding.tvResult.text = "😐 It's a Draw!"
            }
        }

        updateScore()
    }

    private fun getResult(player: String, computer: String): String {
        return if (player == computer) "draw"
        else if (
            (player == "rock" && computer == "scissors") ||
            (player == "scissors" && computer == "paper") ||
            (player == "paper" && computer == "rock")
        ) "win"
        else "lose"
    }

    private fun getImage(choice: String): Int {
        return when (choice) {
            "rock" -> R.drawable.ic_rock
            "paper" -> R.drawable.ic_paper
            else -> R.drawable.ic_scissors
        }
    }

    private fun updateScore() {
        binding.score.text = "You $playerScore - $computerScore Computer"
    }

    private fun resetGame() {
        playerScore = 0
        computerScore = 0
        updateScore()
        binding.tvResult.text = "Make your move!"
        binding.ivPlayer.setImageResource(R.drawable.ic_rock)
        binding.ivComputer.setImageResource(R.drawable.ic_question)
    }
}