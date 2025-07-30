package com.example.compose.InstaLessons

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class InstaViewModel : ViewModel() {

    private val list = mutableListOf<InstagramModel>().apply {
        repeat(50) {
            add(
                InstagramModel(
                    id = it,
                    title = "Title $it",
                    isFollowing = Random.nextBoolean()
                )
            )
        }
    }
    private val _models = MutableLiveData<List<InstagramModel>>(list)
    val models: LiveData<List<InstagramModel>> = _models

    fun changeFollowStatus(model: InstagramModel) {
        val newList = _models.value?.toMutableList() ?: mutableListOf()
        newList.replaceAll {
            if (it == model) {
                it.copy(isFollowing = !it.isFollowing)
            } else {
                it
            }
        }
        _models.value = newList

    }
}