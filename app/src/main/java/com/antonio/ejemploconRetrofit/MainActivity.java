package com.antonio.ejemploconRetrofit;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ComidaAdapter adapter;
    private EditText etBusqueda;
    private Button btnBuscar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etBusqueda = findViewById(R.id.et_busqueda);
        btnBuscar = findViewById(R.id.btn_buscar);
        recyclerView = findViewById(R.id.recycler_view);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new ComidaAdapter(this, new ArrayList<>());
        recyclerView.setAdapter(adapter);

        btnBuscar.setOnClickListener(v -> {
            String query = etBusqueda.getText().toString().trim();
            if (!query.isEmpty()) {
                buscarComidas(query);
            } else {
                Toast.makeText(MainActivity.this, "Por favor busca un plato", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void buscarComidas(String query) {
        ApiInterface apiInterface = ApiClient.getClient().create(ApiInterface.class);
        Call<RespuestaComida> call = apiInterface.obtenerComidasPorNombre(query);
        call.enqueue(new Callback<RespuestaComida>() {
            @Override
            public void onResponse(Call<RespuestaComida> call, Response<RespuestaComida> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().comidas != null) {
                        adapter.setComidas(response.body().comidas);
                    } else {
                        adapter.setComidas(new ArrayList<>());
                        Toast.makeText(MainActivity.this, "No se ha encontrado", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Error buscando datos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<RespuestaComida> call, Throwable t) {
                Log.e("MainActivity", "Error: " + t.getMessage());
                Toast.makeText(MainActivity.this, "Error de red", Toast.LENGTH_SHORT).show();
            }
        });
    }
}