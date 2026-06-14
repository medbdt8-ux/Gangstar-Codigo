package com.iab.omid.library.applovin.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f32395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f32396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f32397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f32398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f32399e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f32395a = context;
        this.f32396b = (AudioManager) context.getSystemService("audio");
        this.f32397c = aVar;
        this.f32398d = cVar;
    }

    private float a() {
        return this.f32397c.a(this.f32396b.getStreamVolume(3), this.f32396b.getStreamMaxVolume(3));
    }

    private void b() {
        this.f32398d.a(this.f32399e);
    }

    public void c() {
        this.f32399e = a();
        b();
        this.f32395a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f32395a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float fA = a();
        if (a(fA)) {
            this.f32399e = fA;
            b();
        }
    }

    private boolean a(float f10) {
        return f10 != this.f32399e;
    }
}
