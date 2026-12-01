package com.example.project11;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class SecondActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        Intent intent = getIntent();
        double num1 = intent.getDoubleExtra("num1", 0);
        double num2 = intent.getDoubleExtra("num2", 0);
        int operation = intent.getIntExtra("operation", R.id.rdoAdd);

        findViewById(R.id.btnReturn).setOnClickListener(v -> {
            // 계산 결과를 메인 액티비티로 반환
            Intent data = new Intent();
            data.putExtra("result", calculate(num1, num2, operation));
            setResult(RESULT_OK, data);
            finish();
        });
    }

    static String calculate(double num1, double num2, int operation) {
        double result;
        if (operation == R.id.rdoSub) {
            result = num1 - num2;
        } else if (operation == R.id.rdoMul) {
            result = num1 * num2;
        } else if (operation == R.id.rdoDiv) {
            if (num2 == 0) return "0으로 나눌 수 없습니다.";
            result = num1 / num2;
        } else {
            result = num1 + num2;
        }

        if (!Double.isFinite(result)) return "계산 범위를 초과했습니다.";
        String text = Double.toString(result == 0 ? 0 : result);
        if (text.endsWith(".0")) text = text.substring(0, text.length() - 2);
        return "결과 :" + text;
    }
}
