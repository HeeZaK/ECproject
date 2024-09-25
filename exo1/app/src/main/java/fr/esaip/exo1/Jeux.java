package fr.esaip.exo1;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Jeux extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_jeux);
        // Recupération de l'intent
        Intent i = getIntent();

        // Récupération du message pour connaitre le jeu à lancer
        String games= i.getStringExtra("games");
        // Récupération du webview
        WebView wbJeux = findViewById(R.id.webview);
        //activation du javascript
        WebSettings wb = wbJeux.getSettings();
        wb.setJavaScriptEnabled(true);
        // LAncement du jeu
        if(games.equals("DJ")){
            wbJeux.loadUrl("file:///android_asset/doodleJump/index.html");
        }else if(games.equals("FB")){
            wbJeux.loadUrl("file:///android_asset/flappyBird/index.html");
        }else{
            wbJeux.loadUrl("file:///android_asset/puissance4/index.html");
        }
    }
}