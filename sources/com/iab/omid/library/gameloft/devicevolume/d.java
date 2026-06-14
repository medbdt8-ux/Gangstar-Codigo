package com.iab.omid.library.gameloft.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f33066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f33067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f33068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f33069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f33070e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f33066a = context;
        this.f33067b = (AudioManager) context.getSystemService("audio");
        this.f33068c = aVar;
        this.f33069d = cVar;
    }

    private float a() {
        return this.f33068c.a(this.f33067b.getStreamVolume(3), this.f33067b.getStreamMaxVolume(3));
    }

    private void b() {
        this.f33069d.a(this.f33070e);
    }

    public void c() {
        this.f33070e = a();
        b();
        this.f33066a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f33066a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float fA = a();
        if (a(fA)) {
            this.f33070e = fA;
            b();
        }
    }

    private boolean a(float f10) {
        return f10 != this.f33070e;
    }
}
