package com.app.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    Button exit,cancel,clear,positive_negative,divide,seven,eight,nine,multiply,four,five,six,minus,one,two,three,positive,modulas,zero,dot,equal;
    EditText previewField,inputField;
    Deque<String> expressionStack;
    StringBuilder expressionString;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        cancel = findViewById(R.id.cancel_button);
        clear = findViewById(R.id.clear_button);
        positive = findViewById(R.id.addition_button);
        positive_negative=findViewById(R.id.positive_negative_button);
        divide=findViewById(R.id.division_button);
        seven=findViewById(R.id.seven_button);
        eight=findViewById(R.id.eight_button);
        nine = findViewById(R.id.nine_button);
        zero = findViewById(R.id.zero_button);
        multiply=findViewById(R.id.multiply_button);
        four=findViewById(R.id.four_button);
        five = findViewById(R.id.five_button);
        six = findViewById(R.id.six_button);
        minus=findViewById(R.id.minus_button);
        one = findViewById(R.id.one_button);
        two=findViewById(R.id.two_button);
        three = findViewById(R.id.three_button);
        modulas=findViewById(R.id.modulas_button);
        dot = findViewById(R.id.dot_button);
        equal = findViewById(R.id.equal_button);
        previewField = findViewById(R.id.preview_field);
        inputField=findViewById(R.id.inputField);
        exit=findViewById(R.id.exitBtn);

        Button[] buttons ={ exit,cancel,clear,positive_negative,divide,seven,eight,nine,multiply,four,five,six,minus,one,two,three,positive,modulas,zero,dot,equal};
        for (Button button:buttons) {
            button.setOnClickListener(this);
        }

        expressionStack = new ArrayDeque<>();
        expressionString=new StringBuilder("0");
        inputField.setText(expressionString);
    }

    public void onClick(View v){
        Button btn = (Button)v;
        if(btn.equals(exit)){
            System.exit(0);
            finish();
        }else if(btn.equals(cancel)){
            if(!expressionStack.isEmpty()){
                expressionStack.clear();
            }
            expressionString.setLength(0);
            expressionString.append("0");
        }else if(btn.equals(clear)){
            if(expressionString.length()>0){
                expressionString.deleteCharAt(expressionString.length()-1);
                //solve this will later stop at 30-03-2025....
            }
        }
    }
}










































































































