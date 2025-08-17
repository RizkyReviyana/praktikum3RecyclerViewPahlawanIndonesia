/*
NIM                         : 10122916
NAMA                        : M. Rizky Reviyana
TANGGAL PENGERJAAN TERAKHIR : Minggu, 17/06/2025
*/

package edu.unikom.pahlawanindonesia

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import edu.unikom.pahlawanindonesia.adapter.ListHeroAdapter
import edu.unikom.pahlawanindonesia.model.Hero

class MainActivity : AppCompatActivity() {

    private lateinit var rvHeroes: RecyclerView
    private val list = ArrayList<Hero>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        rvHeroes = findViewById(R.id.rv_heroes)
        rvHeroes.setHasFixedSize(true)

        list.addAll(getListHero())
        showRecyclerList()
    }

    /*
    private fun getListOfHeroes(): ArrayList<Hero> {

        val dataName = resources.getStringArray(R.array.data_name)
        val dataDescription = resources.getStringArray(R.array.data_description)
        val dataPhoto = resources.getIntArray(R.array.data_photo)
        val listHero = ArrayList<Hero>()
        for (i in dataName.indices) {
            val hero = Hero(dataName[i], dataDescription[i], dataPhoto[i])
            listHero.add(hero)
        }

        return listHero
    }
     */

    private fun getListHero(): ArrayList<Hero> {
        val dataName = resources.getStringArray(R.array.data_name)
        val dataDescription = resources.getStringArray(R.array.data_description)
        val dataPhotoTypedArray = resources.obtainTypedArray(R.array.data_photo)
        val listHero = ArrayList<Hero>()

        for (i in dataName.indices) {
            val photoResourceId = dataPhotoTypedArray.getResourceId(i, -1)

            Log.d("MainActivity", "Pahlawan: ${dataName[i]}, Deskripsi: ${dataDescription[i]}, PhotoID: $photoResourceId")

            if (photoResourceId != -1) { // Hanya ditambahkan jika ID fotonya valid
                val hero = Hero(dataName[i], dataDescription[i], photoResourceId)
                listHero.add(hero)
            } else {
                Log.e("MainActivity", "Photo resource ID not found for ${dataName[i]} at index $i. Check your data_photo array and drawable folder.")
            }
        }
        dataPhotoTypedArray.recycle()
        return listHero
    }

    private fun showRecyclerList(){

        val listHeroAdapter = ListHeroAdapter(list){data ->
            showSelectedHero(data)
        }

        listHeroAdapter.setOnItemClickCallback(object : ListHeroAdapter.OnItemClickCallback{
            override fun onItemClicked(data: Hero) {
                showSelectedHero(data)
            }
        })

        rvHeroes.layoutManager = LinearLayoutManager(this)
        rvHeroes.adapter = listHeroAdapter
        rvHeroes.setHasFixedSize(true)
    }

    private fun showSelectedHero(hero:Hero){
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("HERO_OBJECT", hero)
        startActivity(intent)

    }

}