package ru.soldatov.lab4.courses.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Topic(
    @param:StringRes val nameId: Int,
    val courseCount: Int,
    @param:DrawableRes val imageId: Int,
)
