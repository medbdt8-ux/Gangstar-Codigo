package com.google.android.play.core.review.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
final class f extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f25891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ h f25892c;

    f(h hVar, IBinder iBinder) {
        this.f25892c = hVar;
        this.f25891b = iBinder;
    }

    @Override // com.google.android.play.core.review.internal.b
    public final void zza() {
        this.f25892c.f25894a.f25909m = zze.zzb(this.f25891b);
        zzt.k(this.f25892c.f25894a);
        this.f25892c.f25894a.f25903g = false;
        Iterator it = this.f25892c.f25894a.f25900d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f25892c.f25894a.f25900d.clear();
    }
}
