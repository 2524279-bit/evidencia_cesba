package com.example.evidencia_cesba;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private ImageView imgEvidencia;
    private Bitmap capturedBitmap;
    private EditText etDia, etMes, etAnio, etTitulo, etDescripcion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ajuste de márgenes del sistema (evita colisiones con la barra de estado)
        drawerLayout = findViewById(R.id.drawerLayout);
        ViewCompat.setOnApplyWindowInsetsListener(drawerLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Abrir el menú lateral al hacer clic en el ícono de menú superior
        ImageView btnMenu = findViewById(R.id.btnMenu);
        if (btnMenu != null) {
            btnMenu.setOnClickListener(v -> drawerLayout.open());
        }

        imgEvidencia = findViewById(R.id.imgEvidencia);
        Button btnFoto = findViewById(R.id.btnFoto);
        Button btnGuardar = findViewById(R.id.btnGuardar);

        etDia = findViewById(R.id.etDia);
        etMes = findViewById(R.id.etMes);
        etAnio = findViewById(R.id.etAnio);
        etTitulo = findViewById(R.id.etTitulo);
        etDescripcion = findViewById(R.id.etDescripcion);

        ActivityResultLauncher<Void> takePictureLauncher = registerForActivityResult(
                new ActivityResultContracts.TakePicturePreview(),
                bitmap -> {
                    if (bitmap != null && imgEvidencia != null) {
                        capturedBitmap = bitmap;
                        imgEvidencia.setImageBitmap(bitmap);
                    }
                }
        );

        ActivityResultLauncher<String> requestPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    if (isGranted) {
                        takePictureLauncher.launch(null);
                    }
                }
        );

        if (btnFoto != null) {
            btnFoto.setOnClickListener(v -> {
                if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA)
                        == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    takePictureLauncher.launch(null);
                } else {
                    requestPermissionLauncher.launch(android.Manifest.permission.CAMERA);
                }
            });
        }

        if (btnGuardar != null) {
            btnGuardar.setOnClickListener(v -> {
                String dia = etDia != null ? etDia.getText().toString().trim() : "";
                String mes = etMes != null ? etMes.getText().toString().trim() : "";
                String anio = etAnio != null ? etAnio.getText().toString().trim() : "";
                String titulo = etTitulo != null ? etTitulo.getText().toString().trim() : "";
                String descripcion = etDescripcion != null ? etDescripcion.getText().toString().trim() : "";

                Evidencia evidencia = new Evidencia(dia, mes, anio, titulo, descripcion, capturedBitmap);
                EvidenciaStore.addEvidencia(evidencia);

                Toast.makeText(this, "Evidencia guardada con éxito", Toast.LENGTH_SHORT).show();

                // Limpiar campos
                if (etDia != null) etDia.setText("");
                if (etMes != null) etMes.setText("");
                if (etAnio != null) etAnio.setText("");
                if (etTitulo != null) etTitulo.setText("");
                if (etDescripcion != null) etDescripcion.setText("");
                if (imgEvidencia != null) {
                    imgEvidencia.setImageResource(android.R.drawable.ic_menu_gallery);
                }
                capturedBitmap = null;
            });
        }

        // Navegación hacia la segunda pantalla (EvidenciasActivity)
        NavigationView navigationView = findViewById(R.id.navigationView);
        if (navigationView != null) {
            navigationView.setNavigationItemSelectedListener(item -> {
                if (item.getItemId() == R.id.menu_evidencias) {
                    Intent intent = new Intent(MainActivity.this, EvidenciasActivity.class);
                    startActivity(intent);
                    drawerLayout.close();
                    return true;
                }
                return false;
            });
        }
    }
}
