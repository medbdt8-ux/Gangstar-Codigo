package com.ironsource;

import android.app.Activity;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ironsource.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3558k implements hg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<Activity> f37470a;

    public C3558k(Activity activity) {
        this.f37470a = new WeakReference<>(activity);
    }

    @Override // com.ironsource.hg
    public void a() {
        Activity activity = this.f37470a.get();
        if (activity == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 30) {
            activity.getWindow().setFlags(1024, 1024);
            return;
        }
        WindowInsetsController windowInsetsController = activity.getWindow().getDecorView().getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.hide(WindowInsets.Type.statusBars());
        }
    }
}
