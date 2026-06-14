package com.iab.omid.library.appodeal.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f32530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f32531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.appodeal.devicevolume.a f32532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f32533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReference<Float> f32534e;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float fA = d.this.a();
            if (((Float) d.this.f32534e.getAndSet(Float.valueOf(fA))).floatValue() != fA) {
                d.this.f32533d.a(fA);
            }
        }
    }

    public d(Handler handler, Context context, com.iab.omid.library.appodeal.devicevolume.a aVar, c cVar) {
        super(handler);
        this.f32534e = new AtomicReference<>(Float.valueOf(-1.0f));
        this.f32530a = context;
        this.f32531b = (AudioManager) context.getSystemService("audio");
        this.f32532c = aVar;
        this.f32533d = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float a() {
        return this.f32532c.a(this.f32531b.getStreamVolume(3), this.f32531b.getStreamMaxVolume(3));
    }

    private void d() {
        new Thread(new a()).start();
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        d();
    }

    public void b() {
        d();
        this.f32530a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void c() {
        this.f32530a.getContentResolver().unregisterContentObserver(this);
    }
}
