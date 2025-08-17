package edu.unikom.assessmentform.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Assessment(
    val nim: String,
    val nama: String,
    val semester: String,
    val deviceCoding: String,
    val versiOs: String,
    val ram: String,
    val cpu: String,
    val ukuranHp: String,
    val versiAndroidStudio: String,
    val os: String,
    val deployment: String,
    val merkHp: String,
    val internet: String,
    val installStudio: String
) : Parcelable
