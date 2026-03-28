package com.abanoublotfy.bebocutpro.ui.editor.caption
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.abanoublotfy.bebocutpro.databinding.ItemCaptionSegmentBinding
import com.abanoublotfy.bebocutpro.model.CaptionSegment
class CaptionSegmentAdapter : RecyclerView.Adapter<CaptionSegmentAdapter.VH>() {
    override fun onCreateViewHolder(p: ViewGroup, t: Int) = VH(ItemCaptionSegmentBinding.inflate(LayoutInflater.from(p.context), p, false))
    override fun onBindViewHolder(h: VH, p: Int) {}
    override fun getItemCount() = 0
    class VH(val b: ItemCaptionSegmentBinding) : RecyclerView.ViewHolder(b.root)
}
