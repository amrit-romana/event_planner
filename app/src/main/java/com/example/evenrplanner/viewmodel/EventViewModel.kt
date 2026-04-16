package com.example.evenrplanner.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.evenrplanner.data.AppDatabase
import com.example.evenrplanner.data.Event
import com.example.evenrplanner.data.EventDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class EventViewModel(application: Application) : AndroidViewModel(application) {
    private val eventDao: EventDao = AppDatabase.getDatabase(application).eventDao()
    val allEvents: Flow<List<Event>> = eventDao.getAllEvents()

    fun insertEvent(event: Event) {
        viewModelScope.launch {
            eventDao.insertEvent(event)
        }
    }

    fun updateEvent(event: Event) {
        viewModelScope.launch {
            eventDao.updateEvent(event)
        }
    }

    fun deleteEvent(event: Event) {
        viewModelScope.launch {
            eventDao.deleteEvent(event)
        }
    }
    
    suspend fun getEventById(id: Int): Event? {
        return eventDao.getEventById(id)
    }
}
