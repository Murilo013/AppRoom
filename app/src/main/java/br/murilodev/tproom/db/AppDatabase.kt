package br.murilodev.tproom.db

import androidx.room.Database
import androidx.room.RoomDatabase
import br.murilodev.tproom.dao.UserDao
import br.murilodev.tproom.model.User

@Database(entities = [User::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao

}