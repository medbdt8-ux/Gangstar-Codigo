package com.tapjoy.internal;

import com.tapjoy.TJApiDecoded;
import com.tapjoy.TJAppInfo;
import com.tapjoy.TJTracking;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f53402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f53403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f53404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f53405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e1 f53406j;

    public p0() {
        e1 publisher = new e1();
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        this.f53397a = null;
        this.f53398b = null;
        this.f53399c = null;
        this.f53400d = null;
        this.f53401e = null;
        this.f53402f = null;
        this.f53403g = null;
        this.f53404h = null;
        this.f53405i = null;
        this.f53406j = publisher;
        this.f53397a = TJApiDecoded.INSTANCE.getAppID();
        TJTracking tJTracking = TJTracking.INSTANCE;
        this.f53398b = tJTracking.getUnityAdsIdfi();
        this.f53399c = tJTracking.getLevelPlayAuid();
        TJAppInfo tJAppInfo = TJAppInfo.INSTANCE;
        this.f53400d = tJAppInfo.getAppVersion();
        this.f53401e = tJAppInfo.getPkgId();
        this.f53402f = tJAppInfo.getPkgVer();
        Integer pkgRev = tJAppInfo.getPkgRev();
        this.f53403g = pkgRev != null ? pkgRev.toString() : null;
        this.f53404h = tJAppInfo.getAppGroupId();
        this.f53405i = tJAppInfo.getAppCategory();
    }
}
