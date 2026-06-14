package com.hyprmx.android.sdk.audio;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.os.RemoteException;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.f f31542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f31543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f31544d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, Context context, Handler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f31544d = lVar;
        this.f31541a = context;
        this.f31542b = kotlin.g.lazy(new i(this));
        this.f31543c = new m(a(a()), b(a()));
    }

    public static int b(AudioManager audioManager) {
        try {
            return audioManager.getStreamMaxVolume(3);
        } catch (RemoteException unused) {
            HyprMXLog.e("There was an error getting stream's max volume.");
            return 1;
        }
    }

    public final AudioManager a() {
        return (AudioManager) this.f31542b.getValue();
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        super.onChange(z10);
        d dVar = this.f31544d.f31547b;
        m mVar = this.f31543c;
        dVar.a(new m(a(a()), mVar.f31550b, mVar.f31551c));
    }

    public static int a(AudioManager audioManager) {
        try {
            return audioManager.getStreamVolume(3);
        } catch (RemoteException unused) {
            HyprMXLog.e("There was an error getting the current volume.");
            return 0;
        }
    }
}
