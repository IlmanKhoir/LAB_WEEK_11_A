package com.example.lab_week_11_a

import android.content.SharedPreferences
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class PreferenceWrapper(private val sharedPreferences: SharedPreferences) {

    private val textLiveData = MutableLiveData<String>()

    init {
        // initialize with current value
        textLiveData.postValue(sharedPreferences.getString(KEY_TEXT, ""))

        // Register a listener for preference changes
        sharedPreferences.registerOnSharedPreferenceChangeListener { prefs, key ->
            when (key) {
                KEY_TEXT -> textLiveData.postValue(prefs.getString(KEY_TEXT, ""))
            }
        }
    }

    // Save the text to the shared preferences
    fun saveText(text: String) {
        sharedPreferences.edit()
            .putString(KEY_TEXT, text)
            .apply()
    }

    // Get the text from the shared preferences
    fun getText(): LiveData<String> {
        return textLiveData
    }

    companion object {
        const val KEY_TEXT = "keyText"
    }
}
