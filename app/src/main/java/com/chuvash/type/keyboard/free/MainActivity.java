package com.chuvash.type.keyboard.free;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextInput;
    private Spinner spinnerCaseType;
    private AppCompatButton btnConvert, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textCaseSwitchResult;
    private String resultText = "";

    private final String[] caseTypes = {"UPPERCASE", "lowercase", "Title Case", "Sentence case"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextInput = findViewById(R.id.editTextInput);
        spinnerCaseType = findViewById(R.id.spinnerCaseType);
        btnConvert = findViewById(R.id.btnConvertCase);
        btnCopy = findViewById(R.id.btnCopyCaseSwitch);
        btnShare = findViewById(R.id.btnShareCaseSwitch);
        btnReset = findViewById(R.id.btnResetCaseSwitch);
        resultCard = findViewById(R.id.resultCardTextCaseSwitch);
        textCaseSwitchResult = findViewById(R.id.textCaseSwitchResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, caseTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCaseType.setAdapter(adapter);

        resultCard.setVisibility(View.VISIBLE);
        textCaseSwitchResult.setText("Converted text will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertCase();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void convertCase() {
        String input = editTextInput.getText().toString();
        String type = spinnerCaseType.getSelectedItem().toString();

        if (input.isEmpty()) {
            Toast.makeText(this, "Enter text to convert.", Toast.LENGTH_SHORT).show();
            return;
        }

        switch (type) {
            case "UPPERCASE":
                resultText = input.toUpperCase();
                break;
            case "lowercase":
                resultText = input.toLowerCase();
                break;
            case "Title Case":
                resultText = toTitleCase(input);
                break;
            case "Sentence case":
                resultText = toSentenceCase(input);
                break;
            default:
                resultText = input;
        }

        textCaseSwitchResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private String toTitleCase(String text) {
        String[] words = text.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if(word.length() > 0)
                sb.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase());
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    private String toSentenceCase(String text) {
        String trimmed = text.trim();
        if (trimmed.isEmpty())
            return "";
        String first = trimmed.substring(0, 1).toUpperCase();
        String rest = trimmed.substring(1).toLowerCase();
        return first + rest;
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TextCaseSwitch Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextInput.setText("");
        spinnerCaseType.setSelection(0);
        resultText = "";
        textCaseSwitchResult.setText("Converted text will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}