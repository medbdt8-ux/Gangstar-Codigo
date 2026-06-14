package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.gameloft.android.ANMP.GloftGGHM.MainActivity;
import com.gameloft.android.ANMP.GloftGGHM.R;

/* JADX INFO: loaded from: classes5.dex */
public class PermissionPlugin implements u1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Activity f19460a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f19461b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f19462c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f19463d = false;

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f19465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f19466c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f19467e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f19468f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f19469g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f19470h;

        a(String str, int i10, int i11, int i12, int i13, int i14, boolean z10) {
            this.f19464a = str;
            this.f19465b = i10;
            this.f19466c = i11;
            this.f19467e = i12;
            this.f19468f = i13;
            this.f19469g = i14;
            this.f19470h = z10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            PermissionPlugin.requestPermission(this.f19464a, PermissionPlugin.f19460a.getString(this.f19465b), PermissionPlugin.f19460a.getString(this.f19466c), PermissionPlugin.f19460a.getString(this.f19467e), PermissionPlugin.f19460a.getString(this.f19468f), PermissionPlugin.f19460a.getString(this.f19469g), this.f19470h);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19472b;

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                boolean unused = PermissionPlugin.f19463d = true;
            }
        }

        /* JADX INFO: renamed from: com.gameloft.android.ANMP.GloftGGHM.PackageUtils.PermissionPlugin$b$b, reason: collision with other inner class name */
        class ViewOnClickListenerC0283b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Dialog f19474a;

            ViewOnClickListenerC0283b(Dialog dialog) {
                this.f19474a = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                boolean unused = PermissionPlugin.f19463d = true;
                this.f19474a.dismiss();
            }
        }

        b(String str, String str2) {
            this.f19471a = str;
            this.f19472b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT < 30) {
                AlertDialog.Builder builder = new AlertDialog.Builder(PermissionPlugin.f19460a);
                builder.setMessage(this.f19471a).setCancelable(false).setPositiveButton(R.string.A1, new a());
                builder.setCustomTitle(PermissionPlugin.getCustomTitle(this.f19472b));
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.setCancelable(false);
                alertDialogCreate.setCanceledOnTouchOutside(false);
                alertDialogCreate.show();
                ((TextView) alertDialogCreate.findViewById(android.R.id.message)).setGravity(17);
                return;
            }
            Dialog dialog = new Dialog(SUtils.getActivity());
            dialog.setContentView(R.layout.f19596j);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            TextView textView = (TextView) dialog.findViewById(R.id.J);
            textView.setText(this.f19471a);
            float f10 = PermissionPlugin.f19460a.getResources().getDisplayMetrics().density;
            int i10 = (int) (12.0f * f10);
            textView.setPadding(i10, (int) (f10 * 60.0f), i10, i10);
            ((TextView) dialog.findViewById(R.id.f19582v)).setVisibility(4);
            ((Button) dialog.findViewById(R.id.f19564d)).setVisibility(4);
            Button button = (Button) dialog.findViewById(R.id.f19565e);
            button.setText(R.string.A1);
            button.setOnClickListener(new ViewOnClickListenerC0283b(dialog));
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
            dialog.show();
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f19477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f19478c;

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                int unused = PermissionPlugin.f19462c = 1;
            }
        }

        class b implements DialogInterface.OnClickListener {
            b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                int unused = PermissionPlugin.f19462c = 3;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + SUtils.getApplicationContext().getPackageName()));
                    intent.setFlags(268435456);
                    PermissionPlugin.f19460a.startActivity(intent);
                } catch (Exception unused2) {
                    Intent intent2 = new Intent("android.settings.APPLICATION_SETTINGS");
                    intent2.setFlags(268435456);
                    PermissionPlugin.f19460a.startActivity(intent2);
                }
            }
        }

        /* JADX INFO: renamed from: com.gameloft.android.ANMP.GloftGGHM.PackageUtils.PermissionPlugin$c$c, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0284c implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0284c() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                int unused = PermissionPlugin.f19462c = 2;
            }
        }

        class d implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Dialog f19482a;

            d(Dialog dialog) {
                this.f19482a = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int unused = PermissionPlugin.f19462c = 1;
                this.f19482a.dismiss();
            }
        }

        class e implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Dialog f19484a;

            e(Dialog dialog) {
                this.f19484a = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int unused = PermissionPlugin.f19462c = 3;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + SUtils.getApplicationContext().getPackageName()));
                    intent.setFlags(268435456);
                    PermissionPlugin.f19460a.startActivity(intent);
                } catch (Exception unused2) {
                    Intent intent2 = new Intent("android.settings.APPLICATION_SETTINGS");
                    intent2.setFlags(268435456);
                    PermissionPlugin.f19460a.startActivity(intent2);
                }
                this.f19484a.dismiss();
            }
        }

        class f implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Dialog f19486a;

            f(Dialog dialog) {
                this.f19486a = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int unused = PermissionPlugin.f19462c = 2;
                this.f19486a.dismiss();
            }
        }

        c(String str, String str2, boolean z10) {
            this.f19476a = str;
            this.f19477b = str2;
            this.f19478c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT < 30) {
                AlertDialog.Builder builder = new AlertDialog.Builder(PermissionPlugin.f19460a);
                builder.setMessage(this.f19476a).setCancelable(false).setNegativeButton(R.string.f19703z1, new a());
                builder.setCustomTitle(PermissionPlugin.getCustomTitle(this.f19477b));
                if (this.f19478c) {
                    builder.setPositiveButton(R.string.B1, new b());
                } else {
                    builder.setPositiveButton(R.string.C1, new DialogInterfaceOnClickListenerC0284c());
                }
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.setCancelable(false);
                alertDialogCreate.setCanceledOnTouchOutside(false);
                alertDialogCreate.show();
                ((TextView) alertDialogCreate.findViewById(android.R.id.message)).setGravity(17);
                return;
            }
            Dialog dialog = new Dialog(SUtils.getActivity());
            dialog.setContentView(R.layout.f19596j);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            TextView textView = (TextView) dialog.findViewById(R.id.J);
            textView.setText(this.f19476a);
            textView.setGravity(17);
            Button button = (Button) dialog.findViewById(R.id.f19564d);
            button.setText(R.string.f19703z1);
            button.setOnClickListener(new d(dialog));
            Button button2 = (Button) dialog.findViewById(R.id.f19565e);
            if (this.f19478c) {
                button2.setText(R.string.B1);
                button2.setOnClickListener(new e(dialog));
            } else {
                button2.setText(R.string.C1);
                button2.setOnClickListener(new f(dialog));
            }
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
            dialog.show();
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f19488a;

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Dialog f19489a;

            a(Dialog dialog) {
                this.f19489a = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.this.f19488a > 0) {
                    PermissionPlugin.increaseExactAlarmExplanationShowTimes();
                }
                this.f19489a.dismiss();
            }
        }

        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Dialog f19491a;

            b(Dialog dialog) {
                this.f19491a = dialog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.this.f19488a > 0) {
                    PermissionPlugin.increaseExactAlarmExplanationShowTimes();
                }
                PermissionPlugin.showExactAlarmSettings();
                this.f19491a.dismiss();
            }
        }

        d(int i10) {
            this.f19488a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PermissionPlugin.shouldShowExactAlarmExplanation(this.f19488a)) {
                Dialog dialog = new Dialog(SUtils.getActivity());
                dialog.setContentView(R.layout.f19596j);
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                TextView textView = (TextView) dialog.findViewById(R.id.J);
                textView.setText(R.string.U1);
                textView.setGravity(17);
                Button button = (Button) dialog.findViewById(R.id.f19564d);
                button.setText(R.string.f19703z1);
                button.setOnClickListener(new a(dialog));
                Button button2 = (Button) dialog.findViewById(R.id.f19565e);
                button2.setText(R.string.B1);
                button2.setOnClickListener(new b(dialog));
                dialog.setCancelable(false);
                dialog.setCanceledOnTouchOutside(false);
                dialog.show();
            }
        }
    }

    public static String GetAliasOfPermission(String str) {
        return str.equals("android.permission.GET_ACCOUNTS") ? "Contacts" : str.equals("android.permission.ACCESS_COARSE_LOCATION") ? "Location" : str.equals("android.permission.SEND_SMS") ? "Sms" : str.equals("android.permission.RECORD_AUDIO") ? "Microphone" : str.equals("android.permission.READ_PHONE_STATE") ? "Phone" : str.equals("android.permission.CAMERA") ? "Camera" : str.equals("android.permission.POST_NOTIFICATIONS") ? "Notification" : "Storage";
    }

    public static boolean IsFirstTimeAskingForPermission(String str) {
        try {
            String strGetAliasOfPermission = GetAliasOfPermission(str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("firstTimeAskingFor_");
            sb2.append(strGetAliasOfPermission);
            return SUtils.getPreferenceInt(sb2.toString(), -1, "permissions") == -1;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean IsNeverAskAgainTicked(String str) {
        boolean z10 = !ActivityCompat.shouldShowRequestPermissionRationale(f19460a, str);
        if (IsFirstTimeAskingForPermission(str)) {
            return false;
        }
        return z10;
    }

    public static void SetAskedForPermission(String str) {
        try {
            String str2 = "firstTimeAskingFor_" + GetAliasOfPermission(str);
            if (SUtils.getPreferenceInt(str2, -1, "permissions") == -1) {
                SUtils.setPreference(str2, 1, "permissions");
            } else if (SUtils.getPreferenceInt(str2, 0, "permissions") != 0) {
                SUtils.setPreference(str2, 0, "permissions");
            }
        } catch (Exception unused) {
        }
    }

    private static int askSystemForPermission(String str) {
        f19461b = 0;
        Intent intent = new Intent();
        intent.setClassName(SUtils.getApplicationContext().getPackageName(), "com.gameloft.android.ANMP.GloftGGHM.PackageUtils.PermissionActivity");
        intent.putExtra("permissionType", str);
        f19460a.startActivityForResult(intent, 700);
        while (true) {
            int i10 = f19461b;
            if (i10 != 0) {
                return i10;
            }
            try {
                Thread.sleep(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean canScheduleExactAlarm() {
        if (Build.VERSION.SDK_INT >= 31) {
            return ((AlarmManager) f19460a.getSystemService(AlarmManager.class)).canScheduleExactAlarms();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TextView getCustomTitle(String str) {
        TextView textView = new TextView(f19460a);
        textView.setText(str);
        textView.setTextSize(17.0f);
        textView.setPadding(0, 50, 0, 0);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setGravity(17);
        textView.setTypeface(textView.getTypeface(), 1);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void increaseExactAlarmExplanationShowTimes() {
        if (Build.VERSION.SDK_INT >= 31) {
            String str = "explanationShowTimes_" + GetAliasOfPermission("android.permission.SCHEDULE_EXACT_ALARM");
            SUtils.setPreference(str, Integer.valueOf(SUtils.getPreferenceInt(str, 0, "permissions") + 1), "permissions");
        }
    }

    public static boolean isCameraPermissionEnabled() {
        return AndroidUtils.isPermissionEnabled("android.permission.CAMERA");
    }

    public static boolean isContactsPermissionEnabled() {
        return AndroidUtils.isPermissionEnabled("android.permission.GET_ACCOUNTS");
    }

    public static boolean isLocationPermissionEnabled() {
        return AndroidUtils.isPermissionEnabled("android.permission.ACCESS_COARSE_LOCATION");
    }

    public static boolean isMicrophonePermissionEnabled() {
        return AndroidUtils.isPermissionEnabled("android.permission.RECORD_AUDIO");
    }

    public static boolean isNativeInit() {
        return ((MainActivity) f19460a).IsNativeInitialized();
    }

    public static boolean isNotificationPermissionEnabled() {
        return AndroidUtils.AreNotificationsEnabled();
    }

    public static boolean isPhonePermissionEnabled() {
        return AndroidUtils.isPermissionEnabled("android.permission.READ_PHONE_STATE");
    }

    public static boolean isSMSPermissionEnabled() {
        return AndroidUtils.isPermissionEnabled("android.permission.SEND_SMS");
    }

    public static boolean isStoragePermissionEnabled() {
        return AndroidUtils.isPermissionEnabled("android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static int requestCameraPermission(boolean z10) {
        return requestPermission("android.permission.CAMERA", R.string.f19650l2, R.string.f19610b2, R.string.X1, R.string.V1, R.string.W1, z10);
    }

    public static void requestCameraPermissionAsync(boolean z10) {
        requestPermissionAsync("android.permission.CAMERA", R.string.f19650l2, R.string.f19610b2, R.string.X1, R.string.V1, R.string.W1, z10);
    }

    public static int requestContactsPermission(boolean z10) {
        return requestPermission("android.permission.GET_ACCOUNTS", R.string.f19650l2, R.string.f19610b2, R.string.f19606a2, R.string.Y1, R.string.Z1, z10);
    }

    public static void requestContactsPermissionAsync(boolean z10) {
        requestPermissionAsync("android.permission.GET_ACCOUNTS", R.string.f19650l2, R.string.f19610b2, R.string.f19606a2, R.string.Y1, R.string.Z1, z10);
    }

    public static int requestLocationPermission(boolean z10) {
        return requestPermission("android.permission.ACCESS_COARSE_LOCATION", R.string.f19650l2, R.string.f19610b2, R.string.f19622e2, R.string.f19614c2, R.string.f19618d2, z10);
    }

    public static void requestLocationPermissionAsync(boolean z10) {
        requestPermissionAsync("android.permission.ACCESS_COARSE_LOCATION", R.string.f19650l2, R.string.f19610b2, R.string.f19622e2, R.string.f19614c2, R.string.f19618d2, z10);
    }

    public static int requestMicrophonePermission(boolean z10) {
        return requestPermission("android.permission.RECORD_AUDIO", R.string.f19650l2, R.string.f19610b2, R.string.f19634h2, R.string.f19626f2, R.string.f19630g2, z10);
    }

    public static void requestMicrophonePermissionAsync(boolean z10) {
        requestPermissionAsync("android.permission.RECORD_AUDIO", R.string.f19650l2, R.string.f19610b2, R.string.f19634h2, R.string.f19626f2, R.string.f19630g2, z10);
    }

    public static int requestNotificationPermission(boolean z10) {
        if (Build.VERSION.SDK_INT >= 33) {
            return requestPermission("android.permission.POST_NOTIFICATIONS", R.string.f19650l2, R.string.f19610b2, R.string.f19646k2, R.string.f19638i2, R.string.f19642j2, z10);
        }
        return 1;
    }

    public static void requestNotificationPermissionAsync(boolean z10) {
        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissionAsync("android.permission.POST_NOTIFICATIONS", R.string.f19650l2, R.string.f19610b2, R.string.f19646k2, R.string.f19638i2, R.string.f19642j2, z10);
        }
    }

    public static int requestPermission(String str, int i10, int i11, int i12, int i13, int i14, boolean z10) {
        return requestPermission(str, f19460a.getString(i10), f19460a.getString(i11), f19460a.getString(i12), f19460a.getString(i13), f19460a.getString(i14), z10);
    }

    public static void requestPermissionAsync(String str, int i10, int i11, int i12, int i13, int i14, boolean z10) {
        a aVar = new a(str, i11, i10, i12, i13, i14, z10);
        aVar.setName("Thread-R-Perms");
        aVar.start();
    }

    public static int requestPhonePermission(boolean z10) {
        return requestPermission("android.permission.READ_PHONE_STATE", R.string.f19650l2, R.string.f19610b2, R.string.f19662o2, R.string.f19654m2, R.string.f19658n2, z10);
    }

    public static void requestPhonePermissionAsync(boolean z10) {
        requestPermissionAsync("android.permission.READ_PHONE_STATE", R.string.f19650l2, R.string.f19610b2, R.string.f19662o2, R.string.f19654m2, R.string.f19658n2, z10);
    }

    public static int requestSMSPermission(boolean z10) {
        return requestPermission("android.permission.SEND_SMS", R.string.f19650l2, R.string.f19610b2, R.string.f19674r2, R.string.f19666p2, R.string.f19670q2, z10);
    }

    public static void requestSMSPermissionAsync(boolean z10) {
        requestPermissionAsync("android.permission.SEND_SMS", R.string.f19650l2, R.string.f19610b2, R.string.f19674r2, R.string.f19666p2, R.string.f19670q2, z10);
    }

    public static void requestScheduleExactAlarmPermission(int i10) {
        if (Build.VERSION.SDK_INT >= 31) {
            f19460a.runOnUiThread(new d(i10));
        }
    }

    public static int requestStoragePermission(boolean z10) {
        return requestPermission("android.permission.WRITE_EXTERNAL_STORAGE", R.string.f19650l2, R.string.f19610b2, R.string.f19686u2, R.string.f19678s2, R.string.f19682t2, z10);
    }

    public static void requestStoragePermissionAsync(boolean z10) {
        requestPermissionAsync("android.permission.WRITE_EXTERNAL_STORAGE", R.string.f19650l2, R.string.f19610b2, R.string.f19686u2, R.string.f19678s2, R.string.f19682t2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldShowExactAlarmExplanation(int i10) {
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        if (i10 <= 0) {
            return true;
        }
        String strGetAliasOfPermission = GetAliasOfPermission("android.permission.SCHEDULE_EXACT_ALARM");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("explanationShowTimes_");
        sb2.append(strGetAliasOfPermission);
        return SUtils.getPreferenceInt(sb2.toString(), 0, "permissions") < i10;
    }

    public static void showExactAlarmSettings() {
        if (Build.VERSION.SDK_INT >= 31) {
            Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:" + f19460a.getPackageName()));
            intent.setFlags(268435456);
            f19460a.startActivity(intent);
        }
    }

    private static void showExplanationMessage(String str, String str2) {
        f19463d = false;
        f19460a.runOnUiThread(new b(str2, str));
        while (!f19463d) {
            try {
                Thread.sleep(100L);
            } catch (Exception unused) {
            }
        }
    }

    public static void showPermissionsMessage(int i10, int i11, boolean z10) {
        showPermissionsMessage(f19460a.getString(i10), f19460a.getString(i11), z10);
    }

    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        if (i10 != 700) {
            return false;
        }
        f19461b = i11;
        return true;
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        f19460a = activity;
        f19461b = 0;
    }

    @Override // u1.a
    public void onPostNativePause() {
    }

    @Override // u1.a
    public void onPostNativeResume() {
    }

    @Override // u1.a
    public void onPreNativePause() {
    }

    @Override // u1.a
    public void onPreNativeResume() {
    }

    private static void showPermissionsMessage(String str, String str2, boolean z10) {
        f19460a.runOnUiThread(new c(str2, str, z10));
        while (f19462c == 0) {
            try {
                Thread.sleep(100L);
            } catch (Exception unused) {
            }
        }
    }

    public static int requestPermission(String str, String str2, String str3, String str4, String str5, String str6, boolean z10) {
        if (!isNativeInit()) {
            return 0;
        }
        f19461b = 0;
        if (ContextCompat.checkSelfPermission(SUtils.getApplicationContext(), str) == 0) {
            return 1;
        }
        boolean zIsNeverAskAgainTicked = IsNeverAskAgainTicked(str);
        SetAskedForPermission(str);
        if (Build.VERSION.SDK_INT < 30) {
            if (zIsNeverAskAgainTicked) {
                if (z10) {
                    showPermissionsMessage(str3, str5, zIsNeverAskAgainTicked);
                }
                return 0;
            }
            showExplanationMessage(str2, str6);
        } else if (ActivityCompat.shouldShowRequestPermissionRationale(f19460a, str)) {
            showExplanationMessage(str2, str6);
        }
        boolean z11 = false;
        int i10 = 1;
        while (!z11) {
            f19462c = 0;
            if (askSystemForPermission(str) == 2) {
                f19462c = 0;
                boolean zShouldShowRequestPermissionRationale = ActivityCompat.shouldShowRequestPermissionRationale(f19460a, str);
                showPermissionsMessage(str3, !zShouldShowRequestPermissionRationale ? str5 : str4, !zShouldShowRequestPermissionRationale);
                int i11 = f19462c;
                if (i11 == 1) {
                    i10 = 0;
                    z11 = true;
                }
                if (i11 == 2) {
                    z11 = false;
                }
                if (i11 == 3) {
                    i10 = 0;
                }
            }
            z11 = true;
        }
        return i10;
    }
}
