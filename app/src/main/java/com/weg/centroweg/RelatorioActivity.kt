package com.weg.centroweg

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RelatorioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_relatorio)

        // Mapeamento dos componentes de texto
        val txtMaquina = findViewById<TextView>(R.id.txtResMaquina)
        val txtTurno = findViewById<TextView>(R.id.txtResTurno)
        val txtProduzidas = findViewById<TextView>(R.id.txtResProduzidas)
        val txtRejeitadas = findViewById<TextView>(R.id.txtResRejeitadas)
        val txtAprovadas = findViewById<TextView>(R.id.txtResAprovadas)
        val txtPercentual = findViewById<TextView>(R.id.txtResPercentual)
        val txtSituacao = findViewById<TextView>(R.id.txtResSituacao)
        val btnNovoRegistro = findViewById<Button>(R.id.btnNovoRegistro)
        val btnCompartilhar = findViewById<Button>(R.id.btnCompartilhar)

        // Etapa 6: Receber os Dados
        val maquina = intent.getStringExtra("MAQUINA") ?: ""
        val turno = intent.getStringExtra("TURNO") ?: ""
        val produzidas = intent.getIntExtra("PRODUZIDAS", 0)
        val rejeitadas = intent.getIntExtra("REJEITADAS", 0)
        val aprovadas = intent.getIntExtra("APROVADAS", 0)
        val percentual = intent.getDoubleExtra("PERCENTUAL", 0.0)
        val situacao = intent.getStringExtra("SITUACAO") ?: ""

        // Etapa 7: Exibir os dados estruturados
        txtMaquina.text = "Máquina: $maquina"
        txtTurno.text = "Turno: $turno"
        txtProduzidas.text = "Produzidas: $produzidas"
        txtRejeitadas.text = "Rejeitadas: $rejeitadas"
        txtAprovadas.text = "Aprovadas: $aprovadas"
        txtPercentual.text = String.format("Taxa de Rejeição: %.2f%%", percentual)
        txtSituacao.text = "Situação: $situacao"

        // 🔥 Desafio Extra 1: Alterar a cor da situação dinamicamente
        when (situacao) {
            "Excelente" -> txtSituacao.setTextColor(Color.parseColor("#2E7D32")) // Verde Escuro
            "Atenção" -> txtSituacao.setTextColor(Color.parseColor("#F57F17"))   // Amarelo/Laranja
            "Crítica" -> txtSituacao.setTextColor(Color.RED)
        }

        // Voltar para a primeira tela limpando o histórico do botão voltar se desejado
        btnNovoRegistro.setOnClickListener {
            finish()
        }

        // 🔥 Desafio Extra 3: Compartilhar via Intent Implícita
        btnCompartilhar.setOnClickListener {
            val textoCompartilhar = """
                📊 RELATÓRIO DE PRODUÇÃO 📊
                Máquina: $maquina ($turno)
                Total Produzido: $produzidas
                Aprovadas: $aprovadas | Rejeitadas: $rejeitadas
                Percentual de Rejeição: ${String.format("%.2f%%", percentual)}
                Status Final: $situacao
            """.trimIndent()

            val intentCompartilhar = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, textoCompartilhar)
            }
            startActivity(Intent.createChooser(intentCompartilhar, "Compartilhar Relatório com:"))
        }
    }
}