package com.iab.omid.library.fyber.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f32931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f32932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f32933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f32934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f32935e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f32931a = context;
        this.f32932b = (AudioManager) context.getSystemService("audio");
        this.f32933c = aVar;
        this.f32934d = cVar;
    }

    private float a() {
        return this.f32933c.a(this.f32932b.getStreamVolume(3), this.f32932b.getStreamMaxVolume(3));
    }

    private void b() {
        this.f32934d.a(this.f32935e);
    }

    public void c() {
        this.f32935e = a();
        b();
        this.f32931a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f32931a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float fA = a();
        if (a(fA)) {
            this.f32935e = fA;
            b();
        }
    }

    private boolean a(float f10) {
        return f10 != this.f32935e;
    }
}
