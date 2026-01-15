package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    EditText dlugosc;
    CheckBox maleLitery;
    CheckBox duzeLitery;
    CheckBox cyfry;
    CheckBox znakiSpecjalne;
    TextView mocHasla;
    TextView hasloText;
    Button generujHaslo
    ;@Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        dlugosc = findViewById(R.id.editTextNumberDlugosc);
        maleLitery = findViewById(R.id.checkBoxMaleLitery);
        duzeLitery = findViewById(R.id.checkBoxDuzeLitery);
        cyfry = findViewById(R.id.checkBoxCyfry);
        znakiSpecjalne = findViewById(R.id.checkBoxZnakiSpecjalne);
        mocHasla = findViewById(R.id.textViewMocHasla);
        hasloText = findViewById(R.id.textViewHaslo);
        generujHaslo = findViewById(R.id.buttonGeneruj);
        generujHaslo.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        boolean czyMaleLitery = maleLitery.isChecked();
                        boolean czyCyfry = cyfry.isChecked();
                        boolean czyDuzeLitery = duzeLitery.isChecked();
                        boolean czyZnakiSpecjalne = znakiSpecjalne.isChecked();
                        int dlugoscHasla = Integer.parseInt(dlugosc.getText().toString());
                        String haslo = generujHaslo(dlugoscHasla,czyMaleLitery,czyDuzeLitery,czyCyfry,czyZnakiSpecjalne);

                        haslo = fryfalnie(haslo);
                        hasloText.setText(haslo);
                        int liczbaSpelnionychWarunkow = 0;
                        if(czyMaleLitery){
                            liczbaSpelnionychWarunkow++;
                        }
                        if(czyDuzeLitery){
                            liczbaSpelnionychWarunkow++;
                        }
                        if(czyCyfry){
                            liczbaSpelnionychWarunkow++;
                        }
                        if(czyZnakiSpecjalne){
                            liczbaSpelnionychWarunkow++;
                        }
                        if(liczbaSpelnionychWarunkow == 4 && haslo.length() >= 12){
                            mocHasla.setText("Silne haslo");
                            hasloText.setTextColor(Color.GREEN);
                        }else if(liczbaSpelnionychWarunkow >= 3 && haslo.length() >= 9){
                            mocHasla.setText("dobre haslo");
                            hasloText.setTextColor(Color.GREEN);
                        }else
                        {
                            mocHasla.setText("Slabe");
                        }


                    }
                }
        );
    }


    /**
    Nazwa metody generujHaslo
    parametry
        liczbaLiter - liczba calkowita przechowujaca dlugosc hasla
        czyMale - zmianna logiczna czy w haslie wystepuja male liczby
        czyDuze - zmienna logiczna czy w hasle wystepuja duze litery
        czyZnaki - zmienna logiczna czy w haslie wystepuja znaki
        czyCyfry - zmienna logiczna czy w haslie wystepuja liczby
     zwracana wartosc zmienna tekstowa przechowujaca haslo



     */
    private String generujHaslo(int liczbaLiter, boolean czymale, boolean czyduze, boolean czycyfry , boolean czyznakiSpecjalne){
        String haslo = "";
        String maleLitery = "qwertyuiopasdfghjklzxcvbnm";
        String duzeLitery = "QWERTYUIOPASDFGHJKLZXCVBNM";
        String cyfry = "1234567890";
        String wszystkieZnaki = "";
        String znakiSpejcalne = "!@#$%^&*()<>?:|{}|";
        Random random = new Random();

        if(czymale){
            int i = random.nextInt((maleLitery.length()));
            haslo+= maleLitery.charAt(i);
            wszystkieZnaki += maleLitery;
        }
        if(czycyfry){
            int i = random.nextInt((cyfry.length()));
            haslo+= cyfry.charAt(i);
            wszystkieZnaki += cyfry;
        }
        if(czyduze){
            int i = random.nextInt((duzeLitery.length()));
            haslo+= duzeLitery.charAt(i);
            wszystkieZnaki += duzeLitery;
        }
        if(czyznakiSpecjalne){
            int i = random.nextInt((znakiSpejcalne.length()));
            haslo+= znakiSpejcalne.charAt(i);
            wszystkieZnaki += znakiSpejcalne;
        }
        while(haslo.length() < liczbaLiter){
            int i = random.nextInt(wszystkieZnaki.length());
            haslo+= wszystkieZnaki.charAt(i);
        }
        Toast.makeText(this, haslo, Toast.LENGTH_SHORT).show();
        return haslo;
    }
    private String fryfalnie(String haslo){
        String wyfyrlane = "";
        Random random = new Random();
        while(haslo.length()>2){
            int i = random.nextInt(haslo.length() - 2)+1;
            wyfyrlane += haslo.charAt(i);
            haslo = haslo.substring(0,i) + haslo.substring(i+1);
        }
        int index1 = random.nextInt( wyfyrlane.length());
        wyfyrlane = wyfyrlane.substring(0,index1) + haslo.charAt(0) + wyfyrlane.substring(index1,wyfyrlane.length());
        int index2 = random.nextInt( wyfyrlane.length());
        wyfyrlane = wyfyrlane.substring(0,index2) + haslo.charAt(1) + wyfyrlane.substring(index2,wyfyrlane.length());
        Toast.makeText(this, wyfyrlane, Toast.LENGTH_SHORT).show();
        return wyfyrlane;

    }
}