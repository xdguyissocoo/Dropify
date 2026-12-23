package com.dropify.app;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.view.View;
import java.io.File;

public class FileTransferActivity extends Activity {
    private Handler mainHandler;

    private static final String TAG = "FileTransferActivity";
    
    private ProgressBar transferProgress;
    private TextView transferStatus;
    private TextView transferSpeed;
    private TextView remainingTime;
    private File currentFile;
    private long totalFilesSize;
    private long transferredBytes;
    private Thread transferThread;
    private boolean isPaused = false;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(0x0f0f23);
        layout.setPadding(24, 24, 24, 24);
        
        TextView title = new TextView(this);
        title.setText("File Transfer");
        title.setTextSize(24);
        title.setTextColor(0xec4899);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        layout.addView(title);
        
        layout.addView(createSpacer());
        
        transferProgress = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        layout.addView(transferProgress);
        
        transferStatus = new TextView(this);
        transferStatus.setText("Waiting for approval...");
        transferStatus.setTextColor(0xf8fafc);
        layout.addView(transferStatus);
        
        layout.addView(createSpacer());
        
        LinearLayout speedLayout = new LinearLayout(this);
        speedLayout.setOrientation(LinearLayout.HORIZONTAL);
        speedLayout.setGravity(android.view.Gravity.CENTER);
        
        transferSpeed = new TextView(this);
        transferSpeed.setText("0 KB/s");
        transferSpeed.setTextColor(0xa3e635);
        speedLayout.addView(transferSpeed);
        
        remainingTime = new TextView(this);
        remainingTime.setText("00:00 remaining");
        remainingTime.setTextColor(0x64748b);
        speedLayout.addView(remainingTime);
        
        layout.addView(speedLayout);
        
        layout.addView(createSpacer());
        
        LinearLayout buttons = new LinearLayout(this);
        buttons.setOrientation(LinearLayout.HORIZONTAL);
        buttons.setPadding(0, 16, 0, 16);
        
        Button btnApprove = new Button(this);
        btnApprove.setText("Approve");
        btnApprove.setTextColor(0xffffffff);
        btnApprove.setBackgroundColor(0x10b981);
        btnApprove.setPadding(16, 8, 16, 8);
        btnApprove.setOnClickListener(v -> onApproveClick());
        buttons.addView(btnApprove);
        
        Button btnReject = new Button(this);
        btnReject.setText("Reject");
        btnReject.setTextColor(0xffffffff);
        btnReject.setBackgroundColor(0xef4444);
        btnReject.setPadding(16, 8, 16, 8);
        btnReject.setOnClickListener(v -> onRejectClick());
        buttons.addView(btnReject);
        
        layout.addView(buttons);
        
        Button btnCancel = new Button(this);
        btnCancel.setText("Cancel");
        btnCancel.setTextColor(0xffffffff);
        btnCancel.setBackgroundColor(0x6b7280);
        btnCancel.setPadding(24, 16, 24, 16);
        btnCancel.setOnClickListener(v -> onCancelClick());
        layout.addView(btnCancel);
        
        setContentView(layout);
        
        // Get intent data
        String filePath = getIntent().getStringExtra("file_path");
        totalFilesSize = getIntent().getLongExtra("total_size", 0);
        
        if (filePath != null) {
            currentFile = new File(filePath);
            startFileTransfer(currentFile);
        }
    }
    
    private View createSpacer() {
        View v = new View(this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 2);
        v.setBackgroundColor(0x1e293b);
        v.setLayoutParams(lp);
        return v;
    }
    
    private void startFileTransfer(File file) {
        transferThread = new Thread(() -> {
            try {
                transferredBytes = 0;
                isPaused = false;
                
                long fileSize = file.length();
                long bytesRead = 0;
                
                mainHandler.post(() -> {
                    transferStatus.setText("Transferring: " + file.getName());
                });
                
                while (bytesRead < fileSize && !isPaused) {
                    Thread.sleep(100);
                    bytesRead += 1024;
                    long progress = (bytesRead * 100) / fileSize;
                    final long progressFinal = progress;
                    final long bytesReadFinal = bytesRead;
                    mainHandler.post(() -> {
                        transferProgress.setProgress((int) progressFinal);
                        transferSpeed.setText(String.format("%d KB/s", bytesReadFinal / 1024));
                    });
                }
                
                if (!isPaused) {
                    mainHandler.post(() -> {
                        transferStatus.setText("Transfer complete: " + file.getName());
                    });
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                mainHandler.post(() -> {
                    transferStatus.setText("Transfer interrupted");
                });
            }
        });
        transferThread.start();
    }
    
    public void onApproveClick() {
        finish();
    }
    
    public void onRejectClick() {
        finish();
    }
    
    public void onCancelClick() {
        isPaused = true;
        if (transferThread != null) {
            transferThread.interrupt();
        }
        finish();
    }
}