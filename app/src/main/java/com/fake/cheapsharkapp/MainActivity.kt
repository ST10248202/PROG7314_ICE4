package com.fake.cheapsharkapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.fake.cheapsharkapp.network.GameDeal
import com.fake.cheapsharkapp.network.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Call the API
        RetrofitInstance.api.getDeals().enqueue(object : Callback<List<GameDeal>> {
            override fun onResponse(call: Call<List<GameDeal>>, response: Response<List<GameDeal>>) {
                if (response.isSuccessful) {
                    val deals = response.body() ?: emptyList()
                    recyclerView.adapter = GameDealAdapter(deals)
                }
            }

            override fun onFailure(call: Call<List<GameDeal>>, t: Throwable) {
                // Optional: handle error (e.g., Toast, Log)
            }
        })
    }
}
