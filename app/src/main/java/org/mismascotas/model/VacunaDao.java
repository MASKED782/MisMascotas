package org.mismascotas.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface VacunaDao {
    @Insert
    long insertar(Vacuna v);

    @Query("SELECT * FROM vacunas WHERE mascotaId = :mascotaId ORDER BY id")
    List<Vacuna> listarPorMascota(int mascotaId);

    @Query("DELETE FROM vacunas WHERE mascotaId = :mascotaId")
    int eliminarPorMascota(int mascotaId);
}
