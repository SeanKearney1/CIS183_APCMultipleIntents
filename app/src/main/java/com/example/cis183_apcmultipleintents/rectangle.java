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
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class rectangle extends AppCompatActivity {

    ArrayAdapter<String> spinnerAdapter_rect;
    EditText et_rect_length;
    EditText et_rect_width;
    Spinner sp_rect_shapes;
    TextView tv_rect_areaPerimeter;

    Intent squareIntent;
    Intent circleIntent;
    Intent triangleIntent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rectangle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        et_rect_length = findViewById(R.id.et_rect_length);
        et_rect_width = findViewById(R.id.et_rect_width);

        sp_rect_shapes = findViewById(R.id.sp_rect_shapes);
        tv_rect_areaPerimeter = findViewById(R.id.tv_rect_areaPerimeter);

        String[] rect_shapes = new String[]{"Square","Rectangle","Circle","Triangle"};

        spinnerAdapter_rect = new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,rect_shapes);
        sp_rect_shapes.setAdapter(spinnerAdapter_rect);
        sp_rect_shapes.setSelection(1);

        squareIntent = new Intent(rectangle.this,MainActivity.class);
        circleIntent = new Intent(rectangle.this,circle.class);
        triangleIntent = new Intent(rectangle.this,triangle.class);

        setupSpinnerChangeListener();
        textChangeListenerSquareRect();
    }

    public void setupSpinnerChangeListener() {
        sp_rect_shapes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) { //square
                    startActivity(squareIntent);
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


    public void textChangeListenerSquareRect() {
        et_rect_width.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                setAreaAndPerimeter(et_rect_length.getText().toString(),et_rect_width.getText().toString());
            }
        });
        et_rect_length.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                setAreaAndPerimeter(et_rect_length.getText().toString(),et_rect_width.getText().toString());
            }
        });
    }


    public void setAreaAndPerimeter(String str_length, String str_width) {

        if (str_length.isEmpty() || str_width.isEmpty()) { return; }


        double length = Double.parseDouble(str_length);
        double width = Double.parseDouble(str_width);

        double area = length * width;
        double perimeter = 2*(length+width);

        String str_output = ("Area: "+area+"  Perimeter: "+perimeter);

        tv_rect_areaPerimeter.setText(str_output);
    }
}