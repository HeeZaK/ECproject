package fr.esaip.exopad;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Pad extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pad);

    }

    public void song(View v){
        // Récupération du message pour connaitre le son à lancer
        String Tag= v.getTag().toString();

        // Lancement du son
        if(Tag.equals("son_un")){
            MediaPlayer mp= MediaPlayer.create(Pad.this,R.raw.song1);
            mp.start();
        }else if (Tag.equals("son_deux")){
            MediaPlayer mp= MediaPlayer.create(Pad.this,R.raw.song2);
            mp.start();
        }else if (Tag.equals("son_trois")){
            MediaPlayer mp= MediaPlayer.create(Pad.this,R.raw.song3);
            mp.start();
        }else if (Tag.equals("son_quatre")){
            MediaPlayer mp= MediaPlayer.create(Pad.this,R.raw.song4);
            mp.start();
        }else if (Tag.equals("son_cinq")){
            MediaPlayer mp= MediaPlayer.create(Pad.this,R.raw.song5);
            mp.start();
        }else if (Tag.equals("son_six")){
            MediaPlayer mp= MediaPlayer.create(Pad.this,R.raw.song6);
            mp.start();
        }else if (Tag.equals("son_sept")){
            MediaPlayer mp= MediaPlayer.create(Pad.this,R.raw.song7);
            mp.start();
        }else if (Tag.equals("son_huit")){
            MediaPlayer mp= MediaPlayer.create(Pad.this,R.raw.song8);
            mp.start();
        }
    }
}