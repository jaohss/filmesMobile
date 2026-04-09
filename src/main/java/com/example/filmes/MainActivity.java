package com.example.filmes;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
    //declaração de variaveis
        EditText editText = findViewById(R.id.Titulo);
        EditText diretor = findViewById(R.id.Diretor);
        EditText anol = findViewById(R.id.Anol);
        Button salvar = findViewById(R.id.Salvar);
        CheckBox checkBox = findViewById(R.id.cinemaBox);
        Spinner genero = findViewById(R.id.Genero);
        RatingBar estrelas = findViewById(R.id.estrelas);

        String[] generos = {"Ação", "Drama", "Comédia", "Ficção", "Terror", "Romance"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,                           // Contexto
                android.R.layout.simple_spinner_item,  // Layout do item normal
                generos                         // Seus dados
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        genero.setAdapter(adapter);

        //CheckBox
        checkBox.setOnCheckedChangeListener((buttonView,
                                             isChecked) -> {
            if (isChecked) {
                Toast.makeText(getApplicationContext(), "Opção selecionada!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getApplicationContext(), "Opção desmarcada!", Toast.LENGTH_SHORT).show();
            }


        });

        //Botão
        salvar.setOnClickListener(v -> {
            Toast.makeText(this,"Título: " + editText.getText(), Toast.LENGTH_SHORT).show();
            Toast.makeText(this,"Diretor: " + diretor.getText(), Toast.LENGTH_SHORT).show();
            Toast.makeText(this,"Ano de lançamento: " + anol.getText(), Toast.LENGTH_SHORT).show();


            String opcao = genero.getSelectedItem().toString();
            Toast.makeText(this, "Selecionado: " + opcao, Toast.LENGTH_SHORT).show();

            float nota = estrelas.getRating();

            // Exibir no Toast
            Toast.makeText(this, "Nota: " + nota + " estrelas", Toast.LENGTH_SHORT).show();
        });



    }

}