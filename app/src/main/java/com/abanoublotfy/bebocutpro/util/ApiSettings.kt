package com.abanoublotfy.bebocutpro.util
import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
class ApiSettings(context: Context) {
    private val masterKey = MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build()
    private val sharedPreferences = EncryptedSharedPreferences.create(context, "api_keys_prefs", masterKey, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM)
    fun getDeepgramApiKey(): String? = sharedPreferences.getString("deepgram_api_key", null)
    fun setDeepgramApiKey(key: String?) { sharedPreferences.edit().putString("deepgram_api_key", key).apply() }
    fun getGeminiApiKey(): String? = sharedPreferences.getString("gemini_api_key", null)
    fun setGeminiApiKey(key: String?) { sharedPreferences.edit().putString("gemini_api_key", key).apply() }
    fun hasDeepgramKey(): Boolean = !getDeepgramApiKey().isNullOrBlank()
    fun hasGeminiKey(): Boolean = !getGeminiApiKey().isNullOrBlank()
}
