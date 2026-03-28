package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText edtName;
    private Button btnShow;
    private Spinner spnPL;
    private TextView txtResult;
    private EditText edtEmail;
    private Spinner spnCity;
    private Switch swEducation;
    private CheckBox chkJava, chkAndroid, chkWeb;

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
        edtName = findViewById(R.id.edtName);
        btnShow = findViewById(R.id.btnShow);
        spnPL = findViewById(R.id.spnPL);
        txtResult = findViewById(R.id.txtResult);
        edtEmail = findViewById(R.id.edtEmail);
        spnCity = findViewById(R.id.spnCity);
        swEducation = findViewById(R.id.swEducation);
        chkJava = findViewById(R.id.chkJava);
        chkAndroid = findViewById(R.id.chkAndroid);
        chkWeb = findViewById(R.id.chkWeb);
        btnShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String msg = "";
                String name = edtName.getText().toString();
                String email = edtEmail.getText().toString();

                if(!name.isEmpty() && !email.isEmpty()){

                    msg = "Welcome " + name;

                    String city = spnCity.getSelectedItem().toString();
                    msg += "\nCity: " + city;

                    msg += "\nEmail: " + email;


                    if(swEducation.isChecked()){
                        msg += "\nEducation: ON";
                    } else {
                        msg += "\nEducation: OFF";
                    }


                    msg += "\nSkills: ";

                    if(chkJava.isChecked()){
                        msg += "Java ";
                    }
                    if(chkAndroid.isChecked()){
                        msg += "Android ";
                    }
                    if(chkWeb.isChecked()){
                        msg += "Web ";
                    }

                } else {
                    msg = "Enter Name and Email";
                }

                txtResult.setText(msg);
                Toast.makeText(MainActivity.this , msg , Toast.LENGTH_SHORT).show();
                }
        });
    }
}