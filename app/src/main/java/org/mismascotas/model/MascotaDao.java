package org.mismascotas.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface MascotaDao {
    @Insert
    long insertar(Mascota m);

    @Update
    int actualizar(Mascota m);

    @Delete
    int eliminar(Mascota m);

    @Query("SELECT * FROM mascotas ORDER BY nombre COLLATE NOCASE")
    List<Mascota> listar();

    @Query("SELECT * FROM mascotas WHERE id = :id")
    Mascota buscarPorId(int id);
}
