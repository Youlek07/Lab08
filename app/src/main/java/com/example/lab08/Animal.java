package com.example.lab08;

import android.content.Context;

public interface Animal {
    String getName();
    int getImageResource();
    void makeSound(Context context);
}
