package com.example.kozhechkinadariaandreevna

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class ThirdActivity : AppCompatActivity() {
    private val games = mutableListOf<String>()
    private val selectedGames = mutableListOf<String>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)

        val categoryName = intent.getStringExtra(EXTRA_CATEGORY_NAME).orEmpty()
        val normalized = categoryName.lowercase(Locale.getDefault())

        supportActionBar?.title = categoryName

        val titleText = findViewById<TextView>(R.id.categoryTitleText)
        val gameInput = findViewById<EditText>(R.id.gameInputEditText)
        val addButton = findViewById<Button>(R.id.addGameButton)
        val removeButton = findViewById<Button>(R.id.removeSelectedButton)
        val listView = findViewById<ListView>(R.id.gamesListView)
        val hintText = findViewById<TextView>(R.id.editHintText)

        titleText.text = getString(R.string.games_of_category, categoryName)
        games.addAll(getAnimalsForCategory(normalized))

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_multiple_choice, games)
        listView.choiceMode = ListView.CHOICE_MODE_MULTIPLE
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val selected = adapter.getItem(position) ?: return@setOnItemClickListener
            if (listView.isItemChecked(position)) {
                selectedGames.add(selected)
            } else {
                selectedGames.remove(selected)
            }
        }

        hintText.text = getString(R.string.edit_enabled_all_hint)
        addButton.setOnClickListener {
            val newAnimal = gameInput.text.toString().trim()
            if (newAnimal.isNotEmpty()) {
                adapter.add(newAnimal)
                adapter.notifyDataSetChanged()
                gameInput.text.clear()
            }
        }
        removeButton.setOnClickListener {
            selectedGames.forEach { adapter.remove(it) }
            selectedGames.clear()
            listView.clearChoices()
            adapter.notifyDataSetChanged()
        }
    }

    private fun getAnimalsForCategory(category: String): List<String> {
        return when (category) {
            CATEGORY_MAMMALS -> listOf("Лев", "Слон", "Тигр", "Медведь")
            "птицы" -> listOf("Орёл", "Попугай", "Сова", "Пингвин")
            "рептилии" -> listOf("Крокодил", "Черепаха", "Игуана", "Хамелеон")
            else -> listOf("Дельфин", "Кит", "Акула", "Осьминог")
        }
    }

    companion object {
        const val EXTRA_CATEGORY_NAME = "extra_category_name"
        private const val CATEGORY_MAMMALS = "млекопитающие"
    }
}
