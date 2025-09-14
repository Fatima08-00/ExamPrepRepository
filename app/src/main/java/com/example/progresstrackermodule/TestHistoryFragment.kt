package com.example.progresstrackermodule

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TestHistoryFragment : Fragment() {

    private lateinit var rvTestHistory: RecyclerView
    private lateinit var adapter: TestAttemptAdapter

    // Dummy data
    private val dummyAttempts = listOf(
        TestAttempt("2025-09-14", "Quantitative Aptitude", 75, true),
        TestAttempt("2025-09-12", "Reasoning", 85, false),
        TestAttempt("2025-09-10", "English", 65, null)
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_test_history, container, false)
        rvTestHistory = view.findViewById(R.id.rvTestHistory)
        rvTestHistory.layoutManager = LinearLayoutManager(requireContext())
        adapter = TestAttemptAdapter(dummyAttempts)
        rvTestHistory.adapter = adapter
        return view
    }
}
