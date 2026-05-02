package com.example.equiposbio.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.equiposbio.data.local.entity.EquiposEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EquiposDao {
    @Query(value="SELECT * FROM equiposbio ORDER BY id DESC")
    fun getAllEquipos(): Flow<List<EquiposEntity>>

    @Query(value="SELECT * FROM equiposbio ORDER BY brand ASC")
    fun getAllEquiposOrderByNombre(): Flow<List<EquiposEntity>>

    @Query(value="SELECT * FROM equiposbio WHERE id= :id")
    suspend fun getEquipoById(id:Int): EquiposEntity

    //@Insert
    //suspend fun insertEquipo(equipo: EquiposEntity)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertEquipo(equipo: EquiposEntity)

    @Update
    suspend fun updateEquipo(equipo: EquiposEntity)

    @Delete
    suspend fun deleteEquipo(equipo: EquiposEntity)
}