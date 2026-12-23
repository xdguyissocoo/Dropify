package com.dropify.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;

public class DeviceInfoActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(0x0f0f23);
        layout.setPadding(32, 32, 32, 32);
        
        TextView title = new TextView(this);
        title.setText("Device Info");
        title.setTextSize(24);
        title.setTextColor(0xec4899);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        layout.addView(title);
        
        layout.addView(createSpacer());
        
        LinearLayout infoLayout = new LinearLayout(this);
        infoLayout.setOrientation(LinearLayout.VERTICAL);
        infoLayout.setPadding(0, 16, 0, 16);
        
        TextView deviceName = new TextView(this);
        deviceName.setText("Device: " + android.os.Build.MODEL);
        deviceName.setTextColor(0xf8fafc);
        deviceName.setTextSize(14);
        infoLayout.addView(deviceName);
        
        TextView osVersion = new TextView(this);
        osVersion.setText("OS: API " + android.os.Build.VERSION.SDK_INT);
        osVersion.setTextColor(0x64748b);
        osVersion.setTextSize(14);
        infoLayout.addView(osVersion);
        
        TextView localIp = new TextView(this);
        localIp.setText("IP: ---");
        localIp.setTextColor(0x64748b);
        localIp.setTextSize(14);
        infoLayout.addView(localIp);
        
        TextView storage = new TextView(this);
        storage.setText("Storage: ---");
        storage.setTextColor(0x64748b);
        storage.setTextSize(14);
        infoLayout.addView(storage);
        
        layout.addView(infoLayout);
        
        layout.addView(createSpacer());
        
        Button closeBtn = new Button(this);
        closeBtn.setText("Close");
        closeBtn.setTextColor(0xffffffff);
        closeBtn.setBackgroundColor(0x64748b);
        closeBtn.setPadding(24, 16, 24, 16);
        closeBtn.setOnClickListener(v -> finish());
        layout.addView(closeBtn);
        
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