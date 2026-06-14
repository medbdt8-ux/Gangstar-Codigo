package com.gameloft.android.ANMP.GloftGGHM.DRM.Google;

import android.content.Context;
import com.google.android.vending.licensing.ResponseData;
import com.tapjoy.TJAdUnitConstants;
import i3.f;
import i3.g;
import i3.h;

/* JADX INFO: loaded from: classes5.dex */
public class GDRMPolicy implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static GDRMPolicy f19135b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f19136a;

    public GDRMPolicy(Context context, f fVar) {
        init();
        h hVar = new h(context.getSharedPreferences(getConstString(0), 0), fVar);
        this.f19136a = hVar;
        Integer num = 291;
        setConst(1, String.valueOf(hVar.getString(getConstString(1), num.toString())).hashCode());
        setLongConst(2, Long.parseLong(this.f19136a.getString(getConstString(2), "0")));
        setLongConst(3, Long.parseLong(this.f19136a.getString(getConstString(3), "0")));
        setLongConst(4, Long.parseLong(this.f19136a.getString(getConstString(4), "0")));
        setLongConst(5, Long.parseLong(this.f19136a.getString(getConstString(5), "0")));
        setConst(6, this.f19136a.getString(getConstString(6), "true") != TJAdUnitConstants.String.FALSE ? 1 : 0);
        setLongConst(7, Long.parseLong(this.f19136a.getString(getConstString(7), "0")));
        setLongConst(8, Long.parseLong(this.f19136a.getString(getConstString(8), "0")));
        f19135b = this;
    }

    private static Integer DeConvert(int i10) {
        int iHashCode = String.valueOf(291).hashCode() - i10;
        int iHashCode2 = String.valueOf(561).hashCode() - i10;
        if ((String.valueOf(256).hashCode() - i10) * iHashCode2 != 0) {
            return 291;
        }
        return iHashCode2 * iHashCode != 0 ? 256 : 561;
    }

    public static void UpdatePreferences(String str, String str2, int i10) {
        if (i10 == 1) {
            str2 = DeConvert(Integer.parseInt(str2)).toString();
        } else if (i10 == 6) {
            str2 = Integer.parseInt(str2) == 0 ? TJAdUnitConstants.String.FALSE : "true";
        }
        f19135b.f19136a.putString(str, str2);
        f19135b.f19136a.commit();
    }

    public static void UpdatePreferences2(String str, long j10, int i10) {
        f19135b.f19136a.putString(str, Long.valueOf(j10).toString());
        f19135b.f19136a.commit();
    }

    static void init() {
        initNativeAP(String.valueOf(256).hashCode(), String.valueOf(561).hashCode(), String.valueOf(291).hashCode());
    }

    public static native void initNativeAP(int i10, int i11, int i12);

    @Override // i3.g
    public boolean allowAccess() {
        return nativeAllow(System.currentTimeMillis() / 1000) == 1;
    }

    public native String getConstString(int i10);

    public native String getPrefFile();

    public native int nativeAllow(long j10);

    public native void processServer(int i10, int i11);

    @Override // i3.g
    public void processServerResponse(int i10, ResponseData responseData) {
        setTime(System.currentTimeMillis() / 1000);
        processServer(0, String.valueOf(i10).hashCode());
        processServer(1, String.valueOf(i10).hashCode());
        processServer(2, String.valueOf(i10).hashCode());
    }

    public native void setConst(int i10, int i11);

    public native void setLongConst(int i10, long j10);

    public native void setTime(long j10);
}
