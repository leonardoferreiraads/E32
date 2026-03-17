package br.com.fiap.e32;


import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button pedidos, ajudar, servicos, emergencia;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pedidos = findViewById(R.id.btnPedidos);
        ajudar = findViewById(R.id.btnAjudar);
        servicos = findViewById(R.id.btnServicos);
        emergencia = findViewById(R.id.btnEmergencia);

        pedidos.setOnClickListener(v ->
                startActivity(new Intent(this, PedidosActivity.class)));

        ajudar.setOnClickListener(v ->
                startActivity(new Intent(this, AjudarActivity.class)));

        servicos.setOnClickListener(v ->
                startActivity(new Intent(this, ServicosActivity.class)));

        emergencia.setOnClickListener(v ->
                startActivity(new Intent(this, EmergenciaActivity.class)));
    }
}