package com.dev.convertor;

import android.os.Bundle;

import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;

import java.math.BigInteger;


public class BFragment extends Fragment {

    AppCompatEditText input_text_d,result_text_b;
    MaterialButton submit_btn_d;
    AppCompatButton clear_d_b_result;
    TextView steps_text;

    public BFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_b, container, false);


        input_text_d=(AppCompatEditText)view.findViewById(R.id.input_text_d);
        result_text_b=(AppCompatEditText)view.findViewById(R.id.result_text_b);
        submit_btn_d=(MaterialButton)view.findViewById(R.id.submit_btn_d);
        clear_d_b_result=(AppCompatButton)view.findViewById(R.id.clear_d_b_result);
        steps_text = view.findViewById(R.id.steps_text);


        submit_btn_d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String inputD=input_text_d.getText().toString();

                if(inputD.isEmpty()) {
                    input_text_d.setError(getString(R.string.hint_decimal_input));
                    return;
                }

                try {

                    BigInteger number = new BigInteger(inputD);
                    StringBuilder steps = new StringBuilder();
                    StringBuilder binary = new StringBuilder();
                    BigInteger two = BigInteger.valueOf(2);

                    while (number.compareTo(BigInteger.ZERO) > 0) {

                        BigInteger remainder = number.mod(two);
                        BigInteger quotient = number.divide(two);

                        steps.append(number)
                                .append(" ÷ 2 = ")
                                .append(quotient)
                                .append(" remainder ")
                                .append(remainder)
                                .append("\n");

                        binary.insert(0, remainder);

                        number = quotient;
                    }

                    steps.append("\nBinary = ").append(binary);

                    steps_text.setText(steps.toString());
                    result_text_b.setText(binary.toString());

                }catch (NumberFormatException e){
                    Log.e("converter","Invalid decimal input",e);
                    input_text_d.setError(getString(R.string.error_invalid_decimal));
                }
            }
        });

        clear_d_b_result.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                input_text_d.setText("");
                result_text_b.setText("");
                steps_text.setText("");
                input_text_d.setError(null);
            }
        });
        return view;
    }

}