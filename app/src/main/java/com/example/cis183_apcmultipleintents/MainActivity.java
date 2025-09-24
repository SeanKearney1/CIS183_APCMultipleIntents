package com.example.cis183_apcmultipleintents;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ArrayAdapter<String> spinnerAdapter;
    EditText et_main_length;
    EditText et_main_radius;
    EditText et_main_height;
    EditText et_main_base;
    EditText et_main_side1;
    EditText et_main_side2;
    EditText et_main_side3;
    ConstraintLayout cont_main_squareRectangle;
    ConstraintLayout cont_main_circle;
    ConstraintLayout cont_main_triangle;
    Spinner sp_main_shapes;
    TextView tv_main_areaPerimeter;
    TextView tv_main_areaPerimeterCircle;
    TextView tv_main_areaPerimeterTriangle;

    Intent rectangleIntent;
    Intent circleIntent;
    Intent triangleIntent;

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
        Log.d("Sean","Hello from square");

        et_main_length = findViewById(R.id.et_main_length);

        sp_main_shapes = findViewById(R.id.sp_main_shapes);
        tv_main_areaPerimeter = findViewById(R.id.tv_main_areaPerimeter);

        rectangleIntent = new Intent(MainActivity.this,rectangle.class);
        circleIntent = new Intent(MainActivity.this,circle.class);
        triangleIntent = new Intent(MainActivity.this,triangle.class);

        String[] shapes = new String[]{"Square","Rectangle","Circle","Triangle"};

        spinnerAdapter = new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,shapes);
        sp_main_shapes.setAdapter(spinnerAdapter);


        setupSpinnerChangeListener();
        textChangeListenerSquareRect();
        //textChangeListenerCircle();
        //textChangeListenerTriangle();
    }




    public void setupSpinnerChangeListener() {
        sp_main_shapes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 1) { //rectangle
                    startActivity(rectangleIntent);
                }
                else if (position == 2) { //circle
                    startActivity(circleIntent);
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

    public void hideConstraintView(ConstraintLayout cl) {
        cl.setVisibility(View.INVISIBLE);
    }

    public void textChangeListenerSquareRect() {
        et_main_length.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                setAreaAndPerimeter(et_main_length.getText().toString());
            }
        });
    }


    public void setAreaAndPerimeter(String str_length) {

        if (str_length.isEmpty()) { return; }


        double length = Double.parseDouble(str_length);

        double area = Math.pow(length,2);
        double perimeter = 4*length;

        String str_output = ("Area: "+area+"  Perimeter: "+perimeter);

        tv_main_areaPerimeter.setText(str_output);
    }


}