package com.bykv.vk.openvk.qdl.qdl.qdl;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.bytedance.sdk.component.ud.qdl.rq;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class lnr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f11506a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f11507b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f11508c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static rq f11509d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f11510e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f11511f = false;

    public static boolean lnr() {
        return f11508c;
    }

    public static rq mml() {
        if (f11509d == null) {
            rq.qdl qdlVar = new rq.qdl("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            f11509d = qdlVar.qdl(WorkRequest.MIN_BACKOFF_MILLIS, timeUnit).ud(WorkRequest.MIN_BACKOFF_MILLIS, timeUnit).lnr(WorkRequest.MIN_BACKOFF_MILLIS, timeUnit).qdl();
        }
        return f11509d;
    }

    public static int mo() {
        return f11510e;
    }

    public static boolean mzz() {
        return f11511f;
    }

    public static Context qdl() {
        return f11506a;
    }

    public static String ud() {
        if (TextUtils.isEmpty(f11507b)) {
            try {
                File file = new File(qdl().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                f11507b = file.getAbsolutePath();
            } catch (Throwable unused) {
            }
        }
        return f11507b;
    }

    public static void qdl(Context context, String str) {
        f11506a = context;
        f11507b = str;
    }

    public static void qdl(boolean z10) {
        f11508c = z10;
    }

    public static void qdl(rq rqVar) {
        f11509d = rqVar;
    }

    public static void qdl(int i10) {
        f11510e = i10;
    }
}
