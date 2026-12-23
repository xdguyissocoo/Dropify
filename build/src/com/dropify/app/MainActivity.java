package com.dropify.app;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String TAG = "MainActivity";
    
    public static final int MODE_NEARBY = 1;
    public static final int MODE_CODE = 2;
    public static final int MODE_QR = 3;
    
    private int currentMode = MODE_NEARBY;
    private Handler mainHandler;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mainHandler = new Handler(Looper.getMainLooper());
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(0x0f0f23);
        layout.setPadding(32, 32, 32, 32);
        
        TextView title = new TextView(this);
        title.setText("Dropify");
        title.setTextSize(48);
        title.setTextColor(0xec4899);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        layout.addView(title);
        
        // Add spacer using LayoutParams
        View spacer = new View(this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 2);
        spacer.setBackgroundColor(0x1e293b);
        spacer.setLayoutParams(lp);
        layout.addView(spacer);
        
        LinearLayout buttons = new LinearLayout(this);
        buttons.setOrientation(LinearLayout.VERTICAL);
        // Avoid SpacingParams - add padding to buttons instead
        
        Button btnNearby = new Button(this);
        btnNearby.setText("Nearby Sharing");
        btnNearby.setTextColor(0xffffffff);
        btnNearby.setBackgroundColor(0x6a0dad);
        btnNearby.setPadding(24, 16, 24, 16);
        btnNearby.setOnClickListener(v -> {
            currentMode = MODE_NEARBY;
            startNearbyDiscovery();
        });
        buttons.addView(btnNearby);
        
        Button btnCode = new Button(this);
        btnCode.setText("Sharing Code");
        btnCode.setTextColor(0xffffffff);
        btnCode.setBackgroundColor(0x3b82f6);
        btnCode.setPadding(24, 16, 24, 16);
        btnCode.setOnClickListener(v -> {
            currentMode = MODE_CODE;
            startCodeSharing();
        });
        buttons.addView(btnCode);
        
        Button btnQR = new Button(this);
        btnQR.setText("QR Sharing");
        btnQR.setTextColor(0xffffffff);
        btnQR.setBackgroundColor(0x06b6d4);
        btnQR.setPadding(24, 16, 24, 16);
        btnQR.setOnClickListener(v -> {
            currentMode = MODE_QR;
            startQRSharing();
        });
        buttons.addView(btnQR);
        
        layout.addView(buttons);
        
        View spacer2 = new View(this);
        LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 2);
        spacer2.setBackgroundColor(0x1e293b);
        spacer2.setLayoutParams(lp2);
        layout.addView(spacer2);
        
        Button btnSettings = new Button(this);
        btnSettings.setText("Settings");
        btnSettings.setTextColor(0xffffffff);
        btnSettings.setBackgroundColor(0x1f2937);
        btnSettings.setPadding(24, 16, 24, 16);
        btnSettings.setOnClickListener(v -> {
            startActivity(new Intent(this, SettingsActivity.class));
        });
        layout.addView(btnSettings);
        
        setContentView(layout);
        
        startNearbyDiscovery();
    }
    
    private void startNearbyDiscovery() {
        mainHandler.post(() -> {
            Toast.makeText(this, "Starting nearby discovery", Toast.LENGTH_SHORT).show();
            Log.d(TAG, "Starting nearby device discovery");
        });
    }
    
    private void startCodeSharing() {
        mainHandler.post(() -> {
            Toast.makeText(this, "Starting code sharing mode", Toast.LENGTH_SHORT).show();
            Log.d(TAG, "Starting code sharing mode");
        });
    }
    
    private void startQRSharing() {
        mainHandler.post(() -> {
            Toast.makeText(this, "Starting QR sharing mode", Toast.LENGTH_SHORT).show();
            Log.d(TAG, "Starting QR sharing mode");
        });
    }
    
    @Override
    protected void onActivityResult(int requestCode, int resultCode, android.content.Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.d(TAG, "onActivityResult: request=" + requestCode + " result=" + resultCode);
    }
}