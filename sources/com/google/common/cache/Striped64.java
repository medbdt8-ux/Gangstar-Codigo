package com.google.common.cache;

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
    static final ThreadLocal f26318e = new ThreadLocal();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Random f26319f = new Random();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f26320g = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Unsafe f26321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f26322i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f26323j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile transient b[] f26324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile transient long f26325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile transient int f26326c;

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
        private static final Unsafe f26327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f26328c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile long f26329a;

        static {
            try {
                Unsafe unsafeI = Striped64.i();
                f26327b = unsafeI;
                f26328c = unsafeI.objectFieldOffset(b.class.getDeclaredField("a"));
            } catch (Exception e10) {
                throw new Error(e10);
            }
        }

        b(long j10) {
            this.f26329a = j10;
        }

        final boolean a(long j10, long j11) {
            return f26327b.compareAndSwapLong(this, f26328c, j10, j11);
        }
    }

    static {
        try {
            Unsafe unsafeI = i();
            f26321h = unsafeI;
            f26322i = unsafeI.objectFieldOffset(Striped64.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
            f26323j = unsafeI.objectFieldOffset(Striped64.class.getDeclaredField("c"));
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
        return f26321h.compareAndSwapLong(this, f26322i, j10, j11);
    }

    final boolean g() {
        return f26321h.compareAndSwapInt(this, f26323j, 0, 1);
    }

    abstract long h(long j10, long j11);

    final void j(long j10) {
        b[] bVarArr = this.f26324a;
        this.f26325b = j10;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                if (bVar != null) {
                    bVar.f26329a = j10;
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.Striped64.k(long, int[], boolean):void");
    }
}
