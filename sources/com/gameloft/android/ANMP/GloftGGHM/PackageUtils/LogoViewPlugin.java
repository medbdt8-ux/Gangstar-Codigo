package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import com.gameloft.android.ANMP.GloftGGHM.R;

/* JADX INFO: loaded from: classes5.dex */
public class LogoViewPlugin implements u1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static LogoViewPlugin f19450d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private v f19451a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f19452b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewGroup f19453c = null;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LogoViewPlugin.this.f19453c.addView(LogoViewPlugin.this.f19451a);
            LogoViewPlugin.this.f19451a.requestFocus();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LogoViewPlugin.this.f19451a.setVisibility(8);
            LogoViewPlugin.this.f19453c.removeViewInLayout(LogoViewPlugin.this.f19451a);
            LogoViewPlugin.this.f19451a.setImageResource(0);
            LogoViewPlugin.this.f19451a = null;
        }
    }

    public static void CloseLogo() {
        f19450d.a();
    }

    public static void ShowLogo(int i10, int i11, int i12) {
        if (i10 <= 0) {
            i10 = R.drawable.f19558b;
        }
        f19450d.b(i10, i11, i12);
    }

    private void a() {
        if (this.f19451a == null) {
            return;
        }
        this.f19452b.runOnUiThread(new b());
    }

    private void b(int i10, int i11, int i12) {
        if (this.f19451a != null) {
            return;
        }
        this.f19451a = new v(this.f19452b, i10, i11, i12);
        this.f19452b.runOnUiThread(new a());
    }

    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return false;
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        this.f19452b = activity;
        this.f19453c = viewGroup;
        f19450d = this;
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
}
