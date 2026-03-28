package com.abanoublotfy.bebocutpro.ui.editor.caption
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.abanoublotfy.bebocutpro.databinding.FragmentStyleEditorBinding
class StyleEditorFragment : Fragment() {
    private var _binding: FragmentStyleEditorBinding? = null
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View { _binding = FragmentStyleEditorBinding.inflate(i, c, false); return _binding!!.root }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
