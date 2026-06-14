package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f42938a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f42939b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f42940c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f42941d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f42942e;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t0.b();
        }
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f42939b) {
                return;
            }
            f42939b = true;
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                f42938a = externalFilesDir.getAbsolutePath();
            }
            try {
                b(context);
            } catch (Exception unused) {
                b(context);
            }
        } catch (Exception e10) {
            q0.b("SameSDCardTool", e10.getMessage());
        }
    }

    private static void b(Context context) {
        File externalFilesDir;
        if (TextUtils.isEmpty(f42938a) && (externalFilesDir = context.getExternalFilesDir(null)) != null) {
            f42938a = externalFilesDir.getAbsolutePath();
        }
        if (!TextUtils.isEmpty(f42938a)) {
            com.mbridge.msdk.foundation.same.directory.e.a(new com.mbridge.msdk.foundation.same.directory.d(f42938a));
            com.mbridge.msdk.foundation.same.directory.e.b().a();
        }
        b();
    }

    public static int c() {
        return f42941d;
    }

    public static int a() {
        if (System.currentTimeMillis() - f42942e > 1800000) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a());
        }
        return f42940c;
    }

    public static void b() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            long blockSize = statFs.getBlockSize();
            long availableBlocks = statFs.getAvailableBlocks();
            f42941d = Long.valueOf(((((long) statFs.getBlockCount()) * blockSize) / 1000) / 1000).intValue();
            f42940c = Long.valueOf(((availableBlocks * blockSize) / 1000) / 1000).intValue();
            f42942e = System.currentTimeMillis();
        } catch (Exception e10) {
            q0.b("SameSDCardTool", e10.getMessage());
        }
    }
}
