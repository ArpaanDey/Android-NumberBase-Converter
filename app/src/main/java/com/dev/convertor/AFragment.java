package com.dev.convertor;

import android.os.Bundle;

import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;

import java.math.BigInteger;


public class AFragment extends Fragment {

    AppCompatEditText input_text_b,result_text_d;
    MaterialButton submit_btn_b;
    AppCompatButton clear_b_d_result;
    TextView steps_text;

    public AFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_a, container, false);

        input_text_b=(AppCompatEditText)view.findViewById(R.id.input_text_b);
        result_text_d=(AppCompatEditText)view.findViewById(R.id.result_text_d);
        submit_btn_b=(MaterialButton)view.findViewById(R.id.submit_btn_b);
        clear_b_d_result=(AppCompatButton)view.findViewById(R.id.clear_b_d_result);
        steps_text = view.findViewById(R.id.steps_text);


        submit_btn_b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String inputB=input_text_b.getText().toString();

                if (inputB.isEmpty()) {
                    input_text_b.setError(getString(R.string.hint_binary_input));
                    return;
                }

                Log.d("binary",inputB);
                try {
                    BigInteger decimal = new BigInteger(inputB, 2);
                    Log.d("output", decimal.toString());
                    result_text_d.setText(decimal.toString());

                    // Generate steps
                    int length = inputB.length();
                    StringBuilder steps = new StringBuilder();

                    for(int i = 0; i < length; i++){

                        int digit = Character.getNumericValue(inputB.charAt(i));
                        int power = length - i - 1;

                        BigInteger value = BigInteger.valueOf(digit)
                                .multiply(BigInteger.valueOf(2).pow(power));

                        steps.append(digit).append(" × 2^").append(power).append(" = ").append(value).append("\n");
                    }

                    steps.append("\nDecimal = ").append(decimal);
                    steps_text.setText(steps.toString());
                    input_text_b.setError(null);

                } catch (NumberFormatException e) {
                    Log.e("converter", "Invalid binary input", e);
                    input_text_b.setError(getString(R.string.error_invalid_binary));
                }

            }
        });

        clear_b_d_result.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                input_text_b.setText("");
                result_text_d.setText("");
                steps_text.setText("");
                input_text_b.setError(null);
            }
        });

        return view;

    }
}
