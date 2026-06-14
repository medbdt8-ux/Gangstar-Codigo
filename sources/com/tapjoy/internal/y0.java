package com.tapjoy.internal;

import android.content.Context;
import android.os.Build;
import com.tapjoy.TJAppInfo;
import com.tapjoy.TJDeviceInfo;
import com.tapjoy.TJDeviceNetwork;
import com.tapjoy.TapjoyConnectCore;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f53478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Float f53479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f53480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f53481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f53482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f53483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z0 f53484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final u0 f53485m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b1 f53486n;

    public y0() {
        z0 geo = new z0();
        u0 carrier = new u0();
        b1 os = new b1();
        Intrinsics.checkNotNullParameter(geo, "geo");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        Intrinsics.checkNotNullParameter(os, "os");
        this.f53473a = null;
        this.f53474b = null;
        this.f53475c = null;
        this.f53476d = null;
        this.f53477e = null;
        this.f53478f = null;
        this.f53479g = null;
        this.f53480h = null;
        this.f53481i = null;
        this.f53482j = null;
        this.f53483k = null;
        this.f53484l = geo;
        this.f53485m = carrier;
        this.f53486n = os;
        this.f53473a = TJAppInfo.INSTANCE.getManagedDeviceID();
        this.f53474b = "android";
        TJDeviceNetwork tJDeviceNetwork = TJDeviceNetwork.INSTANCE;
        this.f53475c = tJDeviceNetwork.getConnectionType();
        this.f53476d = tJDeviceNetwork.getConnectionSubType();
        this.f53477e = Build.MODEL;
        Context context = TapjoyConnectCore.getInstance().getContext();
        TJDeviceInfo tJDeviceInfo = TJDeviceInfo.INSTANCE;
        this.f53478f = tJDeviceInfo.getVolume(context);
        this.f53479g = tJDeviceInfo.getBatteryLevel(context);
        this.f53480h = tJDeviceInfo.getBrightness(context);
        this.f53481i = tJDeviceInfo.getScreenWidth(context);
        this.f53482j = tJDeviceInfo.getScreenHeight(context);
        this.f53483k = tJDeviceInfo.getScreenDPI(context);
    }
}
