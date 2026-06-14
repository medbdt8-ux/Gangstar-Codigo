package com.ironsource.sdk.controller;

import android.app.Activity;
import android.media.AudioManager;
import com.ironsource.C3633o4;
import com.ironsource.S7;
import com.ironsource.mediationsdk.logger.IronLog;

/* JADX INFO: loaded from: classes7.dex */
class t {

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AudioManager f39276a;

        a(AudioManager audioManager) {
            this.f39276a = audioManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.a(this.f39276a);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AudioManager f39277a;

        b(AudioManager audioManager) {
            this.f39277a = audioManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.b(this.f39277a);
        }
    }

    t() {
    }

    public static void a(Activity activity) {
        S7.f35745a.b(new a((AudioManager) activity.getSystemService("audio")));
    }

    public static void b(Activity activity) {
        S7.f35745a.b(new b((AudioManager) activity.getSystemService("audio")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(AudioManager audioManager) {
        try {
            audioManager.abandonAudioFocus(null);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(AudioManager audioManager) {
        try {
            audioManager.requestAudioFocus(null, 3, 2);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }
}
