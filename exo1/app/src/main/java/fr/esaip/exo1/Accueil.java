package fr.esaip.exo1;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.provider.AlarmClock;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.Manifest;

import com.google.android.material.snackbar.Snackbar;

public class Accueil extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);
        //ImageView imagv = findViewById(R.id.imageView2);
        Intent i = getIntent();
        String login = i.getStringExtra("msg");
        //Snackbar.make(getApplicationContext(), "Bonjour " + login, Snackbar.LENGTH_LONG);
        Toast t = new Toast(getApplicationContext());
        t.setGravity(Gravity.TOP, 0, 0);
        t.setText("Bonjour " + login);
        t.setDuration(Toast.LENGTH_LONG);
        t.show();

    }

    public void btAlarme(View v){
        Intent i = new Intent(AlarmClock.ACTION_SET_ALARM);
        i.putExtra(AlarmClock.EXTRA_MESSAGE, "Alarme NFA25");
        i.putExtra(AlarmClock.EXTRA_HOUR, 18);
        i.putExtra(AlarmClock.EXTRA_MINUTES, 15);
        startActivity(i);
    }

    public void btAppel(View v){
        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:0769108789"));
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CALL_PHONE}, 1);
            return;
        }
        startActivity(intent);
    }

    public void btEsaip(View v){
        Intent email= new Intent(Intent.ACTION_SEND);
        email.putExtra(Intent.EXTRA_EMAIL, new String[]{"test@free.fr"});
        email.putExtra(Intent.EXTRA_SUBJECT, "sujet du courriel");
        email.putExtra(Intent.EXTRA_TEXT, "corps du mail");
        email.setType("message/rfc822");
        startActivity(email);
    }

    public void btVideo(View v){
        Intent i = new Intent(Accueil.this, Video.class);
        startActivity(i);
    }

    public void btJeux(View v){
        MediaPlayer mp= MediaPlayer.create(Accueil.this,R.raw.berreta);
        mp.start();
        //recuperation pour connaitre le jeu
        //recuperation tag
        String tag= v.getTag().toString();
        //TODO lancer l'activation du jeu
        Intent i=new Intent(Accueil.this, Jeux.class);
        i.putExtra("games",tag);
        startActivity(i);
    }


    public void btQuitter(View v){
        finishAffinity();
    }
}