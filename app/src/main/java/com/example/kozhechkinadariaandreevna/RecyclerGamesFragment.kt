package com.example.kozhechkinadariaandreevna

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RecyclerGamesFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_recycler_games, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recyclerView = view.findViewById<RecyclerView>(R.id.gamesRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val items = listOf(
            GameItem(
                "Лев",
                "Крупный хищник семейства кошачьих, обитает в саваннах Африки.",
                "https://upload.wikimedia.org/wikipedia/commons/7/73/Lion_waiting_in_Namibia.jpg"
            ),
            GameItem(
                "Слон",
                "Самое крупное наземное животное с длинным хоботом.",
                "https://upload.wikimedia.org/wikipedia/commons/3/37/African_Bush_Elephant.jpg"
            ),
            GameItem(
                "Тигр",
                "Полосатый хищник, один из крупнейших представителей кошачьих.",
                "https://upload.wikimedia.org/wikipedia/commons/3/3f/Walking_tiger_female.jpg"
            ),
            GameItem(
                "Красная панда",
                "Небольшое древесное млекопитающее с рыжей шерстью.",
                "https://upload.wikimedia.org/wikipedia/commons/5/50/RedPandaFullBody.JPG"
            )
        )

        recyclerView.adapter = GameRecyclerAdapter(items)
    }
}
