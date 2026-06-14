package com.ironsource;

import android.app.Activity;
import android.content.Context;
import com.ironsource.C3671q8;
import com.ironsource.mediationsdk.logger.IronLog;

/* JADX INFO: renamed from: com.ironsource.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3732u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C3732u2 f39568a;

    /* JADX INFO: renamed from: com.ironsource.u2$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39569a;

        static {
            int[] iArr = new int[C3671q8.a.values().length];
            f39569a = iArr;
            try {
                iArr[C3671q8.a.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39569a[C3671q8.a.Device.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39569a[C3671q8.a.Controller.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static C3732u2 a() {
        C3732u2 c3732u2 = f39568a;
        return c3732u2 == null ? new C3732u2() : c3732u2;
    }

    public boolean a(Activity activity) {
        if (a.f39569a[C3451da.e().b().ordinal()] != 3) {
            return false;
        }
        try {
            com.ironsource.sdk.controller.v vVar = (com.ironsource.sdk.controller.v) P9.b((Context) activity).a().k();
            if (vVar == null) {
                return true;
            }
            vVar.l("back");
            return true;
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return false;
        }
    }
}
