package br.murilodev.tproom.view

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import br.murilodev.tproom.R
import br.murilodev.tproom.dao.UserDao
import br.murilodev.tproom.databinding.ActivityMainBinding
import br.murilodev.tproom.db.AppDatabase
import br.murilodev.tproom.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var db: AppDatabase
    private lateinit var dao: UserDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "db-user"
        ).fallbackToDestructiveMigration()
            .build()

        dao = db.userDao()

        binding.btnCadastrar.setOnClickListener {

            val nome = binding.edtNome.text.toString()
            val idade = binding.edtIdade.text.toString()
            val telefone = binding.edtTelefone.text.toString()
            val email = binding.edtEmail.text.toString()
            val senha = binding.edtSenha.text.toString()

            val user = User(0, nome, idade.toInt(), telefone, email, senha)

            lifecycleScope.launch(Dispatchers.IO) {
                dao.insertUser(user)
            }

            binding.edtNome.text.clear()
            binding.edtIdade.text.clear()
            binding.edtTelefone.text.clear()
            binding.edtEmail.text.clear()
            binding.edtSenha.text.clear()

            Toast.makeText(applicationContext,"Cadastrado",Toast.LENGTH_SHORT).show()
        }

        binding.btnBuscar.setOnClickListener {
            lifecycleScope.launch {
                val list = withContext(Dispatchers.IO){
                    dao.selectAll()
                }
                list.forEach {
                    Log.d("USER","ID: ${it.uid} - Nome: ${it.nome} - Idade: ${it.idade} - Telefone: ${it.telefone} - Email: ${it.email} - Senha: ${it.senha}" )
                }
            }
            Toast.makeText(this, "Consulte o LogCat!", Toast.LENGTH_SHORT).show()
        }

        binding.btnAtualizar.setOnClickListener{
            val idText = binding.edtId.text.toString()
            val nome = binding.edtNome.text.toString()
            val idadeText = binding.edtIdade.text.toString()
            val telefone = binding.edtTelefone.text.toString()
            val email = binding.edtEmail.text.toString()
            val senha = binding.edtSenha.text.toString()

            if (idText.isNotEmpty() && idadeText.isNotEmpty()) {
                val id = idText.toInt()
                val idade = idadeText.toInt()

                lifecycleScope.launch(Dispatchers.IO) {
                    dao.updateUser(id, nome, idade, telefone, email, senha)
                }

                Toast.makeText(this, "Usuário atualizado", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Informe o ID e os campos a atualizar!", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnDeletar.setOnClickListener {
            val idText = binding.edtId.text.toString()

            if (idText.isNotEmpty()) {
                val id = idText.toInt()

                lifecycleScope.launch(Dispatchers.IO) {
                    dao.deleteUser(id)
                }

                Toast.makeText(this, "Usuário excluído", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Informe o ID para excluir!", Toast.LENGTH_SHORT).show()
            }
        }

        binding.fabAvanca.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}