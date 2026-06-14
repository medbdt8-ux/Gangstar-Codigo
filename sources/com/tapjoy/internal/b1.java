package com.tapjoy.internal;

import android.os.Build;
import com.tapjoy.TJDeviceInfo;
import com.tapjoy.TJStore;
import com.tapjoy.TJTracking;
import com.tapjoy.TapjoyConnectCore;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f53249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f53250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f53252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f53253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f53254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f53255i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n0 f53256j;

    public b1() {
        n0 android2 = new n0();
        Intrinsics.checkNotNullParameter(android2, "android");
        this.f53247a = null;
        this.f53248b = null;
        this.f53249c = null;
        this.f53250d = false;
        this.f53251e = null;
        this.f53252f = null;
        this.f53253g = null;
        this.f53254h = null;
        this.f53255i = null;
        this.f53256j = android2;
        this.f53247a = Locale.getDefault().getLanguage();
        TJStore tJStore = TJStore.INSTANCE;
        this.f53248b = tJStore.getStore();
        this.f53249c = Boolean.valueOf(tJStore.getStoreView());
        TJTracking tJTracking = TJTracking.INSTANCE;
        this.f53250d = tJTracking.getAdTrackingEnableIfPresent();
        this.f53251e = tJTracking.getAdvertisingIdIfAllowed();
        this.f53252f = "android";
        this.f53253g = Build.VERSION.RELEASE;
        this.f53254h = TimeZone.getDefault().getID();
        this.f53255i = TJDeviceInfo.INSTANCE.getTheme(TapjoyConnectCore.getInstance().getContext());
    }
}
