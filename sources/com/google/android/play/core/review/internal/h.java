package com.google.android.play.core.review.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import h3.i;

/* JADX INFO: loaded from: classes5.dex */
final class h implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzt f25894a;

    /* synthetic */ h(zzt zztVar, i iVar) {
        this.f25894a = zztVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f25894a.f25898b.zzd("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        zzt zztVar = this.f25894a;
        zztVar.zzc().post(new f(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f25894a.f25898b.zzd("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        zzt zztVar = this.f25894a;
        zztVar.zzc().post(new g(this));
    }
}
