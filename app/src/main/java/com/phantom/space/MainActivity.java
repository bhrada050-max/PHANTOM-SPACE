package com.phantom.space;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout root;
    EditText pin;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        showLock();
    }

    void base() {
        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setGravity(Gravity.CENTER);
        root.setPadding(35,35,35,35);
        root.setBackgroundColor(Color.rgb(12,14,23));
        setContentView(root);
    }

    void showLock() {
        base();

        TextView title = new TextView(this);
        title.setText("PHANTOM SPACE");
        title.setTextSize(27);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView sub = new TextView(this);
        sub.setText("PRIVATE VIRTUAL SPACE");
        sub.setTextColor(Color.LTGRAY);
        sub.setGravity(Gravity.CENTER);
        root.addView(sub);

        pin = new EditText(this);
        pin.setHint("Enter PIN");
        pin.setHintTextColor(Color.GRAY);
        pin.setTextColor(Color.WHITE);
        pin.setGravity(Gravity.CENTER);
        pin.setInputType(2);
        root.addView(pin);

        Button enter = new Button(this);
        enter.setText("UNLOCK");
        root.addView(enter);

        enter.setOnClickListener(v -> {
            if(pin.getText().toString().equals("6969")) {
                showHome();
            } else {
                Toast.makeText(this,"Wrong PIN",Toast.LENGTH_SHORT).show();
                pin.setText("");
            }
        });
    }

    void showHome() {
        base();

        TextView title = new TextView(this);
        title.setText("PHANTOM SPACE");
        title.setTextSize(26);
        title.setTextColor(Color.WHITE);
        root.addView(title);

        TextView info = new TextView(this);
        info.setText("\nYour private space is ready.\n\nOffline mode active.");
        info.setTextSize(17);
        info.setTextColor(Color.LTGRAY);
        root.addView(info);

        Button apps = new Button(this);
        apps.setText("PRIVATE APPS");
        root.addView(apps);

        Button settings = new Button(this);
        settings.setText("SETTINGS");
        root.addView(settings);

        Button exit = new Button(this);
        exit.setText("LOCK SPACE");
        root.addView(exit);
        exit.setOnClickListener(v -> showLock());
    }
}