//package com.app.calculator;
//
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Button;
//import android.widget.EditText;
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//import java.util.ArrayDeque;
//import java.util.Deque;
//
//public class MainActivity extends AppCompatActivity implements View.OnClickListener {
//    Button exit, cancel, clear, positive_negative, divide, seven, eight, nine, multiply, four, five, six, minus, one, two, three, positive, modulus, zero, dot, equal;
//    EditText previewField, inputField;
//    Deque<String> expressionStack;
//    StringBuilder expressionString;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main);
//
//        // Initialize buttons
//        exit = findViewById(R.id.exitBtn);
//        cancel = findViewById(R.id.cancel_button);
//        clear = findViewById(R.id.clear_button);
//        positive = findViewById(R.id.addition_button);
//        positive_negative = findViewById(R.id.positive_negative_button);
//        divide = findViewById(R.id.division_button);
//        seven = findViewById(R.id.seven_button);
//        eight = findViewById(R.id.eight_button);
//        nine = findViewById(R.id.nine_button);
//        zero = findViewById(R.id.zero_button);
//        multiply = findViewById(R.id.multiply_button);
//        four = findViewById(R.id.four_button);
//        five = findViewById(R.id.five_button);
//        six = findViewById(R.id.six_button);
//        minus = findViewById(R.id.minus_button);
//        one = findViewById(R.id.one_button);
//        two = findViewById(R.id.two_button);
//        three = findViewById(R.id.three_button);
//        modulus = findViewById(R.id.modulas_button);
//        dot = findViewById(R.id.dot_button);
//        equal = findViewById(R.id.equal_button);
//        previewField = findViewById(R.id.preview_field);
//        inputField = findViewById(R.id.inputField);
//
//        // Set click listeners
//        Button[] buttons = {exit, one, two, three, four, five, six, seven, eight, nine, zero,
//                cancel, clear, positive_negative, divide, multiply, minus, positive, equal, dot, modulus};
//        for (Button btn : buttons) {
//            btn.setOnClickListener(this);
//        }
//
//        expressionStack = new ArrayDeque<>();
//        expressionString = new StringBuilder("0");
//        inputField.setText(expressionString);
//    }
//
//    @Override
//    public void onClick(View v) {
//        Button clickedBtn = (Button) v;
//
//        if (clickedBtn.equals(exit)) {
//            finish();
//        } else if (clickedBtn.equals(cancel)) {
//            expressionStack.clear();
//            expressionString.setLength(0);
//            expressionString.append("0");
//            inputField.setText(expressionString);
//        } else if (clickedBtn.equals(clear)) {
//            if (expressionString.length() > 1) {
//                expressionString.deleteCharAt(expressionString.length() - 1);
//            } else {
//                expressionString.setLength(0);
//                expressionString.append("0");
//            }
//            inputField.setText(expressionString);
//        } else if (clickedBtn.equals(equal)) {
//            calculateResult();
//        } else {
//            processInput(clickedBtn);
//        }
//    }
//
//    private void processInput(Button clickedBtn) {
//        String digit = clickedBtn.getText().toString();
//
//        if ("0123456789".contains(digit)) {
//            if (expressionString.toString().equals("0")) {
//                expressionString.setLength(0); // Remove leading zero
//            }
//            expressionString.append(digit);
//        } else if ("+-x/%".contains(digit)) {
//            if (!expressionStack.isEmpty() && "+-x/%".contains(expressionStack.peekLast())) {
//                expressionStack.removeLast(); // Replace last operator if multiple pressed
//            }
//            expressionString.append(digit);
//            expressionStack.addLast(digit);
//        } else if (clickedBtn.equals(dot)) {
//            if (!expressionString.toString().contains(".")) {
//                expressionString.append(".");
//            }
//        }
//
//        inputField.setText(expressionString);
//    }
//
//    private void calculateResult() {
//        try {
//            double result = evaluateExpression(expressionString.toString());
//            expressionString.setLength(0);
//            expressionString.append(result);
//            inputField.setText(expressionString);
//        } catch (Exception e) {
//            inputField.setText("Error");
//            expressionString.setLength(0);
//            expressionString.append("0");
//        }
//    }
//
//    private double evaluateExpression(String expression) {
//        Deque<Double> numbers = new ArrayDeque<>();
//        Deque<Character> operators = new ArrayDeque<>();
//        int i = 0;
//
//        while (i < expression.length()) {
//            char c = expression.charAt(i);
//
//            if (Character.isDigit(c)) {
//                StringBuilder num = new StringBuilder();
//                while (i < expression.length() && (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
//                    num.append(expression.charAt(i++));
//                }
//                numbers.push(Double.parseDouble(num.toString()));
//                continue;
//            } else if ("+-x/%".indexOf(c) != -1) {
//                while (!operators.isEmpty() && precedence(operators.peek()) >= precedence(c)) {
//                    numbers.push(applyOp(operators.pop(), numbers.pop(), numbers.pop()));
//                }
//                operators.push(c);
//            }
//            i++;
//        }
//
//        while (!operators.isEmpty()) {
//            numbers.push(applyOp(operators.pop(), numbers.pop(), numbers.pop()));
//        }
//
//        return numbers.pop();
//    }
//
//    private int precedence(char op) {
//        switch (op) {
//            case '+':
//            case '-': return 1;
//            case '*':
//            case '/':
//            case '%': return 2;
//        }
//        return -1;
//    }
//
//    private double applyOp(char op, double b, double a) {
//        switch (op) {
//            case '+': return a + b;
//            case '-': return a - b;
//            case 'x': return a * b;
//            case '/': return b == 0 ? Double.NaN : a / b;
//            case '%': return a % b;
//        }
//        return 0;
//    }
//}





















