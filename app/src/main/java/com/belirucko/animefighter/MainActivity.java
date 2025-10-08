package com.belirucko.animefighter;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatButton;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private AppCompatEditText inputCurrency;
    private TextView textResult;
    private AppCompatButton btnLookup, btnReset;

    private Map<String, String> currencySymbolMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind views
        inputCurrency = findViewById(R.id.inputCurrency);
        textResult = findViewById(R.id.textResult);
        btnLookup = findViewById(R.id.btnLookup);
        btnReset = findViewById(R.id.btnReset);

        currencySymbolMap = getCurrencySymbolMap();

        btnLookup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lookupSymbol();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputCurrency.setText("");
                textResult.setText("Symbol will appear here.");
            }
        });
    }

    private void lookupSymbol() {
        String input = inputCurrency.getText().toString().trim().toLowerCase(Locale.US);

        if (TextUtils.isEmpty(input)) {
            Toast.makeText(this, "Please enter a currency code or name.", Toast.LENGTH_SHORT).show();
            return;
        }

        String symbol = currencySymbolMap.get(input);

        if (symbol != null && !symbol.isEmpty()) {
            textResult.setText(symbol);
        } else {
            textResult.setText("No symbol found for \"" + input + "\".");
        }
    }

    // Currency code and name map
    public static Map<String, String> getCurrencySymbolMap() {
        Map<String, String> map = new HashMap<>();

        // Popular currencies (code and common names)
        map.put("usd", "$");
        map.put("dollar", "$");
        map.put("us dollar", "$");
        map.put("eur", "€");
        map.put("euro", "€");
        map.put("gbp", "£");
        map.put("pound", "£");
        map.put("british pound", "£");
        map.put("jpy", "¥");
        map.put("yen", "¥");
        map.put("japanese yen", "¥");
        map.put("inr", "₹");
        map.put("rupee", "₹");
        map.put("indian rupee", "₹");
        map.put("aud", "A$");
        map.put("australian dollar", "A$");
        map.put("cad", "C$");
        map.put("canadian dollar", "C$");
        map.put("chf", "CHF");
        map.put("swiss franc", "CHF");
        map.put("cny", "¥");
        map.put("rmb", "¥");
        map.put("chinese yuan", "¥");
        map.put("krw", "₩");
        map.put("won", "₩");
        map.put("south korean won", "₩");
        map.put("sgd", "S$");
        map.put("singapore dollar", "S$");
        map.put("hkd", "HK$");
        map.put("hong kong dollar", "HK$");
        map.put("mxn", "$");
        map.put("mexican peso", "$");
        map.put("zar", "R");
        map.put("rand", "R");
        map.put("south african rand", "R");
        map.put("brl", "R$");
        map.put("brazilian real", "R$");
        map.put("rub", "₽");
        map.put("russian ruble", "₽");
        map.put("sek", "kr");
        map.put("swedish krona", "kr");
        map.put("nok", "kr");
        map.put("norwegian krone", "kr");
        map.put("dkk", "kr");
        map.put("danish krone", "kr");
        map.put("pln", "zł");
        map.put("polish zloty", "zł");
        map.put("try", "₺");
        map.put("turkish lira", "₺");
        map.put("thb", "฿");
        map.put("thai baht", "฿");
        map.put("php", "₱");
        map.put("philippine peso", "₱");
        map.put("idr", "Rp");
        map.put("indonesian rupiah", "Rp");
        map.put("myr", "RM");
        map.put("malaysian ringgit", "RM");
        map.put("aed", "د.إ");
        map.put("uae dirham", "د.إ");
        map.put("sar", "ر.س");
        map.put("saudi riyal", "ر.س");
        map.put("egp", "£");
        map.put("egyptian pound", "£");
        map.put("ngn", "₦");
        map.put("nigerian naira", "₦");
        map.put("bdt", "৳");
        map.put("bangladeshi taka", "৳");
        map.put("lkr", "Rs");
        map.put("sri lankan rupee", "Rs");
        map.put("vnd", "₫");
        map.put("vietnamese dong", "₫");

        // Add more currencies as needed

        return map;
    }
}