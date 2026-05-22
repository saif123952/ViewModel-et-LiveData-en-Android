package com.example.lab18;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private ScoreProcessor logicHandler;
    private TextView resultDisplay;
    private Button plusBtn, minusBtn, resetBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison des composants graphiques
        initViews();

        // Initialisation du ViewModel
        logicHandler = new ViewModelProvider(this).get(ScoreProcessor.class);

        // Abonnement aux changements de données
        subscribeToUpdates();

        // Configuration des interactions
        setupActions();
    }

    private void initViews() {
        resultDisplay = findViewById(R.id.display_result);
        plusBtn = findViewById(R.id.add_button);
        minusBtn = findViewById(R.id.sub_button);
        resetBtn = findViewById(R.id.clear_action);
    }

    private void subscribeToUpdates() {
        logicHandler.getScoreStream().observe(this, currentVal -> {
            resultDisplay.setText(String.valueOf(currentVal));
        });
    }

    private void setupActions() {
        plusBtn.setOnClickListener(v -> logicHandler.addOne());
        minusBtn.setOnClickListener(v -> logicHandler.removeOne());
        resetBtn.setOnClickListener(v -> logicHandler.resetValue());
    }
}
