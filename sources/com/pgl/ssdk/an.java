package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes8.dex */
public class an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f52846a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f52847b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f52848c = "api16-access-ttp.tiktokpangle.us";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f52849d = {"api16-access-ttp.tiktokpangle.us", "api16-access-ttp-b.tiktokpangle.us", "api16-access-ttp.tiktokpangle-b.us", "api16-access-ttp-b.tiktokpangle-b.us"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f52850e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f52851f = "";

    public static String a() {
        return f52846a == 1 ? "VA" : "SG";
    }

    public static String b() {
        return f52851f;
    }

    public static void a(int i10) {
        f52846a = i10;
    }

    public static void b(String str) {
        f52851f = str;
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f52847b = str;
    }

    public static void b(Context context) {
        if (TextUtils.isEmpty(f52847b)) {
            au.a("updateIndex");
            int i10 = f52850e;
            if (i10 < Integer.MAX_VALUE) {
                int i11 = i10 + 1;
                f52850e = i11;
                ax.b(context, "domain_index", i11);
                return;
            }
            f52850e = 0;
        }
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f52847b)) {
            return f52847b;
        }
        try {
            if (f52850e == Integer.MIN_VALUE) {
                f52850e = ax.a(context, "domain_index", 0);
            }
            String[] strArr = f52849d;
            return strArr[f52850e % strArr.length];
        } catch (Throwable unused) {
            return f52848c;
        }
    }
}
