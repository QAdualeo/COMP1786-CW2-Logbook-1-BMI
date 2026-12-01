package com.comp1786.bmi;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;
import java.util.Locale;

public class MainActivity extends Activity {
    private EditText weight, height;
    private Spinner weightUnit, heightUnit;
    private TextView result, category, normalized;
    private LinearLayout resultCard;
    private boolean hasResult;
    private final int ink = Color.rgb(28, 48, 56);
    private int dp(int value) { return Math.round(value * getResources().getDisplayMetrics().density); }
    private TextView text(String value, int size, boolean bold) {
        TextView view = new TextView(this); view.setText(value); view.setTextSize(size); view.setTextColor(ink);
        if (bold) view.setTypeface(null, Typeface.BOLD);
        view.setPadding(0, dp(5), 0, dp(5)); return view;
    }
    private GradientDrawable background(int color) {
        GradientDrawable bg = new GradientDrawable(); bg.setColor(color); bg.setCornerRadius(dp(18)); return bg;
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this); scroll.setFillViewport(true); scroll.setBackgroundColor(Color.rgb(244,247,248));
        LinearLayout page = new LinearLayout(this); page.setOrientation(LinearLayout.VERTICAL); page.setPadding(dp(24),dp(16),dp(24),dp(24));
        scroll.addView(page); setContentView(scroll);
        page.setOnApplyWindowInsetsListener((v,insets) -> {
            v.setPadding(dp(24),dp(16)+insets.getSystemWindowInsetTop(),dp(24),dp(24)+insets.getSystemWindowInsetBottom()); return insets;
        });
        page.addView(text(getString(R.string.subtitle),13,true));
        page.addView(text(getString(R.string.title),30,true));
        page.addView(text(getString(R.string.intro),15,false));
        LinearLayout card = new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(dp(18),dp(12),dp(18),dp(18)); card.setBackground(background(Color.WHITE));
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(-1,-2); cardParams.topMargin=dp(18); page.addView(card,cardParams);
        weightUnit = spinner(R.array.weight_units,R.id.weight_unit); heightUnit = spinner(R.array.height_units,R.id.height_unit);
        weight = field(card,getString(R.string.weight),"e.g. 70",weightUnit,R.id.weight);
        height = field(card,getString(R.string.height),"e.g. 175",heightUnit,R.id.height);
        card.addView(text("Accepted: 20–350 kg and 80–250 cm, or equivalent units.",12,false));
        Button calculate = new Button(this); calculate.setId(R.id.calculate); calculate.setText(R.string.calculate); calculate.setTextColor(Color.WHITE); calculate.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(36,93,R.id.height_unit))); card.addView(calculate,new LinearLayout.LayoutParams(-1,dp(54)));
        Button reset = new Button(this); reset.setText(R.string.reset); reset.setId(R.id.reset); card.addView(reset,new LinearLayout.LayoutParams(-1,dp(50)));
        resultCard = new LinearLayout(this); resultCard.setOrientation(LinearLayout.VERTICAL); resultCard.setPadding(dp(20),dp(16),dp(20),dp(16)); resultCard.setBackground(background(Color.rgb(226,237,240)));
        LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(-1,-2); rp.topMargin=dp(18); page.addView(resultCard,rp);
        result = text(getString(R.string.ready),22,true); result.setId(R.id.result); resultCard.addView(result);
        category = text("",20,true); category.setId(R.id.category); resultCard.addView(category);
        normalized = text("",13,false); resultCard.addView(normalized);
        page.addView(text(getString(R.string.note),13,false));
        TextWatcher watcher = new TextWatcher() {
            public void beforeTextChanged(CharSequence s,int st,int count,int after) {}
            public void onTextChanged(CharSequence s,int st,int before,int count) { clearResult(); }
            public void afterTextChanged(Editable s) {}
        };
        weight.addTextChangedListener(watcher); height.addTextChangedListener(watcher);
        AdapterView.OnItemSelectedListener units = new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> p,View v,int position,long id) {
                clearResult(); weight.setError(null); height.setError(null);
                height.setHint(heightUnit.getSelectedItemPosition()==0 ? "e.g. 175" : heightUnit.getSelectedItemPosition()==1 ? "e.g. 1.75" : "e.g. 68.90");
                weight.setHint(weightUnit.getSelectedItemPosition()==0 ? "e.g. 70" : "e.g. 154.32");
            }
            public void onNothingSelected(AdapterView<?> p) {}
        };
        weightUnit.setOnItemSelectedListener(units); heightUnit.setOnItemSelectedListener(units);
        calculate.setOnClickListener(v -> calculate());
        reset.setOnClickListener(v -> { weight.setText(""); height.setText(""); weightUnit.setSelection(0); heightUnit.setSelection(0); weight.setError(null); height.setError(null); clearResult(); });
        if (state != null) {
            weight.setText(state.getString("weight","")); height.setText(state.getString("height",""));
            weightUnit.setSelection(state.getInt("weightUnit")); heightUnit.setSelection(state.getInt("heightUnit"));
            if (state.getBoolean("result")) page.post(() -> calculate());
        }
    }
    private Spinner spinner(int array,int id) {
        Spinner s = new Spinner(this); s.setId(id);
        ArrayAdapter<CharSequence> adapter=ArrayAdapter.createFromResource(this,array,android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); s.setAdapter(adapter); return s;
    }
    private EditText field(LinearLayout parent,String title,String hint,Spinner units,int id) {
        TextView label=text(title,16,true); parent.addView(label);
        LinearLayout row=new LinearLayout(this); row.setGravity(android.view.Gravity.CENTER_VERTICAL);
        EditText input=new EditText(this); input.setId(id); input.setSingleLine(true); input.setHint(hint); input.setTextSize(18); input.setContentDescription(title);
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        label.setLabelFor(id); row.addView(input,new LinearLayout.LayoutParams(0,dp(56),1));
        units.setContentDescription(title+" unit"); row.addView(units,new LinearLayout.LayoutParams(dp(90),dp(56))); parent.addView(row); return input;
    }
    private void clearResult() {
        hasResult=false; if(result==null)return;
        result.setText(R.string.ready); category.setText(""); normalized.setText(""); resultCard.setBackground(background(Color.rgb(226,237,240)));
    }
    private void calculate() {
        clearResult();
        weight.setError(null);
        height.setError(null);

        double kg = 0;
        double metres = 0;
        boolean valid = true;

        try {
            double inputWeight = BmiCalculator.number(weight.getText().toString());
            kg = BmiCalculator.kilograms(inputWeight,
                    weightUnit.getSelectedItemPosition());
            BmiCalculator.validateWeight(kg);
        } catch (IllegalArgumentException e) {
            weight.setError(e.getMessage());
            valid = false;
        }

        try {
            double inputHeight = BmiCalculator.number(height.getText().toString());
            metres = BmiCalculator.metres(inputHeight,
                    heightUnit.getSelectedItemPosition());
            BmiCalculator.validateHeight(metres);
        } catch (IllegalArgumentException e) {
            height.setError(e.getMessage());
            valid = false;
        }

        // Dismiss the keyboard so errors and Reset stay visible.
        InputMethodManager keyboard = (InputMethodManager)
                getSystemService(Context.INPUT_METHOD_SERVICE);
        keyboard.hideSoftInputFromWindow(weight.getWindowToken(), 0);
        weight.clearFocus();
        height.clearFocus();

        if (!valid) {
            result.setText(R.string.invalid);
            return;
        }

        double bmi = BmiCalculator.calculate(kg, metres);
        showResult(bmi, kg, metres);
    }

    private void showResult(double bmi, double kg, double metres) {
        result.setText(String.format(Locale.UK, "BMI %.2f", bmi));
        category.setText(BmiCalculator.category(bmi));
        normalized.setText(String.format(Locale.UK,
                "%.2f kg ÷ (%.3f m × %.3f m)\nCategory uses the unrounded BMI value.",
                kg, metres, metres));

        int[] colors = {0xFFE1EDF7, 0xFFE0EEE5, 0xFFFFEED9, 0xFFF3E4EA};
        int index = BmiCalculator.categoryIndex(bmi);
        resultCard.setBackground(background(colors[index]));
        hasResult = true;
        result.announceForAccessibility(result.getText() + ", " + category.getText());
    }
    @Override public void onSaveInstanceState(Bundle state) {
        state.putString("weight",weight.getText().toString()); state.putString("height",height.getText().toString());
        state.putInt("weightUnit",weightUnit.getSelectedItemPosition()); state.putInt("heightUnit",heightUnit.getSelectedItemPosition()); state.putBoolean("result",hasResult); super.onSaveInstanceState(state);
    }
}
