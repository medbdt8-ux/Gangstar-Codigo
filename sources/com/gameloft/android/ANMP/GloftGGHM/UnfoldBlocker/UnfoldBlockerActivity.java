package com.gameloft.android.ANMP.GloftGGHM.UnfoldBlocker;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes5.dex */
public class UnfoldBlockerActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AlertDialog f19718a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f19719b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19720c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f19721e = "UnfoldBlockerActivity";

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (i10 == -1) {
                UnfoldBlockerActivity.this.c();
                UnfoldBlockerActivity.this.f(2);
            }
        }
    }

    class b implements DialogInterface.OnKeyListener {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                UnfoldBlockerActivity.this.c();
                UnfoldBlockerActivity.this.f(2);
            }
        }

        b() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0 || keyEvent.getRepeatCount() >= 1) {
                return false;
            }
            if (i10 != 4 && i10 != 97) {
                return false;
            }
            new Handler().postDelayed(new a(), 300L);
            return true;
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (i10 == -1) {
                UnfoldBlockerActivity.this.a();
            }
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (i10 == -2) {
                UnfoldBlockerActivity.this.c();
                UnfoldBlockerActivity.this.f(1);
            }
        }
    }

    class e implements DialogInterface.OnKeyListener {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                UnfoldBlockerActivity.this.c();
                UnfoldBlockerActivity.this.f(1);
            }
        }

        e() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0 || keyEvent.getRepeatCount() >= 1) {
                return false;
            }
            if (i10 != 4 && i10 != 97) {
                return false;
            }
            new Handler().postDelayed(new a(), 300L);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        c();
        finishAffinity();
        System.exit(0);
    }

    private void b() {
        AlertDialog alertDialog = this.f19718a;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.f19718a.dismiss();
            this.f19718a = null;
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        AlertDialog alertDialog = this.f19718a;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f19718a.dismiss();
        this.f19718a = null;
    }

    private void d(int i10) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this, R.style.Theme_AppCompat_Light_Dialog_Alert).create();
        this.f19718a = alertDialogCreate;
        alertDialogCreate.setTitle((CharSequence) null);
        this.f19718a.setCancelable(false);
        if (i10 == 1) {
            this.f19718a.setMessage(getString(com.gameloft.android.ANMP.GloftGGHM.R.string.f19685u1));
            this.f19718a.setButton(-1, "Exit", new a());
            this.f19718a.setOnKeyListener(new b());
        } else {
            if (i10 != 2) {
                return;
            }
            this.f19718a.setMessage(getString(com.gameloft.android.ANMP.GloftGGHM.R.string.f19695x));
            this.f19718a.setButton(-1, "YES", new c());
            this.f19718a.setButton(-2, "NO", new d());
            this.f19718a.setOnKeyListener(new e());
        }
    }

    private float e() {
        Configuration configuration = getResources().getConfiguration();
        Point point = new Point(configuration.screenWidthDp, configuration.screenHeightDp);
        return Float.parseFloat(String.format("%.2f", Float.valueOf(Math.max(point.x, point.y) / Math.min(point.x, point.y))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i10) {
        if (this.f19718a == null) {
            d(i10);
        }
        this.f19718a.show();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (Float.compare(this.f19719b, e()) != 0) {
            b();
        }
        this.f19719b = e();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f19720c = true;
        b();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f19720c) {
            b();
            this.f19720c = false;
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.f19719b = e();
        f(1);
    }
}
