package com.abanoublotfy.bebocutpro.ui.home
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.abanoublotfy.bebocutpro.model.VideoProject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
class HomeViewModel(application: Application) : AndroidViewModel(application) {
    val allProjects: StateFlow<List<VideoProject>> = MutableStateFlow(emptyList())
}
