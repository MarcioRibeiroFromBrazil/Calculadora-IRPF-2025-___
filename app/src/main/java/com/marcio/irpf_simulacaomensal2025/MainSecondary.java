package com.marcio.irpf_simulacaomensal2025;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class MainSecondary extends AppCompatActivity {

    private EditText editRendimentoTributavel;
    private EditText editPrevidenciaOficial;
    private EditText editDependentes;
    private EditText editPrevidenciaPrivada;
    private EditText editFunpresp;
    private EditText editFapi;
    private EditText editCarneLeao;
    private EditText editDeducaoNormal;
    private EditText editBaseCalculoNormal;
    private EditText editFaixaCalculo1;
    private EditText editFaixaCalculo2;
    private EditText editFaixaCalculo3;
    private EditText editFaixaCalculo4;
    private EditText editFaixaCalculo5;
    private EditText editValorImpostoF1;
    private EditText editValorImpostoF2;
    private EditText editValorImpostoF3;
    private EditText editValorImpostoF4;
    private EditText editValorImpostoF5;
    private EditText editTotalImpostoDevido;
    private EditText editAliquotaInicial;
    private EditText editAliquotaAplicada;
    private EditText editTotalFaixas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_secondary);



        editRendimentoTributavel = findViewById(R.id.editRendimentoTributavel);
        editPrevidenciaOficial = findViewById(R.id.editPrevidenciaOficial);
        editDependentes = findViewById(R.id.editDependentes);
        editPrevidenciaPrivada = findViewById(R.id.editPrevidenciaPrivada);
        editFunpresp = findViewById(R.id.editFunpresp);
        editFapi = findViewById(R.id.editFapi);
        editCarneLeao = findViewById(R.id.editCarneLeao);
        editDeducaoNormal = findViewById(R.id.editDeducaoNormal);
        editBaseCalculoNormal = findViewById(R.id.editBaseCalculoNormal);
        editFaixaCalculo1 = findViewById(R.id.editFaixaCalculo1);
        editFaixaCalculo2 = findViewById(R.id.editFaixaCalculo2);
        editFaixaCalculo3 = findViewById(R.id.editFaixaCalculo3);
        editFaixaCalculo4 = findViewById(R.id.editFaixaCalculo4);
        editFaixaCalculo5 = findViewById(R.id.editFaixaCalculo5);
        editValorImpostoF1 = findViewById(R.id.editValorImpostoF1);
        editValorImpostoF2 = findViewById(R.id.editValorImpostoF2);
        editValorImpostoF3 = findViewById(R.id.editValorImpostoF3);
        editValorImpostoF4 = findViewById(R.id.editValorImpostoF4);
        editValorImpostoF5 = findViewById(R.id.editValorImpostoF5);
        editTotalImpostoDevido = findViewById(R.id.editTotalImpostoDevido);
        editAliquotaInicial = findViewById(R.id.editAliquotaInicial);
        editAliquotaAplicada = findViewById(R.id.editAliquotaAplicada);
        editTotalFaixas = findViewById(R.id.editTotalFaixas);
        Button button2 = findViewById(R.id.Button2);

        /* BOTÃO LIMPAR TELA */

        button2.setOnClickListener(view -> {

            Intent intent = new Intent(MainSecondary.this, MainSecondary.class);
            startActivity(intent);
        });


    }

    @SuppressLint({"SetTextI18n", "SuspiciousIndentation"})
    public void calcular(View view) {


        /* VARIÁVEIS DE ENTRADA DO USUÁRIO =====================================================================================================================================*/

        double RendimentoTributavel = Double.parseDouble(editRendimentoTributavel.getText().toString());
        double PrevidenciaOficial = Double.parseDouble(editPrevidenciaOficial.getText().toString());
        double Dependentes = Double.parseDouble(editDependentes.getText().toString());
        double PrevidenciaPrivada = Double.parseDouble(editPrevidenciaPrivada.getText().toString());
        double Funpresp = Double.parseDouble(editFunpresp.getText().toString());
        double Fapi = Double.parseDouble(editFapi.getText().toString());
        double CarneLeao = Double.parseDouble(editCarneLeao.getText().toString());

        /* VARIÁVEIS DE CÁLCULO ===============================================================================================================================================*/

        double DeducaoNormal = PrevidenciaOficial + Dependentes * 189.59 + PrevidenciaPrivada + Funpresp + Fapi + CarneLeao;
        double BaseCalculoNormal = 0;


        /* FAIXAS DE DEDUÇÃO ==================================================================================================================================================*/

        if (DeducaoNormal <= 564.80) {

            BaseCalculoNormal = RendimentoTributavel - 564.80;

            editBaseCalculoNormal.setText("Base de cálculo simplificado = " + "R$ " + new DecimalFormat("#0.##").format(BaseCalculoNormal));
            editDeducaoNormal.setText("Dedução simplificada = " + "R$ " + new DecimalFormat("#0.##").format(564.80));

        } else if (DeducaoNormal > 564.80) {

            BaseCalculoNormal = RendimentoTributavel - DeducaoNormal;

            editBaseCalculoNormal.setText("Base de cálculo normal = " + "R$ " + new DecimalFormat("#0.##").format(BaseCalculoNormal));
            editDeducaoNormal.setText("Dedução normal = " + "R$ " + new DecimalFormat("#0.##").format(DeducaoNormal));
        }


        /* FAIXA DE CÁLCULO 1 ================================================================================================================================================*/

        double FaixaCalculo1 = BaseCalculoNormal + 0;

        if (FaixaCalculo1 < 2259.20) {
            editFaixaCalculo1.setText("Faixa 1 = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo1));

        } else if (FaixaCalculo1 > 2259.20) {
            editFaixaCalculo1.setText("Faixa 1 = " + "R$ " + new DecimalFormat("#0.##").format(2259.20));
        }
        /* CÁLCULO IMPOSTO DEVIDO FAIXA 1 ===================================================================================================================================*/

        double ValorImpostoF1 = FaixaCalculo1 * 0;
        editValorImpostoF1.setText("Faixa 1 = " + "R$ " + new DecimalFormat("#0.####").format(ValorImpostoF1));


        /* FAIXA DE CÁLCULO 2 ===============================================================================================================================================*/

        double FaixaCalculo2 = BaseCalculoNormal - 2259.20;

        if (FaixaCalculo2 < 0) {

            FaixaCalculo2 = 0;

            editFaixaCalculo2.setText("Faixa 2 = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo2));

        } else if (FaixaCalculo2 > 567.45) {

            FaixaCalculo2 = 567.45;

            editFaixaCalculo2.setText("Faixa 2 = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo2));

        } else {
            if (FaixaCalculo2 < 564.45)

                FaixaCalculo2 = BaseCalculoNormal - 2259.20;

            editFaixaCalculo2.setText("Faixa 2  = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo2));
        }
        /* CÁLCULO IMPOSTO DEVIDO FAIXA 2 ====================================================================================================================================*/

        double ValorImpostoF2 = FaixaCalculo2 * 7.5 / 100;
        editValorImpostoF2.setText("Faixa 2 = " + "R$ " + new DecimalFormat("#0.####").format(ValorImpostoF2));




        /* FAIXA DE CÁLCULO 3 =================================================================================================================================================*/

        double FaixaCalculo3 = BaseCalculoNormal - 2259.20 - 567.45;

        if (FaixaCalculo3 < 0) {

            FaixaCalculo3 = 0;

            editFaixaCalculo3.setText("Faixa 3 = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo3));

        } else if (FaixaCalculo3 > 924.40) {

            FaixaCalculo3 = 924.40;

            editFaixaCalculo3.setText("Faixa 3 = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo3));

        } else {
            if (FaixaCalculo3 < 924.40)

                FaixaCalculo3 = BaseCalculoNormal - 2259.20 - 567.45;

            editFaixaCalculo3.setText("Faixa 3  = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo3));
        }
        /* CÁLCULO IMPOSTO DEVIDO FAIXA 3 ====================================================================================================================================*/

        double ValorImpostoF3 = FaixaCalculo3 * 15 / 100;
        editValorImpostoF3.setText("Faixa 3 = " + "R$ " + new DecimalFormat("#0.####").format(ValorImpostoF3));



        /* FAIXA DE CÁLCULO 4 =================================================================================================================================================*/

        double FaixaCalculo4 = BaseCalculoNormal - 2259.20 - 567.45 - 924.40;

        if (FaixaCalculo4 < 0) {

            FaixaCalculo4 = 0;

            editFaixaCalculo4.setText("Faixa 4 = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo4));

        } else if (FaixaCalculo4 > 913.63) {

            FaixaCalculo4 = 913.63;

            editFaixaCalculo4.setText("Faixa 4 = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo4));

        } else {
            if (FaixaCalculo4 < 913.63)

                FaixaCalculo4 = BaseCalculoNormal - 2259.20 - 567.45 - 924.40;

            editFaixaCalculo4.setText("Faixa 4  = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo4));
        }
        /* CÁLCULO IMPOSTO DEVIDO FAIXA 4 ====================================================================================================================================*/

        double ValorImpostoF4 = FaixaCalculo4 * 22.5 / 100;
        editValorImpostoF4.setText("Faixa 4 = " + "R$ " + new DecimalFormat("#0.####").format(ValorImpostoF4));



        /* FAIXA DE CÁLCULO 5 =================================================================================================================================================*/

        double FaixaCalculo5 = BaseCalculoNormal - 2259.20 - 567.45 - 924.40 - 913.63;

        if (FaixaCalculo5 < 0) {

            FaixaCalculo5 = 0;

            editFaixaCalculo5.setText("Faixa 5 = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo5));

        } else if (FaixaCalculo5 > 0) {

            FaixaCalculo5 = BaseCalculoNormal - 2259.20 - 567.45 - 924.40 - 913.63;

            editFaixaCalculo5.setText("Faixa 5 = " + "R$ " + new DecimalFormat("#0.##").format(FaixaCalculo5));

        }
        /* CÁLCULO IMPOSTO DEVIDO FAIXA 5 ====================================================================================================================================*/

        double ValorImpostoF5 = FaixaCalculo5 * 27.5 / 100;
        editValorImpostoF5.setText("Faixa 5 = " + "R$ " + new DecimalFormat("#0.####").format(ValorImpostoF5));


        /* TOTAL IMPOSTO DEVIDO ==============================================================================================================================================*/

        double TotalImpostoDevido = ValorImpostoF1 + ValorImpostoF2 + ValorImpostoF3 + ValorImpostoF4 + ValorImpostoF5;
        editTotalImpostoDevido.setText("IMPOSTO = " + "R$ " + new DecimalFormat("#0.##").format(TotalImpostoDevido));

        double TotalFaixas = BaseCalculoNormal;
        editTotalFaixas.setText("= " + "R$ " + new DecimalFormat("#0.###").format(TotalFaixas));

        /* CALCULO FAIXAS DESCONTO APLICADAS ==================================================================================================================================*/

        if (TotalFaixas <= 2259.20) {

            editAliquotaInicial.setText("Aliquota inicialmente aplicada= " + new DecimalFormat("#0.###").format(0.0) + "%");

        } else if (!(TotalFaixas >= 2259.21) || (TotalFaixas <= 2826.65)) {

            editAliquotaInicial.setText("Aliquota inicialmente aplicada= " + new DecimalFormat("#0.###").format(7.5) + "%");

        } else if (!(TotalFaixas >= 2826.66) || (TotalFaixas <= 3751.05)) {

            editAliquotaInicial.setText("Aliquota inicialmente aplicada= " + new DecimalFormat("#0.###").format(15.0) + "%");

        } else if (!(TotalFaixas >= 3751.06) || (TotalFaixas <= 4664.68)) {

            editAliquotaInicial.setText("Aliquota inicialmente aplicada= " + new DecimalFormat("#0.###").format(22.5) + "%");

        } else if (TotalFaixas > 4664.68)
            editAliquotaInicial.setText("Aliquota inicialmente aplicada = " + new DecimalFormat("#0.###").format(27.5) + "%");

        double AliquotaAplicada = (TotalImpostoDevido * 100) / RendimentoTributavel;
        editAliquotaAplicada.setText("Aliquota efetivamente aplicada = " + new DecimalFormat("#0.##").format(AliquotaAplicada) + "%");
    }

}


