package com.example.patients.data.local

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.Transaction
import androidx.room.Upsert
import com.example.patients.data.Patient
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "patients")
data class PatientEntity(
    @PrimaryKey val id: String,     // l'_id MongoDB
    val nom: String,
    val prenom: String,
    val age: Int
)

@Dao
interface PatientDao {
    // Pas suspend : renvoie un Flow tout de suite, la requête s'exécute à la collecte
    @Query("SELECT * FROM patients")
    fun observerTous(): Flow<List<PatientEntity>>

    @Upsert
    suspend fun upsertTous(patients: List<PatientEntity>)

    @Query("DELETE FROM patients")
    suspend fun toutSupprimer()

    // Transaction : tout ou rien, et les observateurs ne voient jamais une table vide
    @Transaction
    suspend fun remplacerTout(patients: List<PatientEntity>) {
        toutSupprimer()
        upsertTous(patients)
    }
}

@Database(entities = [PatientEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun patientDao(): PatientDao
}

// --- Conversions (Exercice 10) ---
// Un Patient sans id n'a pas encore été créé côté serveur : on ne le stocke pas (null).
fun Patient.toEntity(): PatientEntity? {
    val identifiant = id ?: return null
    return PatientEntity(id = identifiant, nom = nom, prenom = prenom, age = age)
}

fun PatientEntity.toPatient(): Patient =
    Patient(id = id, nom = nom, prenom = prenom, age = age)
