package com.iab.omid.library.jungroup.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import com.iab.omid.library.jungroup.adsession.l;
import com.iab.omid.library.jungroup.internal.i;
import com.iab.omid.library.jungroup.internal.j;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AudioManager f33356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f33357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f33358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33359e;

    public c(Handler handler, Context context, a aVar, j jVar) {
        super(handler);
        this.f33355a = context;
        this.f33356b = (AudioManager) context.getSystemService("audio");
        this.f33357c = aVar;
        this.f33358d = jVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        float f10;
        super.onChange(z10);
        int streamVolume = this.f33356b.getStreamVolume(3);
        int streamMaxVolume = this.f33356b.getStreamMaxVolume(3);
        this.f33357c.getClass();
        if (streamMaxVolume <= 0 || streamVolume <= 0) {
            f10 = 0.0f;
        } else {
            f10 = streamVolume / streamMaxVolume;
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
        }
        if (f10 != this.f33359e) {
            this.f33359e = f10;
            j jVar = this.f33358d;
            jVar.f33384a = f10;
            if (jVar.f33388e == null) {
                jVar.f33388e = com.iab.omid.library.jungroup.internal.c.f33367c;
            }
            Iterator it = Collections.unmodifiableCollection(jVar.f33388e.f33369b).iterator();
            while (it.hasNext()) {
                com.iab.omid.library.jungroup.publisher.b bVar = ((l) it.next()).f33347e;
                i.f33382a.a(bVar.c(), "setDeviceVolume", Float.valueOf(f10), bVar.f33393a);
            }
        }
    }
}
