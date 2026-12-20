package com.example.jsonlab18

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.GsonBuilder

class MainActivity : AppCompatActivity() {
    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()
    private val allAccounts = mutableListOf<Account>()
    private lateinit var adapter: AccountAdapter
    private lateinit var tvResult: TextView
    private lateinit var tvJson: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etFilter = findViewById<EditText>(R.id.etFilter)
        val etOwner = findViewById<EditText>(R.id.etOwner)
        val etBalance = findViewById<EditText>(R.id.etBalance)
        val etBank = findViewById<EditText>(R.id.etBank)
        val etBic = findViewById<EditText>(R.id.etBic)
        val etCards = findViewById<EditText>(R.id.etCards)
        val cbBlocked = findViewById<CheckBox>(R.id.cbBlocked)
        tvResult = findViewById(R.id.tvResult)
        tvJson = findViewById(R.id.tvJson)

        adapter = AccountAdapter(emptyList())
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        val jsonText = resources.openRawResource(R.raw.data).bufferedReader().use { it.readText() }
        val response = Gson().fromJson(jsonText, AccountResponse::class.java)
        allAccounts.addAll(response.accounts)
        adapter.submitList(allAccounts.toList())

        findViewById<Button>(R.id.btnFilter).setOnClickListener {
            val value = etFilter.text.toString().trim().toDoubleOrNull()
            if (value == null) {
                tvResult.text = getString(R.string.invalid_number)
                return@setOnClickListener
            }
            val filtered = allAccounts.filter { it.balance > value }
            adapter.submitList(filtered)
        }

        findViewById<Button>(R.id.btnSort).setOnClickListener {
            val sorted = allAccounts.sortedByDescending { it.balance }
            allAccounts.clear()
            allAccounts.addAll(sorted)
            adapter.submitList(allAccounts.toList())
        }

        findViewById<Button>(R.id.btnSum).setOnClickListener {
            val sum = allAccounts.sumOf { it.balance }
            tvResult.text = getString(R.string.total_prefix, sum)
        }

        findViewById<Button>(R.id.btnGroup).setOnClickListener {
            val grouped = allAccounts.groupBy { it.blocked }
            val blockedCount = grouped[true]?.size ?: 0
            val activeCount = grouped[false]?.size ?: 0
            tvResult.text = getString(R.string.groups_prefix, "blocked=$blockedCount, active=$activeCount")
        }

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            val owner = etOwner.text.toString().trim()
            val balance = etBalance.text.toString().trim().toDoubleOrNull()
            val bankName = etBank.text.toString().trim()
            val bic = etBic.text.toString().trim()
            val cardsText = etCards.text.toString().trim()
            if (owner.isEmpty() || balance == null || bankName.isEmpty() || bic.isEmpty() || cardsText.isEmpty()) {
                tvResult.text = getString(R.string.fill_fields)
                return@setOnClickListener
            }
            val cards = cardsText.split(",").map { it.trim() }.filter { it.isNotEmpty() }
            if (cards.isEmpty()) {
                tvResult.text = getString(R.string.fill_fields)
                return@setOnClickListener
            }
            val nextId = (allAccounts.maxOfOrNull { it.id } ?: 0) + 1
            val account = Account(
                id = nextId,
                owner = owner,
                balance = balance,
                blocked = cbBlocked.isChecked,
                bank = Bank(name = bankName, bic = bic),
                cards = cards
            )
            allAccounts.add(account)
            adapter.submitList(allAccounts.toList())
            val result = AccountResponse(accounts = allAccounts.toList(), total = allAccounts.size)
            val json = gson.toJson(result)
            tvJson.text = getString(R.string.json_prefix, json)
            Log.d("JSON_LAB", json)
        }
    }
}
