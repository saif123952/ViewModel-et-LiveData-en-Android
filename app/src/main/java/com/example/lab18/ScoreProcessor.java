package com.example.lab18;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/**
 * Gère l'état du compteur de manière isolée de l'interface utilisateur.
 * Cette classe survit aux changements de configuration comme la rotation.
 */
public class ScoreProcessor extends ViewModel {

    // Utilisation de MutableLiveData pour permettre les modifications internes
    private final MutableLiveData<Integer> scoreData = new MutableLiveData<>();

    public ScoreProcessor() {
        // Initialisation de la valeur par défaut
        scoreData.setValue(0);
    }

    // Augmente la valeur actuelle
    public void addOne() {
        Integer val = scoreData.getValue();
        if (val != null) {
            scoreData.setValue(val + 1);
        }
    }

    // Diminue la valeur actuelle
    public void removeOne() {
        Integer val = scoreData.getValue();
        if (val != null) {
            scoreData.setValue(val - 1);
        }
    }

    // Réinitialise le compteur
    public void resetValue() {
        scoreData.setValue(0);
    }

    // Expose les données en lecture seule pour l'activité
    public LiveData<Integer> getScoreStream() {
        return scoreData;
    }
}
