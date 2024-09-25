package fr.esaip.exo1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;


public class MainActivity extends AppCompatActivity {
    EditText login, pwd;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        login = findViewById(R.id.login);
        pwd = findViewById(R.id.pwd);
    }

    public void ClearFields(View v){
        login.setText("");
        pwd.setText("");
    }

    public void Close(View v){
        finishAffinity();
    }

    public static String getSHA512SecurePassword(String passwordToHash) {
        String generatedPassword = null;
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-512");
            md.update(passwordToHash.getBytes());
            byte[] bytes = md.digest();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bytes.length; i++) {
                sb.append(Integer.toString((bytes[i] & 0xff) + 0x100, 16).substring(1));
            }
            generatedPassword = sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return generatedPassword;
    }

    public void Validate(View v){
        if (login.getText().toString().isEmpty()){
            Toast.makeText(getApplicationContext(), "Saisir un login !", Toast.LENGTH_LONG).show();
        }else if (pwd.getText().toString().isEmpty()){
            Toast.makeText(getApplicationContext(), "Saisir un password !", Toast.LENGTH_LONG).show();
        }else{
            if(login.getText().toString().equals(getResources().getString(R.string.loginOk))&& getSHA512SecurePassword(pwd.getText().toString()).equals(getResources().getString(R.string.pwdOk))){
                Intent i = new Intent(MainActivity.this, Accueil.class);
                i.putExtra("msg", login.getText().toString());
                startActivity(i);
            }
        }
    }
}