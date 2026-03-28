package com.abanoublotfy.bebocutpro.engine
class FilterEngine {
    data class FilterParams(val brightness: Float = 1.0f, val contrast: Float = 1.0f, val saturation: Float = 1.0f, val lutFile: String? = null)
    fun applyFilter(filterName: String): FilterParams = FilterParams()
}
