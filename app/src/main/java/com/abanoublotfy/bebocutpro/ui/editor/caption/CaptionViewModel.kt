package com.abanoublotfy.bebocutpro.ui.editor.caption
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.abanoublotfy.bebocutpro.model.CaptionSegment
import com.abanoublotfy.bebocutpro.model.CaptionStyle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
class CaptionViewModel(application: Application) : AndroidViewModel(application) {
    val segments: StateFlow<List<CaptionSegment>> = MutableStateFlow(emptyList())
    val style: StateFlow<CaptionStyle> = MutableStateFlow(CaptionStyle())
    val status: StateFlow<String> = MutableStateFlow("")
}
