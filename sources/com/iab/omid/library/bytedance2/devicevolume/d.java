package com.iab.omid.library.bytedance2.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f32801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f32802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f32803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f32804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f32805e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f32801a = context;
        this.f32802b = (AudioManager) context.getSystemService("audio");
        this.f32803c = aVar;
        this.f32804d = cVar;
    }

    private float a() {
        return this.f32803c.a(this.f32802b.getStreamVolume(3), this.f32802b.getStreamMaxVolume(3));
    }

    private void b() {
        this.f32804d.a(this.f32805e);
    }

    public void c() {
        this.f32805e = a();
        b();
        this.f32801a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f32801a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float fA = a();
        if (a(fA)) {
            this.f32805e = fA;
            b();
        }
    }

    private boolean a(float f10) {
        return f10 != this.f32805e;
    }
}
