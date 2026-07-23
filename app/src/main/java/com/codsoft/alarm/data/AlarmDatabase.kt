package com.codsoft.alarm.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object AlarmDatabase {
    private const val PREF_NAME = "codsoft_alarms"
    private const val KEY_ALARMS = "alarm_list"

    fun saveAlarms(context: Context, alarms: List<AlarmModel>) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = Gson().toJson(alarms)
        prefs.edit().putString(KEY_ALARMS, json).apply()
    }

    fun loadAlarms(context: Context): MutableList<AlarmModel> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_ALARMS, null) ?: return mutableEmptyList()
        val type = object : TypeToken<MutableList<AlarmModel>>() {}.type
        return Gson().fromJson(json, type)
    }
    
    private fun mutableEmptyList(): MutableList<AlarmModel> = mutableListOf()
}