package com.tapjoy.internal;

import android.os.Build;
import com.tapjoy.TJAppInfo;
import com.tapjoy.TJDeviceInfo;
import com.tapjoy.TJDeviceUtils;
import com.tapjoy.TJTracking;
import com.tapjoy.TapjoyConnectCore;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f53373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f53378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f53379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f53380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f53381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Boolean f53382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f53383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Long f53384l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Long f53385m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Boolean f53386n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Boolean f53387o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Integer f53388p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Integer f53389q;

    public n0() {
        this.f53373a = null;
        this.f53374b = null;
        this.f53375c = null;
        this.f53376d = null;
        this.f53377e = null;
        this.f53378f = null;
        this.f53379g = null;
        this.f53380h = null;
        this.f53381i = null;
        this.f53382j = null;
        this.f53383k = null;
        this.f53384l = null;
        this.f53385m = null;
        this.f53386n = null;
        this.f53387o = null;
        this.f53388p = null;
        this.f53389q = null;
        this.f53373a = TJDeviceInfo.INSTANCE.getDeviceScreenLayoutSize(TapjoyConnectCore.getInstance().getContext());
        TJAppInfo tJAppInfo = TJAppInfo.INSTANCE;
        this.f53374b = tJAppInfo.getInstaller();
        TJTracking tJTracking = TJTracking.INSTANCE;
        this.f53375c = tJTracking.getAppSetID();
        this.f53376d = tJTracking.getAndroidIDIfAllowed();
        this.f53377e = Build.MANUFACTURER;
        Long deviceGpsVersion = tJTracking.getDeviceGpsVersion();
        this.f53378f = deviceGpsVersion != null ? deviceGpsVersion.toString() : null;
        Integer packagedGpsVersion = tJTracking.getPackagedGpsVersion();
        this.f53379g = packagedGpsVersion != null ? packagedGpsVersion.toString() : null;
        this.f53380h = Boolean.valueOf(!tJTracking.isAdvertisingIdAllowed());
        this.f53381i = Boolean.valueOf(tJTracking.getAdIdCheckDisabled());
        this.f53382j = Boolean.valueOf(tJTracking.getLegacyIdFallbackAllowed());
        this.f53383k = tJAppInfo.getPkgSign();
        TJDeviceUtils tJDeviceUtils = TJDeviceUtils.INSTANCE;
        this.f53384l = Long.valueOf(tJDeviceUtils.getAvailableDiskSpace());
        this.f53385m = Long.valueOf(tJDeviceUtils.getTotalDiskSpace());
        this.f53389q = tJAppInfo.getTargetSdkVersion();
        this.f53388p = tJAppInfo.getMinSdkVersion();
        this.f53386n = tJAppInfo.getAdUnitThemeChanged();
        this.f53387o = tJAppInfo.getWebThemeChanged();
    }
}
