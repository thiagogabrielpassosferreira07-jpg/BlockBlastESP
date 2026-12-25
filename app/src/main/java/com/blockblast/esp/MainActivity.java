package com.blockblast.esp;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(30, 50, 30, 30);

        TextView title = new TextView(this);
        title.setText("BLOCK BLAST ESP");
        title.setTextSize(26);
        layout.addView(title);

        Button start = new Button(this);
        start.setText("ATIVAR ESP");
        layout.addView(start);

        Button stop = new Button(this);
        stop.setText("FECHAR ESP");
        layout.addView(stop);

        start.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Intent permission = new Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName())
                );
                startActivity(permission);
            } else {
                startService(new Intent(this, OverlayService.class));
            }
        });

        stop.setOnClickListener(v ->
            stopService(new Intent(this, OverlayService.class))
        );

        setContentView(layout);
    }
}
