package com.abanoublotfy.bebocutpro.ui.home
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.abanoublotfy.bebocutpro.databinding.FragmentHomeBinding
class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View { _binding = FragmentHomeBinding.inflate(i, c, false); return _binding!!.root }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
