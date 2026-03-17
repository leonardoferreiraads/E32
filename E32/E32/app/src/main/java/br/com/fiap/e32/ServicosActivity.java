package br.com.fiap.e32;



import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ServicosActivity extends AppCompatActivity {

    Button hospital, delegacia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_servicos);

        hospital = findViewById(R.id.btnHospital);
        delegacia = findViewById(R.id.btnDelegacia);

        hospital.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com/maps/search/hospital+perto+de+mim"));
            startActivity(intent);
        });

        delegacia.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com/maps/search/delegacia+perto+de+mim"));
            startActivity(intent);
        });
    }
}