package v0;

import android.content.ComponentName;
import android.os.IBinder;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentName f82793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f82794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f82795c;

    public d(e eVar, ComponentName componentName, IBinder iBinder) {
        this.f82795c = eVar;
        this.f82793a = componentName;
        this.f82794b = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f82795c.a(this.f82793a, this.f82794b);
    }
}
