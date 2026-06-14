package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* JADX INFO: loaded from: classes4.dex */
public class ekw implements Thread.UncaughtExceptionHandler {
    public static volatile boolean qdl;
    private String lnr;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f13447ud = Thread.getDefaultUncaughtExceptionHandler();

    private ekw() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        ud();
    }

    private void lnr() {
        try {
            com.bytedance.sdk.openadsdk.component.wd.qdl.qdl(com.bytedance.sdk.openadsdk.core.yt.qdl());
        } catch (Throwable unused) {
        }
        try {
            com.bytedance.sdk.openadsdk.component.reward.exu.qdl(com.bytedance.sdk.openadsdk.core.yt.qdl()).qdl();
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.component.reward.mzz.qdl(com.bytedance.sdk.openadsdk.core.yt.qdl()).qdl();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.settings.rq.lnr().qdl();
        } catch (Throwable unused4) {
        }
        try {
            com.bytedance.sdk.component.adexpress.qdl.ud.ud.ud();
        } catch (Throwable unused5) {
        }
    }

    public static ekw qdl() {
        return new ekw();
    }

    private void ud() {
        Context contextQdl = com.bytedance.sdk.openadsdk.core.yt.qdl();
        if (contextQdl == null) {
            return;
        }
        try {
            File file = new File(contextQdl.getFilesDir(), "TTCache");
            file.mkdirs();
            this.lnr = file.getPath();
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        qdl = true;
        com.bytedance.sdk.component.jpc.tvp.sCrashHappened = true;
        com.bytedance.sdk.component.jpc.lnr.mml.lnr = true;
        boolean zContains = false;
        com.bytedance.sdk.component.jpc.mo.qdl(false);
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            if (string != null) {
                zContains = string.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (zContains) {
            qdl(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f13447ud;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void qdl(java.lang.Thread r12, java.lang.Throwable r13) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.ekw.qdl(java.lang.Thread, java.lang.Throwable):void");
    }
}
