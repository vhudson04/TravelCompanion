package com.example.travelcompanion;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    Button convertButton;
    Button currencyButton;
    Button tempButton;
    Button distanceButton;
    EditText inputValue;
    TextView resultText;
    String conversionType = "currency";

    String[] currency = {"USD", "AUD", "EUR", "JPY", "GBP"};
    String[] temperature = {"Celsius", "Fahrenheit", "Kelvin"};
    String[] distance = {"km/L", "mpg", "Gallon", "Litre", "Nautical Mile", "Kilometre"};
    Spinner sourceSpinner;
    Spinner convertSpinner;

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

        convertButton = findViewById(R.id.convertButton);
        currencyButton = findViewById(R.id.currencyButton);
        tempButton = findViewById(R.id.tempButton);
        distanceButton = findViewById(R.id.distanceButton);

        inputValue = findViewById(R.id.toConvertText);
        resultText = findViewById(R.id.resultTextView);

        sourceSpinner = findViewById(R.id.sourceSpinner);
        convertSpinner = findViewById(R.id.convertSpinner);

        changeSpinners(currency);


        currencyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                conversionType = "currency";
                changeSpinners(currency);
            }
        });

        distanceButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                conversionType = "distance";
                changeSpinners(distance);
            }
        });

        tempButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                conversionType = "temperature";
                changeSpinners(temperature);
            }
        });

        convertButton.setOnClickListener(v -> performConversion());

    }

    public void changeSpinners(String[] units)
    {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                units
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        sourceSpinner.setAdapter(adapter);
        convertSpinner.setAdapter(adapter);
    }

    public void performConversion()
    {
        double value = Double.parseDouble(inputValue.getText().toString());

        String fromUnit = sourceSpinner.getSelectedItem().toString();
        String toUnit = convertSpinner.getSelectedItem().toString();

        double result = 0;

        if (conversionType.equals("currency"))
        {
            result = convertCurrency(value, fromUnit, toUnit);
        }

        if(conversionType.equals("distance"))
        {
            result = convertDistance(value, fromUnit, toUnit);
        }

        if(conversionType.equals("temperature"))
        {
            result = convertTemperature(value, fromUnit, toUnit);
        }

        resultText.setText(Double.toString(result));
    }

    public double convertCurrency(double value, String from, String to)
    {
        double usd = 0;

        switch(from)
        {
            case "USD": usd = value; break;
            case "AUD": usd = value / 1.55; break;
            case "EUR": usd = value / 0.92; break;
            case "JPY": usd = value / 148.50; break;
            case "GBP": usd = value / 0.78; break;
        }

        switch(to)
        {
            case "USD": return usd;
            case "AUD": return usd * 1.55;
            case "EUR": return usd * 0.92;
            case "JPY": return usd * 148.50;
            case "GBP": return usd * 0.78;
        }

        return 0;
    }

    public double convertTemperature(double value, String from, String to)
    {
        if(from.equals("Celsius") && to.equals("Fahrenheit"))
        {
            return (value * 1.8) + 32;
        }

        if (from.equals("Fahrenheit") && to.equals("Celsius"))
        {
            return (value - 32) / 1.8;
        }

        if(from.equals("Celsius") && to.equals("Kelvin"))
        {
            return (value + 273.15);
        }

        if (from.equals("Kelvin") && to.equals("Celsius"))
        {
            return (value - 273.15);
        }

        if(from.equals("Fahrenheit") && to.equals("Kelvin"))
        {
            return ((value - 32) / 1.8) + 273.15;
        }

        if(from.equals("Kelvin") && to.equals("Fahrenheit"))
        {
            return ((value - 273.15) * 1.8) + 32;
        }

        return value;
    }

    public double convertDistance(double value, String from, String to)
    {
        double km = 0;
        double litres = 0;
        double mpg = 0;

        switch(from)
        {
            case "Kilometre":
                km = value;
                break;
            case "Nautical Mile":
                km = value * 1.852;
                break;
            case "mpg":
                mpg = value;
                break;
            case "km/L":
                mpg = value * 0.425;
                break;
            case "Litre":
                litres = value;
                break;
            case "Gallon":
                litres = value * 3.785;
                break;
        }

        switch(to)
        {
            case "Kilometre":
                return km;
            case "Nautical Mile":
                return km / 1.852;
            case "mpg":
                return mpg;
            case "km/L":
                return mpg / 0.425;
            case "Litre":
                return litres;
            case "Gallon":
                return litres / 3.785;
        }

        return 0;
    }
}