//
//        exit.setOnClickListener(this);
//        one.setOnClickListener(this);
//        two.setOnClickListener(this);
//        three.setOnClickListener(this);
//        four.setOnClickListener(this);
//        five.setOnClickListener(this);
//        six.setOnClickListener(this);
//        seven.setOnClickListener(this);
//        eight.setOnClickListener(this);
//        nine.setOnClickListener(this);
//        zero.setOnClickListener(this);
//        cancel.setOnClickListener(this);
//        clear.setOnClickListener(this);
//        positive_negative.setOnClickListener(this);
//        divide.setOnClickListener(this);
//        multiply.setOnClickListener(this);
//        minus.setOnClickListener(this);
//        positive.setOnClickListener(this);
//        equal.setOnClickListener(this);
//        dot.setOnClickListener(this);
//        modulas.setOnClickListener(this);
//
//        expressionStack = new Stack<String>();
//        expressionString=new StringBuilder("0");
//        inputField.setText(expressionString);
//    }
//
//    public void onClick(View v){
//        Button clickedBtn = (Button) v;
//
//        if(clickedBtn.equals(exit)){
//            System.exit(0);
//            finish();
//        }
//
//        if(clickedBtn.equals(cancel)){
//            if(!expressionStack.isEmpty()){
//                expressionStack.clear();
//                expressionString = new StringBuilder();
//                inputField.setText(expressionString);
//            }
//            return;
//        }
//
//        if(clickedBtn.equals(clear)){
//           if(!expressionStack.isEmpty()){
//               expressionString.deleteCharAt(expressionString.length()-1);
//               String val =expressionStack.pop();
//               StringBuilder builder = new StringBuilder(val);
//               builder.deleteCharAt(builder.length()-1);//6.8*8.989
//               val=builder.toString();
//               if(val.contains(".") && val.indexOf('.')+1 == val.length()){
//                   val=val+"0";
//               }
//               expressionStack.push(val);
//               inputField.setText(expressionString);
//           }
//           return;
//        }
//
//        setPreviousOperator(clickedBtn);
//
//        if(clickedBtn.equals(divide)){
//            if(!expressionStack.isEmpty() && isLastValNumber()){
//                expressionStack.push("/");
//                expressionString.append("/");
//            }
//            inputField.setText(expressionString);
//            return;
//        }
//
//        if(clickedBtn.equals(multiply)){
//            if(!expressionStack.isEmpty() && isLastValNumber()){
//                expressionStack.push("*");
//                expressionString.append("*");
//            }
//            inputField.setText(expressionString);
//            return;
//        }
//
//        if(clickedBtn.equals(minus)){
//            if(expressionStack.isEmpty() || isLastValNumber()){
//                expressionStack.push("-");
//                expressionString.append("-");
//            }
//            inputField.setText(expressionString);
//            return;
//        }
//
//        if(clickedBtn.equals(positive)){
//            if(expressionStack.isEmpty() || isLastValNumber()){
//                expressionStack.push("+");
//                expressionString.append("+");
//            }
//            inputField.setText(expressionString);
//            return;
//        }
//
//        if(clickedBtn.equals(modulas)){
//            if(!expressionStack.isEmpty() && isLastValNumber()){
//                expressionStack.push("%");
//                expressionString.append("%");
//            }
//            inputField.setText(expressionString);
//            return;
//        }
//
//        if(clickedBtn.equals(dot)){
//            if(!expressionStack.isEmpty() && !expressionStack.get(expressionStack.size()-1).contains(".") && isLastValNumber()){
//                String pre = expressionStack.pop();
//                String floatNum = pre + "." + "0";
//                expressionStack.push(floatNum);
//                expressionString.append('.');
//            }
//            inputField.setText(expressionString);
//            return;
//        }
//
//        if(clickedBtn.equals(equal)){
//            double result = 0,firstVal=0,secondVal=0;
//            String expressionVal = "0";
//            while (!expressionStack.isEmpty()){
//                expressionVal = expressionStack.pop();
//                if(expressionStack.isEmpty()){
//                    break;
//                }
//                try {
//                    if(secondVal == 0){
//                        secondVal = Double.parseDouble(expressionVal);
//                        continue;
//                    }
//
//                    if(firstVal == 0){
//                        firstVal = Double.parseDouble(expressionVal);
//                    }
//
//                }catch (Exception e){
//                    switch (expressionVal){
//                        case "+":
//                            expressionVal = expressionStack.pop();
//                            firstVal = Double.parseDouble(expressionVal);
//                            result = firstVal + secondVal;
//                            expressionStack.push(""+result);
//                            firstVal = secondVal = 0;
//                            break;
//
//                        case "-":
//                            expressionVal = expressionStack.pop();
//                            firstVal = Double.parseDouble(expressionVal);
//                            result = firstVal - secondVal;
//                            expressionStack.push(""+result);
//                            firstVal = secondVal = 0;
//                            break;
//
//                        case "x":
//                            expressionVal = expressionStack.pop();
//                            firstVal = Double.parseDouble(expressionVal);
//                            result = firstVal * secondVal;
//                            expressionStack.push(""+result);
//                            firstVal = secondVal = 0;
//                            break;
//
//                        case "/":
//                            expressionVal = expressionStack.pop();
//                            firstVal = Double.parseDouble(expressionVal);
//                            result = firstVal / secondVal;
//                            expressionStack.push(""+result);
//                            firstVal = secondVal = 0;
//                            break;
//                    }
//                }
//            }
//
//            inputField.setText(expressionVal);
//            expressionStack.clear();
//            expressionString = new StringBuilder();
//        }
//
//        String digit = clickedBtn.getText().toString();
//        String prevVal;
//        try {
//            if(!expressionStack.isEmpty())
//            {
//                prevVal = expressionStack.get(expressionStack.size()-1);
//                Double.parseDouble(prevVal);
//
//                if(prevVal.contains(".")){
//                    if(Character.valueOf(prevVal.charAt(prevVal.indexOf('.')+1)).equals('0')){
//                        prevVal=prevVal.replace('0',digit.toCharArray()[0]);
//                    }else{
//                        prevVal=prevVal+digit;
//                    }
//                }else if(prevVal.equals("0")){
//                    prevVal=digit;
//                }else{
//                    prevVal=prevVal+digit;
//                }
//                expressionStack.pop();
//                expressionStack.push(prevVal);
//
//            }else if(!digit.equals("0")){
//                expressionStack.push(digit);
//            }
//            expressionString.append(digit);
//            inputField.setText(expressionString);
//        }catch (Exception e){
//            //
//        }
//    }
//
//    private boolean isValidDouble(String val){
//        try {
//            double d= Double.parseDouble(val);
//            return true;
//        }catch (Exception e){
//            return false;
//        }
//    }
//
//    private void setPreviousOperator(Button btn){
//        String val = btn.getText().toString();
//        if((val.equals("x")||val.equals("/")||val.equals("%") || val.equals("-")||val.equals("+"))  && (expressionStack.size() == 1)){
//            expressionStack.pop();
//            expressionString.setCharAt(0,val.toCharArray()[0]);
//            inputField.setText(expressionString);
//        }
//    }
//
//    private boolean isLastValNumber(){
//        try {
//            Double number = Double.parseDouble(expressionStack.get(expressionStack.size()-1));
//            return true;
//        }catch (Exception e){
//            return false;
//        }
//    }
