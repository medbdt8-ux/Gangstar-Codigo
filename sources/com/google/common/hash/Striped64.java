package com.google.common.hash;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes6.dex */
abstract class Striped64 extends Number {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final ThreadLocal f27688e = new ThreadLocal();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Random f27689f = new Random();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f27690g = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Unsafe f27691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f27692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f27693j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile transient b[] f27694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile transient long f27695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile transient int f27696c;

    class a implements PrivilegedExceptionAction {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }
    }

    static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Unsafe f27697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f27698c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile long f27699a;

        static {
            try {
                Unsafe unsafeI = Striped64.i();
                f27697b = unsafeI;
                f27698c = unsafeI.objectFieldOffset(b.class.getDeclaredField("a"));
            } catch (Exception e10) {
                throw new Error(e10);
            }
        }

        b(long j10) {
            this.f27699a = j10;
        }

        final boolean a(long j10, long j11) {
            return f27697b.compareAndSwapLong(this, f27698c, j10, j11);
        }
    }

    static {
        try {
            Unsafe unsafeI = i();
            f27691h = unsafeI;
            f27692i = unsafeI.objectFieldOffset(Striped64.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
            f27693j = unsafeI.objectFieldOffset(Striped64.class.getDeclaredField("c"));
        } catch (Exception e10) {
            throw new Error(e10);
        }
    }

    Striped64() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Unsafe i() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new a());
        }
    }

    final boolean e(long j10, long j11) {
        return f27691h.compareAndSwapLong(this, f27692i, j10, j11);
    }

    final boolean g() {
        return f27691h.compareAndSwapInt(this, f27693j, 0, 1);
    }

    abstract long h(long j10, long j11);

    final void j(long j10) {
        b[] bVarArr = this.f27694a;
        this.f27695b = j10;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                if (bVar != null) {
                    bVar.f27699a = j10;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void k(long r17, int[] r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.hash.Striped64.k(long, int[], boolean):void");
    }
}
