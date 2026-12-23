package com.dropify.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;

public class SecurityActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(0x0f0f23);
        layout.setPadding(32, 32, 32, 32);
        
        TextView title = new TextView(this);
        title.setText("Security");
        title.setTextSize(24);
        title.setTextColor(0xec4899);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        layout.addView(title);
        
        layout.addView(createSpacer());
        
        LinearLayout options = new LinearLayout(this);
        options.setOrientation(LinearLayout.VERTICAL);
        options.setPadding(0, 8, 0, 8);
        
        TextView opt1 = new TextView(this);
        opt1.setText("End-to-end encryption: On");
        opt1.setTextColor(0x64748b);
        opt1.setTextSize(14);
        options.addView(opt1);
        
        TextView opt2 = new TextView(this);
        opt2.setText("Device authentication required");
        opt2.setTextColor(0x64748b);
        opt2.setTextSize(14);
        options.addView(opt2);
        
        TextView opt3 = new TextView(this);
        opt3.setText("Expiring sharing sessions: 24h");
        opt3.setTextColor(0x64748b);
        opt3.setTextSize(14);
        options.addView(opt3);
        
        TextView opt4 = new TextView(this);
        opt4.setText("Secure pairing codes");
        opt4.setTextColor(0x64748b);
        opt4.setTextSize(14);
        options.addView(opt4);
        
        layout.addView(options);
        
        layout.addView(createSpacer());
        
        Button resetBtn = new Button(this);
        resetBtn.setText("Reset Security");
        resetBtn.setTextColor(0xffffffff);
        resetBtn.setBackgroundColor(0xef4444);
        resetBtn.setPadding(24, 16, 24, 16);
        resetBtn.setOnClickListener(v -> {
            // TODO: Reset security settings
        });
        layout.addView(resetBtn);
        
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