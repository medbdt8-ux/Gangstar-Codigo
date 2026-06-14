package com.iab.omid.library.kidoznet.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f33467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f33468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f33469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f33470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f33471e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f33467a = context;
        this.f33468b = (AudioManager) context.getSystemService("audio");
        this.f33469c = aVar;
        this.f33470d = cVar;
    }

    private float a() {
        return this.f33469c.a(this.f33468b.getStreamVolume(3), this.f33468b.getStreamMaxVolume(3));
    }

    private void b() {
        this.f33470d.a(this.f33471e);
    }

    public void c() {
        this.f33471e = a();
        b();
        this.f33467a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f33467a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float fA = a();
        if (a(fA)) {
            this.f33471e = fA;
            b();
        }
    }

    private boolean a(float f10) {
        return f10 != this.f33471e;
    }
}
