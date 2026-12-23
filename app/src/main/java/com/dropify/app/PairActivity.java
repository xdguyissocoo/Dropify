package com.dropify.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.View;

public class PairActivity extends Activity {

    private EditText sharingCodeEdit;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(0x0f0f23);
        layout.setPadding(32, 32, 32, 32);
        
        TextView title = new TextView(this);
        title.setText("Sharing Code");
        title.setTextSize(24);
        title.setTextColor(0xec4899);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        layout.addView(title);
        
        layout.addView(createSpacer());
        
        sharingCodeEdit = new EditText(this);
        sharingCodeEdit.setTextColor(0xf8fafc);
        sharingCodeEdit.setBackgroundColor(0x1e293b);
        sharingCodeEdit.setPadding(16, 12, 16, 12);
        layout.addView(sharingCodeEdit);
        
        layout.addView(createSpacer());
        
        LinearLayout btnRow = new LinearLayout(this);
        btnRow.setOrientation(LinearLayout.HORIZONTAL);
        btnRow.setPadding(0, 8, 0, 8);
        
        Button generateBtn = new Button(this);
        generateBtn.setText("Generate");
        generateBtn.setTextColor(0xffffffff);
        generateBtn.setBackgroundColor(0x3b82f6);
        generateBtn.setPadding(16, 8, 16, 8);
        generateBtn.setOnClickListener(v -> {
            String code = String.format("%06d", (int)(Math.random() * 999999 + 100000));
            sharingCodeEdit.setText(code);
        });
        btnRow.addView(generateBtn);
        
        Button connectBtn = new Button(this);
        connectBtn.setText("Connect");
        connectBtn.setTextColor(0xffffffff);
        connectBtn.setBackgroundColor(0x10b981);
        connectBtn.setPadding(16, 8, 16, 8);
        connectBtn.setOnClickListener(v -> {
            String code = sharingCodeEdit.getText().toString();
            // TODO: Validate code and connect to sender
        });
        btnRow.addView(connectBtn);
        
        layout.addView(btnRow);
        
        layout.addView(createSpacer());
        
        TextView instruction = new TextView(this);
        instruction.setText("Enter the 6-digit code from the sender's device");
        instruction.setTextSize(12);
        instruction.setTextColor(0x64748b);
        instruction.setGravity(android.view.Gravity.CENTER);
        layout.addView(instruction);
        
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