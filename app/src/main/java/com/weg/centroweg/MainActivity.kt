package com.weg.centroweg

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editMaquina: EditText
    private lateinit var editProduzidas: EditText
    private lateinit var editRejeitadas: EditText
    private lateinit var spinnerTurno: Spinner
    private lateinit var btnGerarRelatorio: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicialização dos componentes
        editMaquina = findViewById(R.id.editMaquina)
        editProduzidas = findViewById(R.id.editProduzidas)
        editRejeitadas = findViewById(R.id.editRejeitadas)
        spinnerTurno = findViewById(R.id.spinnerTurno)
        btnGerarRelatorio = findViewById(R.id.btnGerarRelatorio)

        // Configuração do Spinner de Turnos
        val turnos = arrayOf("Matutino", "Vespertino", "Noturno")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, turnos)
        spinnerTurno.adapter = adapter

        btnGerarRelatorio.setOnClickListener {
            executarFluxoProducao()
        }
    }

    private fun executarFluxoProducao() {
        val maquina = editMaquina.text.toString().trim()
        val turno = spinnerTurno.selectedItem.toString()

        // Desafio Extra 2: Validação com toIntOrNull()
        val produzidas = editProduzidas.text.toString().toIntOrNull()
        val rejeitadas = editRejeitadas.text.toString().toIntOrNull()

        if (maquina.isEmpty() || produzidas == null || rejeitadas == null) {
            Toast.makeText(this, "Por favor, preencha todos os campos corretamente!", Toast.LENGTH_SHORT).show()
            return
        }

        if (rejeitadas > produzidas) {
            editRejeitadas.error = "As peças rejeitadas não podem ser maiores que as produzidas"
            return
        }

        // Regras de Negócio: Cálculos
        val aprovadas = produzidas - rejeitadas

        // Evita divisão por zero se a produção informada for 0
        val percentualRejeicao = if (produzidas > 0) {
            (rejeitadas.toDouble() * 100.0) / produzidas.toDouble()
        } else {
            0.0
        }

        // Classificação da Situação
        val situacao = when {
            percentualRejeicao <= 3.0 -> "Excelente"
            percentualRejeicao <= 7.0 -> "Atenção"
            else -> "Crítica"
        }

        // Etapa 4 e 5: Criar Intent e Enviar dados
        val intent = Intent(this, RelatorioActivity::class.java).apply {
            putExtra("MAQUINA", maquina)
            putExtra("TURNO", turno)
            putExtra("PRODUZIDAS", produzidas)
            putExtra("REJEITADAS", rejeitadas)
            putExtra("APROVADAS", aprovadas)
            putExtra("PERCENTUAL", percentualRejeicao)
            putExtra("SITUACAO", situacao)
        }
        startActivity(intent)
    }
}