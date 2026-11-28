package com.br.mateus.posmoveis.appsqlite

import android.content.ContentValues
import android.content.Intent
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.br.mateus.posmoveis.appsqlite.database.DatabaseHandler
import com.br.mateus.posmoveis.appsqlite.databinding.ActivityMainBinding
import com.br.mateus.posmoveis.appsqlite.entity.Cadastro
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var banco: DatabaseHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        this.banco = DatabaseHandler.getInstance(this)

        if (intent.getIntExtra("id", 0) != 0) {
            binding.btnIncluir.visibility = View.GONE

            binding.edTxtCodigo.setText(intent.getIntExtra("id", 0).toString())
            binding.edTxtNome.setText(intent.getStringExtra("nome"))
            binding.edTxtTelefone.setText(intent.getStringExtra("telefone"))
        } else {
            binding.txtLblCodigo.visibility = View.GONE
            binding.edTxtCodigo.visibility = View.GONE
            binding.btnAlterar.visibility = View.GONE
            binding.btnExcluir.visibility = View.GONE
            binding.btnPesquisar.visibility = View.GONE
        }

        this.binding.btnIncluir.setOnClickListener {
            btnIncluirClick()
        }

        this.binding.btnAlterar.setOnClickListener {
            btnAlterarClick()
        }

        this.binding.btnExcluir.setOnClickListener {
            btnExcluirClick()
        }

        this.binding.btnPesquisar.setOnClickListener {
            btnPesquisarClick()
        }
    }

    fun btnIncluirClick() {
        val cadastro = Cadastro(
            0,
            binding.edTxtNome.text.toString(),
            binding.edTxtTelefone.text.toString(),
        )

        banco.inserir(cadastro)

        Toast.makeText(this, "Sucesso", Toast.LENGTH_SHORT).show()
        finish()
    }

    fun btnAlterarClick() {
        val cadastro = Cadastro(
            binding.edTxtCodigo.text.toString().toInt(),
            binding.edTxtNome.text.toString(),
            binding.edTxtTelefone.text.toString(),
        )

        banco.alterar(cadastro)

        Toast.makeText(this, "Sucesso", Toast.LENGTH_SHORT).show()
        finish()
    }

    fun btnExcluirClick() {

        val builder = AlertDialog.Builder(this)
        builder.setTitle("Confirma a exclusão?")
        builder.setCancelable(false)
        builder.setNegativeButton("Cancelar", null)
        builder.setPositiveButton("Confirmar", { dialog, which ->
            banco.excluir(binding.edTxtCodigo.text.toString().toInt())

            Toast.makeText(this, "Sucesso", Toast.LENGTH_SHORT).show()
            finish()
        })
        builder.show()
    }

    fun btnPesquisarClick() {
        val cadastro: Cadastro? = banco.pesquisar(binding.edTxtCodigo.text.toString().toInt())

        if (cadastro != null) {
            // é possível inserir componentes aqui via kotlin
            binding.edTxtNome.setText(cadastro.nome)
            binding.edTxtTelefone.setText(cadastro.telefone)
        } else {
            Toast.makeText(this, "Registro não encontrado", Toast.LENGTH_SHORT).show()
        }
    }
}