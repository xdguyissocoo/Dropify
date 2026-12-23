package com.dropify.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.view.View;

public class SettingsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(0x0f0f23);
        layout.setPadding(32, 32, 32, 32);
        
        TextView title = new TextView(this);
        title.setText("Settings");
        title.setTextSize(24);
        title.setTextColor(0xec4899);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        layout.addView(title);
        
        layout.addView(createSpacer());
        
        LinearLayout options = new LinearLayout(this);
        options.setOrientation(LinearLayout.VERTICAL);
        options.setPadding(0, 8, 0, 8);
        
        TextView opt1 = new TextView(this);
        opt1.setText("Enable Nearby Sharing");
        opt1.setTextColor(0x64748b);
        opt1.setTextSize(14);
        options.addView(opt1);
        
        TextView opt2 = new TextView(this);
        opt2.setText("Enable Code Sharing");
        opt2.setTextColor(0x64748b);
        opt2.setTextSize(14);
        options.addView(opt2);
        
        TextView opt3 = new TextView(this);
        opt3.setText("Enable QR Sharing");
        opt3.setTextColor(0x64748b);
        opt3.setTextSize(14);
        options.addView(opt3);
        
        layout.addView(options);
        
        layout.addView(createSpacer());
        
        Button saveBtn = new Button(this);
        saveBtn.setText("Save Settings");
        saveBtn.setTextColor(0xffffffff);
        saveBtn.setBackgroundColor(0x64748b);
        saveBtn.setPadding(24, 16, 24, 16);
        saveBtn.setOnClickListener(v -> finish());
        layout.addView(saveBtn);
        
        setContentView(layout);
    }
    
    private View createSpacer() {
        View v = new View(this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 2);
        v.setBackgroundColor(0x1e293b);
        v.setLayoutParams(lp);
        return v;
    }
}