package com.codsoft.alarm.data

data class AlarmModel(
    val id: Int,
    var time: String,
    var label: String,
    var isEnabled: Boolean,
    var hour: Int,
    var minute: Int,
    var toneUri: String? = null
)