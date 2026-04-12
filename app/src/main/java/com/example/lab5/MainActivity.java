package com.example.lab5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textView = findViewById(R.id.first_activity_text_view);

        textView.setOnClickListener(moveToNextScreen());
    }

    private View.OnClickListener moveToNextScreen() {
        return view -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);

            String transmittedString = "string to transmit";
            intent.putExtra("transmittedString", transmittedString);

            Integer transmittedInt = 12;
            intent.putExtra("transmittedInt", transmittedInt);

            Boolean transmittedBoolean = false;
            intent.putExtra("transmittedBoolean", transmittedBoolean);

            startActivity(intent);
        };
    }
}