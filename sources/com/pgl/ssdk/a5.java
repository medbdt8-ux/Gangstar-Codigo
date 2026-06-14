package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes8.dex */
public class a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f52788a = 504;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f52789b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f52790c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f52791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f52792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Context f52793f;

    public static void a(Context context, String str) {
        if (f52793f == null) {
            f52793f = context;
        }
        int i10 = f52788a;
        if (i10 == 102 || i10 == 202 || i10 == 200) {
            return;
        }
        f52792e = System.currentTimeMillis();
        f52791d = false;
        f52789b = str;
        f52788a = 102;
        ar.b(new ao(context, 301, null));
    }

    public static void b() {
        Context context = f52793f;
        if (context != null) {
            ar.b(new ao(context, 301, null));
            f52788a = 102;
            com.pgl.ssdk.ces.b bVarE = com.pgl.ssdk.ces.b.e();
            if (bVarE != null) {
                bVarE.a("");
            }
        }
    }

    public static synchronized String a() {
        try {
            if (TextUtils.isEmpty(f52790c)) {
                f52790c = (String) com.pgl.ssdk.ces.a.meta(303, f52793f, null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f52790c;
    }

    public static synchronized Object a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return com.pgl.ssdk.ces.a.meta(302, f52793f, bArr);
    }
}
