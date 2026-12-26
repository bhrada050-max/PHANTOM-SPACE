package com.phantom.space;

import android.app.*;
import android.os.*;
import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    LinearLayout root;
    EditText pin;
    boolean unlocked = false;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        showLock();
        setupEntryNotification();
    }

    void setupEntryNotification() {
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 69);
            return;
        }
        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(new NotificationChannel("phantom_entry", "ورود خصوصی", NotificationManager.IMPORTANCE_LOW));
        }
        PendingIntent pi = PendingIntent.getActivity(this, 69, new Intent(this, MainActivity.class), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification.Builder nb = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(this, "phantom_entry") : new Notification.Builder(this);
        nb.setSmallIcon(android.R.drawable.ic_lock_lock).setContentTitle("فضای خصوصی").setContentText("برای ورود لمس کن").setContentIntent(pi).setOngoing(true).setAutoCancel(false);
        nm.notify(6969, nb.build());
    }

    @Override public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);
        if (requestCode == 69 && results.length > 0 && results[0] == PackageManager.PERMISSION_GRANTED) setupEntryNotification();
    }

    int dp(int n) { return (int)(n * getResources().getDisplayMetrics().density); }

    void base() {
        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(dp(24), dp(28), dp(24), dp(24));
        root.setBackgroundColor(Color.rgb(10,15,25));
        setContentView(root);
    }

    TextView label(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(Color.WHITE);
        t.setGravity(Gravity.CENTER);
        t.setPadding(0, dp(8), 0, dp(8));
        root.addView(t);
        return t;
    }

    Button action(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setAllCaps(false);
        root.addView(b, new LinearLayout.LayoutParams(-1, dp(52)));
        return b;
    }

    String savedPin() {
        return getSharedPreferences("phantom", MODE_PRIVATE).getString("pin", "6969");
    }

    void showLock() {
        unlocked = false;
        base();
        label("PHANTOM SPACE", 27);
        label("فضای خصوصی", 18);
        label("رمز خصوصی را وارد کن", 14);
        pin = new EditText(this);
        pin.setHint("رمز PHANTOM SPACE");
        pin.setInputType(2);
        pin.setGravity(Gravity.CENTER);
        root.addView(pin, new LinearLayout.LayoutParams(-1, dp(55)));
        action("ورود").setOnClickListener(v -> {
            if (pin.getText().toString().equals(savedPin())) {
                unlocked = true;
                showHome();
            } else {
                pin.setText("");
                Toast.makeText(this, "رمز اشتباه است", Toast.LENGTH_SHORT).show();
            }
        });
        label("رمز گوشی همان رمز قبلی خودت است.", 12);
    }

    void showHome() {
        base();
        label("PHANTOM SPACE", 26);
        label("فضای خصوصی باز است", 15);
        action("برنامه‌های خصوصی").setOnClickListener(v -> showApps());
        action("ترمینال خصوصی").setOnClickListener(v -> showTerminal());
        action("تغییر رمز خصوصی").setOnClickListener(v -> changePin());
        action("قفل کردن فضا").setOnClickListener(v -> showLock());
    }

    void showApps() {
        base();
        label("برنامه‌های خصوصی", 22);
        label("این بخش برای فهرست برنامه‌های انتخابی آماده شده است.", 14);
        label("نسخه اصلی برنامه‌ها و اطلاعات گوشی حذف نمی‌شود.", 12);
        action("بازگشت").setOnClickListener(v -> showHome());
    }

    void changePin() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(1);
        EditText oldPin = new EditText(this);
        oldPin.setHint("رمز فعلی");
        oldPin.setInputType(2);
        EditText newPin = new EditText(this);
        newPin.setHint("رمز جدید؛ ۴ تا ۱۲ رقم");
        newPin.setInputType(2);
        box.addView(oldPin);
        box.addView(newPin);
        new AlertDialog.Builder(this).setTitle("تغییر رمز خصوصی").setView(box)
            .setNegativeButton("انصراف", null)
            .setPositiveButton("ذخیره", (d,w) -> {
                String n = newPin.getText().toString();
                if (!oldPin.getText().toString().equals(savedPin())) {
                    Toast.makeText(this, "رمز فعلی اشتباه است", Toast.LENGTH_SHORT).show();
                } else if (!n.matches("[0-9]{4,12}")) {
                    Toast.makeText(this, "رمز جدید باید ۴ تا ۱۲ رقم باشد", Toast.LENGTH_SHORT).show();
                } else {
                    getSharedPreferences("phantom", MODE_PRIVATE).edit().putString("pin", n).apply();
                    Toast.makeText(this, "رمز تغییر کرد", Toast.LENGTH_SHORT).show();
                }
            }).show();
    }

    void showTerminal() {
        base();
        label("ترمینال خصوصی", 22);
        TextView output = label("PHANTOM://PRIVATE\nآماده دریافت دستور...", 14);
        EditText command = new EditText(this);
        command.setHint("دستور را وارد کن");
        root.addView(command, new LinearLayout.LayoutParams(-1, dp(52)));
        action("اجرای دستور").setOnClickListener(v -> {
            String c = command.getText().toString().trim().toLowerCase();
            command.setText("");
            if (c.equals("help")) output.append("\nدستورهای مجاز: help, status, apps, lock, clear\nدستور تأیید شد.");
            else if (c.equals("status")) output.append("\nفضای خصوصی باز است.\nدستور تأیید شد.");
            else if (c.equals("apps")) output.append("\nبخش برنامه‌های خصوصی انتخاب نشده است.\nدستور تأیید شد.");
            else if (c.equals("clear")) output.setText("PHANTOM://PRIVATE");
            else if (c.equals("lock")) showLock();
            else output.append("\nدستور اشتباه است.");
        });
        action("بازگشت").setOnClickListener(v -> showHome());
    }
}
