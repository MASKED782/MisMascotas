package org.mismascotas.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface MedicamentoDao {
    @Insert
    long insertar(Medicamento m);

    @Query("SELECT * FROM medicamentos WHERE mascotaId = :mascotaId ORDER BY id")
    List<Medicamento> listarPorMascota(int mascotaId);

    @Query("DELETE FROM medicamentos WHERE mascotaId = :mascotaId")
    int eliminarPorMascota(int mascotaId);
}
