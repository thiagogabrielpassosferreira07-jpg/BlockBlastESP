package com.blockblast.esp;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(35, 50, 35, 35);

        TextView title = new TextView(this);
        title.setText("BLOCK BLAST ESP");
        title.setTextSize(26);
        layout.addView(title);

        TextView status = new TextView(this);
        status.setText("Assistente de jogadas");
        status.setTextSize(17);
        layout.addView(status);

        Button permission = new Button(this);
        permission.setText("Ativar janela flutuante");

        permission.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Intent intent = new Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName())
                );
                startActivity(intent);
            } else {
                Toast.makeText(this,
                    "Permissão autorizada!",
                    Toast.LENGTH_SHORT).show();
            }
        });

        layout.addView(permission);
        setContentView(layout);
    }
}
