package com.iab.omid.library.vungle.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f33994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f33995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AudioManager f33996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.iab.omid.library.vungle.devicevolume.a f33997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f33998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference<Float> f33999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f34000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f34001h;

    class a implements Runnable {

        /* JADX INFO: renamed from: com.iab.omid.library.vungle.devicevolume.d$a$a, reason: collision with other inner class name */
        class RunnableC0418a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ float f34003a;

            RunnableC0418a(float f10) {
                this.f34003a = f10;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f33998e.a(this.f34003a);
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float fA = d.this.a();
            d.this.f34000g.set(false);
            if (((Float) d.this.f33999f.getAndSet(Float.valueOf(fA))).floatValue() != fA) {
                d.this.f33994a.post(new RunnableC0418a(fA));
            }
        }
    }

    public d(Handler handler, Context context, com.iab.omid.library.vungle.devicevolume.a aVar, c cVar) {
        super(handler);
        this.f33999f = new AtomicReference<>(Float.valueOf(-1.0f));
        this.f34000g = new AtomicBoolean(false);
        this.f34001h = Executors.newSingleThreadExecutor();
        this.f33994a = handler;
        this.f33995b = context;
        this.f33996c = (AudioManager) context.getSystemService("audio");
        this.f33997d = aVar;
        this.f33998e = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float a() {
        return this.f33997d.a(this.f33996c.getStreamVolume(3), this.f33996c.getStreamMaxVolume(3));
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        if (this.f34000g.getAndSet(true)) {
            return;
        }
        d();
    }

    private void d() {
        this.f34001h.submit(new a());
    }

    public void b() {
        d();
        this.f33995b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void c() {
        this.f33995b.getContentResolver().unregisterContentObserver(this);
    }
}
