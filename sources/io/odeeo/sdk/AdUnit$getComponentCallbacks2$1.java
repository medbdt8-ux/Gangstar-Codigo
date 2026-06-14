package io.odeeo.sdk;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class AdUnit$getComponentCallbacks2$1 implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdUnit f76500a;

    public AdUnit$getComponentCallbacks2$1(AdUnit adUnit) {
        this.f76500a = adUnit;
    }

    public static final void a(AdUnit this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.processConfigurationChange$odeeoSdk_release();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Handler handler = new Handler(Looper.getMainLooper());
        final AdUnit adUnit = this.f76500a;
        handler.postDelayed(new Runnable() { // from class: io.odeeo.sdk.d0
            @Override // java.lang.Runnable
            public final void run() {
                AdUnit$getComponentCallbacks2$1.a(adUnit);
            }
        }, 200L);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        io.odeeo.internal.w1.b.f76269a.d("ComponentCallbacks2: onLowMemory");
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("ComponentCallbacks2: onTrimMemory level: ", Integer.valueOf(i10)));
    }
}
