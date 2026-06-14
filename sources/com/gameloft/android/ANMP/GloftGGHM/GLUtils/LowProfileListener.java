package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.ViewConfigurationCompat;
import androidx.media3.common.C;

/* JADX INFO: loaded from: classes5.dex */
public class LowProfileListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static View.OnSystemUiVisibilityChangeListener f19213a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f19214b = "";

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f19215a;

        a(Activity activity) {
            this.f19215a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            LowProfileListener.MakeImmersive(this.f19215a);
        }
    }

    class b implements View.OnSystemUiVisibilityChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f19216a;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LowProfileListener.MakeImmersive(b.this.f19216a);
            }
        }

        b(Activity activity) {
            this.f19216a = activity;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i10) {
            if (i10 == 0) {
                new Handler().postDelayed(new a(), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
        }
    }

    public static void ActivateImmersiveMode(Activity activity) {
        if (ViewConfigurationCompat.hasPermanentMenuKey(ViewConfiguration.get(activity.getApplicationContext()))) {
            return;
        }
        MakeImmersive(activity);
        RegisterSystemUIListener(activity);
        new Handler().postDelayed(new a(activity), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void MakeImmersive(Activity activity) {
        activity.getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    private static void RegisterSystemUIListener(Activity activity) {
        if (f19213a == null || !f19214b.equals(activity.getClass().getSimpleName())) {
            f19214b = activity.getClass().getSimpleName();
            f19213a = new b(activity);
        }
        activity.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(f19213a);
    }

    public static void onKeyDown(Activity activity, int i10) {
        if (ViewConfigurationCompat.hasPermanentMenuKey(ViewConfiguration.get(activity.getApplicationContext()))) {
            return;
        }
        if (i10 == 25 || i10 == 24) {
            ActivateImmersiveMode(activity);
        }
    }
}
