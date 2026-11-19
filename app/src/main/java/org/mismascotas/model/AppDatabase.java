package org.mismascotas.model;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {Mascota.class, Vacuna.class}, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract MascotaDao mascotaDao();
    public abstract VacunaDao vacunaDao();

    private static volatile AppDatabase INSTANCE;

    static final Migration MIGRACION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {
            database.execSQL("CREATE TABLE IF NOT EXISTS `vacunas` ("
                    + "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, "
                    + "`mascotaId` INTEGER NOT NULL, "
                    + "`nombre` TEXT, `dosis` TEXT, `fecha` TEXT, `lote` TEXT)");
        }
    };

    public static AppDatabase getInstance(Context ctx) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            ctx.getApplicationContext(),
                            AppDatabase.class, "mismascotas.db")
                            .addMigrations(MIGRACION_1_2)
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
