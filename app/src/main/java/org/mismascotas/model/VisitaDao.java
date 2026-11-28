package org.mismascotas.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface VisitaDao {
    @Insert
    long insertar(VisitaVeterinaria v);

    @Query("SELECT * FROM visitas WHERE mascotaId = :mascotaId ORDER BY id")
    List<VisitaVeterinaria> listarPorMascota(int mascotaId);

    @Query("DELETE FROM visitas WHERE mascotaId = :mascotaId")
    int eliminarPorMascota(int mascotaId);
}
