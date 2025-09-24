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

public class triangle extends AppCompatActivity {

    ArrayAdapter<String> spinnerAdapter_tria;
    EditText et_main_height;
    EditText et_main_base;
    EditText et_main_side1;
    EditText et_main_side2;
    EditText et_main_side3;
    TextView tv_tria_areaPerimeter;
    Spinner sp_tria_shapes;
    Intent squareIntent;
    Intent rectangleIntent;
    Intent circleIntent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_triangle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        et_main_height = findViewById(R.id.et_tria_height);
        et_main_base = findViewById(R.id.et_tria_base);
        et_main_side1 = findViewById(R.id.et_tria_side);
        et_main_side2 = findViewById(R.id.et_tria_side2);
        et_main_side3 = findViewById(R.id.et_tria_side3);

        sp_tria_shapes = findViewById(R.id.sp_tria_shapes);
        tv_tria_areaPerimeter = findViewById(R.id.tv_tria_areaPerimeterTriangle);

        String[] tria_shapes = new String[]{"Square","Rectangle","Circle","Triangle"};

        spinnerAdapter_tria = new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,tria_shapes);
        sp_tria_shapes.setAdapter(spinnerAdapter_tria);
        sp_tria_shapes.setSelection(3);

        squareIntent = new Intent(triangle.this,MainActivity.class);
        rectangleIntent = new Intent(triangle.this,rectangle.class);
        circleIntent = new Intent(triangle.this,circle.class);

        setupSpinnerChangeListener();
        textChangeListenerTriangle();
    }


    public void setupSpinnerChangeListener() {
        sp_tria_shapes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) { //square
                    startActivity(squareIntent);
                }
                else if (position == 1) { //rectangle
                    startActivity(rectangleIntent);
                }
                else if (position == 2) { //circle
                    startActivity(circleIntent);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    public void textChangeListenerTriangle() {
        et_main_height.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                setAreaAndPerimeterTriangle(et_main_height.getText().toString(),et_main_base.getText().toString(),et_main_side1.getText().toString(),et_main_side2.getText().toString(),et_main_side3.getText().toString());
            }
        });
        et_main_base.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                setAreaAndPerimeterTriangle(et_main_height.getText().toString(),et_main_base.getText().toString(),et_main_side1.getText().toString(),et_main_side2.getText().toString(),et_main_side3.getText().toString());
            }
        });
        et_main_side1.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                setAreaAndPerimeterTriangle(et_main_height.getText().toString(),et_main_base.getText().toString(),et_main_side1.getText().toString(),et_main_side2.getText().toString(),et_main_side3.getText().toString());
            }
        });
        et_main_side2.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                setAreaAndPerimeterTriangle(et_main_height.getText().toString(),et_main_base.getText().toString(),et_main_side1.getText().toString(),et_main_side2.getText().toString(),et_main_side3.getText().toString());
            }
        });
        et_main_side3.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                setAreaAndPerimeterTriangle(et_main_height.getText().toString(),et_main_base.getText().toString(),et_main_side1.getText().toString(),et_main_side2.getText().toString(),et_main_side3.getText().toString());
            }
        });
    }

    public void setAreaAndPerimeterTriangle(String str_height,String str_base, String str_side1, String str_side2, String str_side3) {
        if (str_height.isEmpty() || str_base.isEmpty() || str_side1.isEmpty() || str_side2.isEmpty() || str_side3.isEmpty()) { return; }
        double height = Double.parseDouble(str_height);
        double base = Double.parseDouble(str_base);
        double side1 = Double.parseDouble(str_side1);
        double side2 = Double.parseDouble(str_side2);
        double side3 = Double.parseDouble(str_side3);
        //testing
        double area = (height*base)/2;
        double perimeter = side1+side2+side3;
        String str_output = ("Area: "+area+"  Perimeter: "+perimeter);
        tv_tria_areaPerimeter.setText(str_output);

    }
}