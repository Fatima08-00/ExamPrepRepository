package com.example.progresstrackermodule

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SubjectsFragment : Fragment() {

    private lateinit var rvSubjects: RecyclerView
    private lateinit var subjectAdapter: SubjectsAdapter

    private val dummySubjects = listOf(
        SubjectProgress("Quantitative Aptitude", "75/100 ↑", 75),
        SubjectProgress("Reasoning", "85/100 ↑", 85),
        SubjectProgress("English", "65/100 ↓", 65)
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_subjects, container, false)
        rvSubjects = view.findViewById(R.id.rvSubjects)
        rvSubjects.layoutManager = LinearLayoutManager(requireContext())
        subjectAdapter = SubjectsAdapter(dummySubjects)  // ✅ now correct type
        rvSubjects.adapter = subjectAdapter
        return view
    }
}
