package com.example.lab08;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.widget.Toast;

public class Cat implements Animal {
    String audioUrl = "android.resource://com.example.lab08/raw/cat";

    @Override
    public String getName() {
        return "Kot";
    }

    @Override
    public int getImageResource() {
        return R.drawable.cat;
    }

    @Override
    public void makeSound(Context context) {
        Toast.makeText(context, "Miau!", Toast.LENGTH_SHORT).show();

        try {
            MediaPlayer mediaPlayer = MediaPlayer.create(context, Uri.parse(audioUrl));
            mediaPlayer.start();
        } catch (Exception e) {
            Toast.makeText(context, "Błąd", Toast.LENGTH_SHORT).show();
        }
    }
}
