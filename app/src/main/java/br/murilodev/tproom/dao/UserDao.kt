package br.murilodev.tproom.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import br.murilodev.tproom.model.User

@Dao
interface UserDao {
    // CREAT
    @Insert
    suspend fun insertUser(vararg user:User)

    // READ
    @Query("SELECT * FROM USER")
    fun selectAll():List<User>

    //LOGIN
    @Query("SELECT * FROM USER WHERE email = :email AND senha = :senha LIMIT 1")
    suspend fun login(email: String, senha: String): User?

    // UPDATE
    @Query("UPDATE USER SET nome = :newNome, idade = :newIdade, telefone = :newTelefone, email = :newEmail, senha = :newSenha WHERE uid = :id")
    suspend fun updateUser(id: Int, newNome: String, newIdade: Int, newTelefone: String, newEmail: String, newSenha: String)

    //DELETE
    @Query("DELETE FROM USER WHERE uid = :id")
    suspend fun deleteUser(id: Int)
}