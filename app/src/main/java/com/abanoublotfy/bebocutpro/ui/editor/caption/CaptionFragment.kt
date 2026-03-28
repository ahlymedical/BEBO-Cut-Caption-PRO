package com.abanoublotfy.bebocutpro.ui.editor.caption
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.abanoublotfy.bebocutpro.databinding.FragmentCaptionBinding
class CaptionFragment : Fragment() {
    private var _binding: FragmentCaptionBinding? = null
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View { _binding = FragmentCaptionBinding.inflate(i, c, false); return _binding!!.root }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
