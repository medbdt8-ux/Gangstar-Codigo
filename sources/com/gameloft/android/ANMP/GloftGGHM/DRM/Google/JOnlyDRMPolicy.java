package com.gameloft.android.ANMP.GloftGGHM.DRM.Google;

import android.content.Context;
import com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller;
import com.google.android.vending.licensing.ResponseData;
import com.tapjoy.TJAdUnitConstants;
import i3.f;
import i3.g;
import i3.h;

/* JADX INFO: loaded from: classes5.dex */
public class JOnlyDRMPolicy implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static JOnlyDRMPolicy f19137b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f19138c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f19139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f19140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f19141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static long f19142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f19143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static long f19144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static long f19145j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static long f19146k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f19147l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static int f19148m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f19149n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f19150a;

    public JOnlyDRMPolicy(Context context, f fVar) {
        init();
        this.f19150a = new h(context.getSharedPreferences("JOnlyDRMPolicy", 0), fVar);
        Integer num = 291;
        f19139d = String.valueOf(r0.getString("lastResponse", num.toString())).hashCode();
        f19140e = Long.parseLong(this.f19150a.getString("validityTimestamp", "0"));
        f19141f = Long.parseLong(this.f19150a.getString("retryUntil", "0"));
        f19142g = Long.parseLong(this.f19150a.getString("maxRetries", "0"));
        f19143h = Long.parseLong(this.f19150a.getString("retryCount", "0"));
        f19144i = this.f19150a.getString("RunFirst", "true") != TJAdUnitConstants.String.FALSE ? 1 : 0;
        f19145j = Long.parseLong(this.f19150a.getString("gdrm_r_time", "0"));
        f19146k = Long.parseLong(this.f19150a.getString("gdrm_l_time", "0"));
        f19137b = this;
    }

    private static Integer DeConvert(int i10) {
        int iHashCode = String.valueOf(291).hashCode() - i10;
        int iHashCode2 = String.valueOf(561).hashCode() - i10;
        if ((String.valueOf(256).hashCode() - i10) * iHashCode2 != 0) {
            return 291;
        }
        return iHashCode2 * iHashCode != 0 ? 256 : 561;
    }

    public static void UpdatePreferences(String str, long j10, int i10) {
        if (i10 == 1) {
            f19137b.f19150a.putString(str, DeConvert((int) j10).toString());
            f19137b.f19150a.commit();
        } else if (i10 == 6) {
            f19137b.f19150a.putString(str, j10 == 0 ? TJAdUnitConstants.String.FALSE : "true");
            f19137b.f19150a.commit();
        } else {
            f19137b.f19150a.putString(str, Long.valueOf(j10).toString());
            f19137b.f19150a.commit();
        }
    }

    private void a(int i10, int i11) {
        if (i10 == 0) {
            i10 = f19148m;
        }
        if (i10 == 1) {
            i10 = f19147l;
        }
        if (i10 == 2) {
            i10 = f19149n;
        }
        if (i10 == i11) {
            int i12 = f19148m;
            if (i11 == i12) {
                f19139d = i12;
                f19140e = 0L;
                f19141f = 0L;
                f19142g = 0L;
                f19143h = 0L;
                updatePrefs();
                return;
            }
            int i13 = f19147l;
            if (i11 != i13) {
                int i14 = f19149n;
                if (i11 == i14) {
                    long j10 = i14;
                    f19139d = j10;
                    UpdatePreferences("lastResponse", j10, 1);
                    return;
                }
                return;
            }
            f19139d = i13;
            long j11 = f19145j;
            f19140e = GameInstaller.GOOGLE_GRACE_PERIOD + j11;
            f19141f = j11 + 1468800;
            f19142g = 10L;
            f19143h = 0L;
            updatePrefs();
        }
    }

    private void b(long j10) {
        if (f19145j == 0) {
            f19145j = j10;
            f19146k = j10;
        }
        long j11 = f19146k;
        if (j10 <= j11) {
            f19146k = j10;
        } else {
            f19145j += j10 - j11;
            f19146k = j10;
        }
        UpdatePreferences("gdrm_r_time", f19145j, 4);
        UpdatePreferences("gdrm_l_time", f19146k, 8);
    }

    static void init() {
        f19147l = String.valueOf(256).hashCode();
        f19148m = String.valueOf(561).hashCode();
        f19149n = String.valueOf(291).hashCode();
    }

    private static void updatePrefs() {
        UpdatePreferences("lastResponse", f19139d, 1);
        UpdatePreferences("validityTimestamp", f19140e, 8);
        UpdatePreferences("retryUntil", f19141f, 4);
        UpdatePreferences("maxRetries", f19142g, 7);
        UpdatePreferences("retryCount", f19143h, 9);
        UpdatePreferences("RunFirst", f19144i, 6);
        UpdatePreferences("gdrm_r_time", f19145j, 0);
        UpdatePreferences("gdrm_l_time", f19146k, 4);
    }

    @Override // i3.g
    public boolean allowAccess() {
        f19138c = true;
        b(System.currentTimeMillis() / 1000);
        long j10 = f19139d;
        int i10 = f19147l;
        if (j10 == i10 && f19145j <= f19140e) {
            f19144i = 0L;
            UpdatePreferences("RunFirst", 0L, 6);
            return true;
        }
        int i11 = f19149n;
        if ((j10 != i11 && j10 != i10) || f19145j > f19141f || f19143h >= f19142g) {
            if (j10 != i11) {
                return false;
            }
            f19138c = true;
            return false;
        }
        f19144i = 0L;
        UpdatePreferences("RunFirst", 0L, 6);
        long j11 = f19143h + 1;
        f19143h = j11;
        UpdatePreferences("retryCount", j11, 9);
        return true;
    }

    @Override // i3.g
    public void processServerResponse(int i10, ResponseData responseData) {
        b(System.currentTimeMillis() / 1000);
        a(0, String.valueOf(i10).hashCode());
        a(1, String.valueOf(i10).hashCode());
        a(2, String.valueOf(i10).hashCode());
    }
}
