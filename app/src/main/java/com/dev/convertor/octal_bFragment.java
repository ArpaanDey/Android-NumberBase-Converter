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


public class octal_bFragment extends Fragment {

    AppCompatEditText input_text_o_b,result_text_b;
    MaterialButton submit_btn_o_b;
    AppCompatButton clear_o_b_result;
    TextView steps_text_o_b;

    public octal_bFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_octal_b, container, false);

        input_text_o_b=(AppCompatEditText)view.findViewById(R.id.input_text_o_b);
        result_text_b=(AppCompatEditText)view.findViewById(R.id.result_text_b);
        submit_btn_o_b=(MaterialButton)view.findViewById(R.id.submit_btn_o_b);
        clear_o_b_result=(AppCompatButton)view.findViewById(R.id.clear_o_b_result);
        steps_text_o_b = view.findViewById(R.id.steps_text_o_b);


        submit_btn_o_b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String inputO=input_text_o_b.getText().toString();

                if(inputO.isEmpty()) {
                    input_text_o_b.setError(getString(R.string.hint_Octal_input));
                    return;
                }

                if(!inputO.matches("[0-7]+")){
                    input_text_o_b.setError("Only digits 0-7 allowed");
                    return;
                }

                try {

                    // Octal → Decimal
                    BigInteger decimal = new BigInteger(inputO,8);

                    // Decimal → Binary
                    String binary = decimal.toString(2);

                    result_text_b.setText(binary);

                    String steps = getOctalToBinarySteps(inputO);
                    steps_text_o_b.setText(steps);

                }
                catch (Exception e){
                    Log.e("converter","Invalid octal input",e);
                    input_text_o_b.setError("Invalid Octal Number");
                }
            }

        });


        clear_o_b_result.setOnClickListener(v -> {

            input_text_o_b.setText("");
            result_text_b.setText("");
            steps_text_o_b.setText("");
            input_text_o_b.setError(null);
        });

        return view;
    }


    private String getOctalToBinarySteps(String octal){

        StringBuilder steps = new StringBuilder();

        steps.append("Step 1: Original Octal\n");
        steps.append(octal).append("\n\n");

        steps.append("Step 2: Convert each octal digit to 3-bit binary\n\n");

        StringBuilder binary = new StringBuilder();

        for(int i=0;i<octal.length();i++){

            char digit = octal.charAt(i);
            int value = Character.getNumericValue(digit);

            String bin = String.format("%3s", Integer.toBinaryString(value)).replace(' ','0');

            steps.append(digit)
                    .append(" → ")
                    .append(bin)
                    .append("\n");

            binary.append(bin);
        }

        steps.append("\nStep 3: Final Binary\n");
        steps.append(binary);

        return steps.toString();
    }
}