package com.example.patients

import android.content.Context
import androidx.room.Room
import com.example.patients.data.OfflinePatientRepository
import com.example.patients.data.PatientRepository
import com.example.patients.data.local.AppDatabase
import com.example.patients.data.local.ProfilRepository
import com.example.patients.data.local.UserPreferencesRepository
import com.example.patients.data.local.dataStore
import com.example.patients.data.local.profilDataStore

// MODÈLE : fusionnez avec VOTRE AppContainer / DefaultAppContainer du Ch.4
// (gardez votre `api` Retrofit existante).
interface AppContainer {
    val patientRepository: PatientRepository
    val userPreferencesRepository: UserPreferencesRepository
    val profilRepository: ProfilRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {

    // private val api: PatientApiService = ...   (inchangé, Ch.4)

    // La base est créée UNE seule fois
    private val database by lazy {
        Room.databaseBuilder(context, AppDatabase::class.java, "patients.db").build()
    }

    override val userPreferencesRepository by lazy {
        UserPreferencesRepository(context.dataStore)
    }

    override val profilRepository by lazy {
        ProfilRepository(context.profilDataStore)
    }

    // Une seule ligne change : NetworkPatientRepository(api) -> OfflinePatientRepository(...)
    override val patientRepository: PatientRepository by lazy {
        OfflinePatientRepository(api, database.patientDao(), userPreferencesRepository)
    }
}

// Dans PatientsApplication.onCreate() :
//     container = DefaultAppContainer(this)
