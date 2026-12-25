package com.blockblast.esp;

import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.os.Build;
import android.view.Gravity;
import android.view.WindowManager;
import android.view.View;
import android.view.MotionEvent;
import android.widget.TextView;

public class OverlayService extends Service {

    private WindowManager manager;
    private TextView button;
    private WindowManager.LayoutParams params;
    private boolean active = false;

    @Override
    public void onCreate() {
        super.onCreate();

        manager = (WindowManager)
            getSystemService(WINDOW_SERVICE);

        button = new TextView(this);
        button.setText("ESP OFF");
        button.setTextColor(0xFFFFFFFF);
        button.setTextSize(15);
        button.setPadding(25, 18, 25, 18);
        button.setBackgroundColor(0xFF176B42);
        button.setGravity(Gravity.CENTER);

        int type = Build.VERSION.SDK_INT >= 26
            ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            : WindowManager.LayoutParams.TYPE_PHONE;

        params = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 30;
        params.y = 200;

        button.setOnClickListener(v -> {
            active = !active;
            button.setText(active ? "ESP ON" : "ESP OFF");
        });

        manager.addView(button, params);
    }

    @Override
    public void onDestroy() {
        if (button != null) {
            manager.removeView(button);
        }
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
