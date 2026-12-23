package com.dropify.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;

public class RemoteSessionActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(0x0f0f23);
        layout.setPadding(32, 32, 32, 32);
        
        TextView title = new TextView(this);
        title.setText("QR Scan Result");
        title.setTextSize(24);
        title.setTextColor(0xec4899);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        layout.addView(title);
        
        layout.addView(createSpacer());
        
        TextView senderDevice = new TextView(this);
        senderDevice.setText("Sender: ---");
        senderDevice.setTextColor(0xf8fafc);
        layout.addView(senderDevice);
        
        TextView senderPlatform = new TextView(this);
        senderPlatform.setText("Platform: ---");
        senderPlatform.setTextColor(0x64748b);
        layout.addView(senderPlatform);
        
        layout.addView(createSpacer());
        
        TextView availableFiles = new TextView(this);
        availableFiles.setText("Available files: ---");
        availableFiles.setTextColor(0x64748b);
        layout.addView(availableFiles);
        
        TextView totalSize = new TextView(this);
        totalSize.setText("Total size: ---");
        totalSize.setTextColor(0x64748b);
        layout.addView(totalSize);
        
        layout.addView(createSpacer());
        
        Button approveBtn = new Button(this);
        approveBtn.setText("Approve and Receive");
        approveBtn.setTextColor(0xffffffff);
        approveBtn.setBackgroundColor(0x10b981);
        approveBtn.setPadding(24, 16, 24, 16);
        approveBtn.setOnClickListener(v -> {
            // TODO: Approve and receive files
        });
        layout.addView(approveBtn);
        
        Button rejectBtn = new Button(this);
        rejectBtn.setText("Reject");
        rejectBtn.setTextColor(0xffffffff);
        rejectBtn.setBackgroundColor(0xef4444);
        rejectBtn.setPadding(24, 16, 24, 16);
        rejectBtn.setOnClickListener(v -> {
            finish();
        });
        layout.addView(rejectBtn);
        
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