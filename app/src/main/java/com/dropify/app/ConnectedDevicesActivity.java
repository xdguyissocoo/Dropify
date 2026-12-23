package com.dropify.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.View;
import java.util.ArrayList;

public class ConnectedDevicesActivity extends Activity {

    private ListView devicesListView;
    private ArrayAdapter<String> devicesAdapter;
    private ArrayList<String> connectedDevices;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(0x0f0f23);
        layout.setPadding(24, 24, 24, 24);
        
        TextView title = new TextView(this);
        title.setText("Nearby Devices");
        title.setTextSize(24);
        title.setTextColor(0xec4899);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        layout.addView(title);
        
        layout.addView(createSpacer());
        
        connectedDevices = new ArrayList<>();
        devicesAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, connectedDevices);
        
        devicesListView = new ListView(this);
        devicesListView.setBackgroundColor(0x1e293b);
        devicesListView.setAdapter(devicesAdapter);
        layout.addView(devicesListView);
        
        layout.addView(createSpacer());
        
        Button refreshBtn = new Button(this);
        refreshBtn.setText("Refresh");
        refreshBtn.setTextColor(0xffffffff);
        refreshBtn.setBackgroundColor(0x64748b);
        refreshBtn.setPadding(24, 16, 24, 16);
        refreshBtn.setOnClickListener(v -> {
            // TODO: Refresh device list
        });
        layout.addView(refreshBtn);
        
        Button selectBtn = new Button(this);
        selectBtn.setText("Select Device");
        selectBtn.setTextColor(0xffffffff);
        selectBtn.setBackgroundColor(0x3b82f6);
        selectBtn.setPadding(24, 16, 24, 16);
        selectBtn.setOnClickListener(v -> {
            if (devicesAdapter.getCount() > 0) {
                String selected = devicesAdapter.getItem(0);
                onDeviceSelected(selected);
            }
        });
        layout.addView(selectBtn);
        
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
    
    public void onDeviceSelected(String deviceName) {
        // TODO: Select device and proceed with file transfer
        finish();
    }
}