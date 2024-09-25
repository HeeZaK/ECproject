package fr.esaip.exo1;

import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Video extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video);
        Uri raw_uri = Uri.parse("android.resource://" + getPackageName()+ "/" + R.raw.bigbunny);
        VideoView myvideo = findViewById(R.id.videoView);
        myvideo.setVideoURI(raw_uri);
        myvideo.setMediaController(new MediaController(this));
        myvideo.start();
    }
}