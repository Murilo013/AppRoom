package br.murilodev.tproom.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class User(
    @PrimaryKey(autoGenerate = true)
    val uid:Int,

    @ColumnInfo("nome")
    val nome: String,

    @ColumnInfo("idade")
    val idade: Int,

    @ColumnInfo("telefone")
    val telefone: String,

    @ColumnInfo("email")
    val email: String,

    @ColumnInfo("senha")
    val senha: String
)
