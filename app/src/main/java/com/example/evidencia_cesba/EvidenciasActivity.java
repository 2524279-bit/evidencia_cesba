package com.example.evidencia_cesba;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class EvidenciasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_evidencias);

        RecyclerView rvEvidencias = findViewById(R.id.rvEvidencias);
        if (rvEvidencias != null) {
            rvEvidencias.setLayoutManager(new LinearLayoutManager(this));
            EvidenciaAdapter adapter = new EvidenciaAdapter(EvidenciaStore.getEvidenciaList());
            rvEvidencias.setAdapter(adapter);
        }
    }
}
