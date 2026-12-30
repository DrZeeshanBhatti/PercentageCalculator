package com.drzeeshan.percentagecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Step-1 create object
        //Step-2 Bind view with java object
        Button btnCheck = findViewById(R.id.btnCheck);
        TextView txtResult = findViewById(R.id.txtResult);

        EditText txtMarks = findViewById(R.id.txtMarks);
        EditText txtTotal = findViewById(R.id.txtTotalMArks);

        // Step-3 create onclicklistener method
        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Step-4 custom logic
                Double marks = Double.parseDouble(txtMarks.getText().toString());
                Double totalMarks = Double.parseDouble(txtTotal.getText().toString());

                Double ans = marks / totalMarks * 100;

                txtResult.setText("" + ans + "%");

            }
        });
    }
}