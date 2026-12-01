package com.example.project11;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int REQUEST_CALC = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText edtNum1 = findViewById(R.id.edtNum1);
        EditText edtNum2 = findViewById(R.id.edtNum2);
        RadioGroup radioGroup = findViewById(R.id.radioGroup);

        findViewById(R.id.btnCalc).setOnClickListener(v -> {
            try {
                double num1 = Double.parseDouble(edtNum1.getText().toString().trim());
                double num2 = Double.parseDouble(edtNum2.getText().toString().trim());
                if (!Double.isFinite(num1) || !Double.isFinite(num2)) {
                    throw new NumberFormatException();
                }

                // 두 수와 연산 종류를 세컨드 액티비티로 전달
                Intent intent = new Intent(this, SecondActivity.class);
                intent.putExtra("num1", num1);
                intent.putExtra("num2", num2);
                intent.putExtra("operation", radioGroup.getCheckedRadioButtonId());
                startActivityForResult(intent, REQUEST_CALC);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "두 수를 올바르게 입력하세요.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CALC && resultCode == RESULT_OK && data != null) {
            Toast.makeText(this, data.getStringExtra("result"), Toast.LENGTH_SHORT).show();
        }
    }
}
