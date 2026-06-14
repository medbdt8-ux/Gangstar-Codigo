package com.bytedance.adsdk.ud;

import android.content.Context;
import android.os.Trace;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class mzz {
    private static volatile com.bytedance.adsdk.ud.mml.wd fs = null;
    private static int jpc = 0;
    private static boolean lnr = true;
    private static boolean mml = true;
    private static long[] mo = null;
    private static String[] mzz = null;
    public static boolean qdl = false;
    private static volatile com.bytedance.adsdk.ud.mml.jpc rq = null;
    private static com.bytedance.adsdk.ud.mml.mzz to = null;
    private static com.bytedance.adsdk.ud.mml.mo tvp = null;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private static boolean f11728ud = false;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private static int f11729wd;

    public static void qdl(String str) {
        if (f11728ud) {
            int i10 = f11729wd;
            if (i10 == 20) {
                jpc++;
                return;
            }
            mzz[i10] = str;
            mo[i10] = System.nanoTime();
            Trace.beginSection(str);
            f11729wd++;
        }
    }

    public static float ud(String str) {
        int i10 = jpc;
        if (i10 > 0) {
            jpc = i10 - 1;
            return 0.0f;
        }
        if (!f11728ud) {
            return 0.0f;
        }
        int i11 = f11729wd - 1;
        f11729wd = i11;
        if (i11 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(mzz[i11])) {
            Trace.endSection();
            return (System.nanoTime() - mo[f11729wd]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + mzz[f11729wd] + ".");
    }

    public static com.bytedance.adsdk.ud.mml.jpc qdl(Context context) {
        com.bytedance.adsdk.ud.mml.jpc jpcVar;
        com.bytedance.adsdk.ud.mml.jpc jpcVar2 = rq;
        if (jpcVar2 != null) {
            return jpcVar2;
        }
        synchronized (com.bytedance.adsdk.ud.mml.jpc.class) {
            try {
                jpcVar = rq;
                if (jpcVar == null) {
                    com.bytedance.adsdk.ud.mml.wd wdVarUd = ud(context);
                    com.bytedance.adsdk.ud.mml.mo udVar = tvp;
                    if (udVar == null) {
                        udVar = new com.bytedance.adsdk.ud.mml.ud();
                    }
                    jpcVar = new com.bytedance.adsdk.ud.mml.jpc(wdVarUd, udVar);
                    rq = jpcVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jpcVar;
    }

    public static com.bytedance.adsdk.ud.mml.wd ud(Context context) {
        com.bytedance.adsdk.ud.mml.wd wdVar;
        if (!lnr) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        com.bytedance.adsdk.ud.mml.wd wdVar2 = fs;
        if (wdVar2 != null) {
            return wdVar2;
        }
        synchronized (com.bytedance.adsdk.ud.mml.wd.class) {
            try {
                wdVar = fs;
                if (wdVar == null) {
                    com.bytedance.adsdk.ud.mml.mzz mzzVar = to;
                    if (mzzVar == null) {
                        mzzVar = new com.bytedance.adsdk.ud.mml.mzz() { // from class: com.bytedance.adsdk.ud.mzz.1
                            @Override // com.bytedance.adsdk.ud.mml.mzz
                            public File qdl() {
                                return new File(applicationContext.getCacheDir(), "lottie_network_cache");
                            }
                        };
                    }
                    wdVar = new com.bytedance.adsdk.ud.mml.wd(mzzVar);
                    fs = wdVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return wdVar;
    }

    public static boolean qdl() {
        return mml;
    }
}
