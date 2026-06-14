package com.helpshift.util;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class AssetsUtil {
    /* JADX WARN: Removed duplicated region for block: B:39:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String readAssetFileContents(android.content.Context r3, java.lang.String r4) {
        /*
            java.lang.String r0 = ""
            if (r3 != 0) goto L5
            return r0
        L5:
            android.content.res.AssetManager r3 = r3.getAssets()     // Catch: java.lang.Exception -> L35
            java.io.InputStream r3 = r3.open(r4)     // Catch: java.lang.Exception -> L35
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L38
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L38
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L38
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L38
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L26
            r1.<init>()     // Catch: java.lang.Throwable -> L26
        L1c:
            java.lang.String r2 = r4.readLine()     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L28
            r1.append(r2)     // Catch: java.lang.Throwable -> L26
            goto L1c
        L26:
            r1 = move-exception
            goto L3a
        L28:
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L26
            r4.close()     // Catch: java.lang.Throwable -> L38
            if (r3 == 0) goto L37
            r3.close()     // Catch: java.lang.Exception -> L35
            goto L37
        L35:
            r3 = move-exception
            goto L4e
        L37:
            return r1
        L38:
            r4 = move-exception
            goto L43
        L3a:
            r4.close()     // Catch: java.lang.Throwable -> L3e
            goto L42
        L3e:
            r4 = move-exception
            r1.addSuppressed(r4)     // Catch: java.lang.Throwable -> L38
        L42:
            throw r1     // Catch: java.lang.Throwable -> L38
        L43:
            if (r3 == 0) goto L4d
            r3.close()     // Catch: java.lang.Throwable -> L49
            goto L4d
        L49:
            r3 = move-exception
            r4.addSuppressed(r3)     // Catch: java.lang.Exception -> L35
        L4d:
            throw r4     // Catch: java.lang.Exception -> L35
        L4e:
            java.lang.String r4 = "astsUtl"
            java.lang.String r1 = "Error in reading the file contents"
            android.util.Log.e(r4, r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.helpshift.util.AssetsUtil.readAssetFileContents(android.content.Context, java.lang.String):java.lang.String");
    }

    @Nullable
    public static boolean resourceExists(Context context, int i10) {
        if (context == null || i10 == 0) {
            return false;
        }
        try {
            return context.getResources().getResourceName(i10) != null;
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }
}
