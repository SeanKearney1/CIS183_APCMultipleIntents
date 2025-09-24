package com.example.cis183_apcmultipleintents;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class circle extends AppCompatActivity {

    ArrayAdapter<String> spinnerAdapter_circ;
    EditText et_circ_radius;
    Spinner sp_circ_shapes;
    TextView tv_circ_areaPerimeter;
    Intent squareIntent;
    Intent rectangleIntent;
    Intent triangleIntent;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_circle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        et_circ_radius = findViewById(R.id.et_circ_radius);

        sp_circ_shapes = findViewById(R.id.sp_circ_shapes);
        tv_circ_areaPerimeter = findViewById(R.id.tv_circ_areaPerimeterCircle);

        String[] rect_shapes = new String[]{"Square","Rectangle","Circle","Triangle"};

        spinnerAdapter_circ = new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,rect_shapes);
        sp_circ_shapes.setAdapter(spinnerAdapter_circ);
        sp_circ_shapes.setSelection(2);


        squareIntent = new Intent(circle.this,MainActivity.class);
        rectangleIntent = new Intent(circle.this,rectangle.class);
        triangleIntent = new Intent(circle.this,triangle.class);


        setupSpinnerChangeListener();
        textChangeListenerCircle();
    }




    public void setupSpinnerChangeListener() {
        sp_circ_shapes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) { //square
                    startActivity(squareIntent);
                }
                else if (position == 1) { //rectangle
                    startActivity(rectangleIntent);
                }
                else if (position == 3) { //triangle
                    startActivity(triangleIntent);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    public void textChangeListenerCircle() {
        et_circ_radius.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                setRadius(et_circ_radius.getText().toString());
            }
        });
    }
    public void setRadius(String str_radius) {

        if (str_radius.isEmpty()) { return; }
        double radius = Double.parseDouble(str_radius);
        double area = 3.14*Math.pow(radius,2);
        double circumference = radius*2*3.14;
        String str_output = ("Area: "+area+"  Circumference: "+circumference);
        tv_circ_areaPerimeter.setText(str_output);
    }
}