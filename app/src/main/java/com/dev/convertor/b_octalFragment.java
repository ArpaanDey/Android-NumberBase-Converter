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

public class b_octalFragment extends Fragment {


    AppCompatEditText input_text_b_o,result_text_o;
    MaterialButton submit_btn_b_o;
    AppCompatButton clear_b_o_result;
    TextView steps_text_b_o;

    public b_octalFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view= inflater.inflate(R.layout.fragment_b_octal, container, false);


        input_text_b_o=(AppCompatEditText)view.findViewById(R.id.input_text_b_o);
        result_text_o=(AppCompatEditText)view.findViewById(R.id.result_text_o);
        submit_btn_b_o=(MaterialButton)view.findViewById(R.id.submit_btn_b_o);
        clear_b_o_result=(AppCompatButton)view.findViewById(R.id.clear_b_o_result);
        steps_text_b_o = view.findViewById(R.id.steps_text_b_o);


        submit_btn_b_o.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String inputB=input_text_b_o.getText().toString();

                if (inputB.isEmpty()) {
                    input_text_b_o.setError(getString(R.string.hint_binary_input));
                    return;
                }

                try {

                    BigInteger decimal = new BigInteger(inputB, 2);
                    String octal = decimal.toString(8);
                    result_text_o.setText(octal);

                    String steps = getBinaryToOctalSteps(inputB);
                    steps_text_b_o.setText(steps);

                }catch (NumberFormatException e){
                    Log.e("converter","Invalid binary input",e);
                    input_text_b_o.setError(getString(R.string.error_invalid_binary));
                }
            }
        });

        clear_b_o_result.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                input_text_b_o.setText("");
                result_text_o.setText("");
                steps_text_b_o.setText("");
                input_text_b_o.setError(null);
            }
        });
        return view;
    }

    public String getBinaryToOctalSteps(String binary)
    {
        StringBuilder steps = new StringBuilder();

        steps.append("Step 1: Original Binary\n");
        steps.append(binary).append("\n\n");

        int len = binary.length();
        int rem = len % 3;

        if(rem == 1){
            binary = "00" + binary;
        }
        else if(rem == 2){
            binary = "0" + binary;
        }

        steps.append("Step 2: Add leading zeros\n");
        steps.append(binary).append("\n\n");

        steps.append("Step 3: Group into 3 bits\n");

        for(int i=0;i<binary.length();i+=3){
            steps.append(binary.substring(i,i+3)).append(" ");
        }

        steps.append("\n\nStep 4: Convert each group\n");

        StringBuilder octal = new StringBuilder();

        for(int i=0;i<binary.length();i+=3){

            String group = binary.substring(i,i+3);
            int value = Integer.parseInt(group,2);

            steps.append(group)
                    .append(" → ")
                    .append(value)
                    .append("\n");

            octal.append(value);
        }

        steps.append("\nFinal Octal = ").append(octal);

        return steps.toString();
    }

}

