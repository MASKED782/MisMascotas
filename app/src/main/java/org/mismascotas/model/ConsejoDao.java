package org.mismascotas.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ConsejoDao {
    @Insert
    void insertarTodos(List<Consejo> consejos);

    @Query("SELECT COUNT(*) FROM consejos")
    int contar();

    @Query("SELECT * FROM consejos WHERE especie = :especie ORDER BY id")
    List<Consejo> listarPorEspecie(String especie);
}
