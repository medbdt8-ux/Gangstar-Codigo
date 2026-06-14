package com.apm.insight.runtime;

import androidx.annotation.NonNull;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ICrashCallback> f6611a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ICrashCallback> f6612b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<ICrashCallback> f6613c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ICrashCallback> f6614d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<IOOMCallback> f6615e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.apm.insight.runtime.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6616a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f6616a = iArr;
            try {
                iArr[CrashType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6616a[CrashType.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6616a[CrashType.JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6616a[CrashType.LAUNCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6616a[CrashType.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    final void a(ICrashCallback iCrashCallback, CrashType crashType) {
        int i10 = AnonymousClass1.f6616a[crashType.ordinal()];
        if (i10 == 1) {
            this.f6611a.add(iCrashCallback);
            this.f6612b.add(iCrashCallback);
            this.f6613c.add(iCrashCallback);
            this.f6614d.add(iCrashCallback);
            return;
        }
        if (i10 == 2) {
            this.f6614d.add(iCrashCallback);
            return;
        }
        if (i10 == 3) {
            this.f6612b.add(iCrashCallback);
        } else if (i10 == 4) {
            this.f6611a.add(iCrashCallback);
        } else {
            if (i10 != 5) {
                return;
            }
            this.f6613c.add(iCrashCallback);
        }
    }

    final void b(ICrashCallback iCrashCallback, CrashType crashType) {
        int i10 = AnonymousClass1.f6616a[crashType.ordinal()];
        if (i10 == 1) {
            this.f6611a.remove(iCrashCallback);
            this.f6612b.remove(iCrashCallback);
            this.f6613c.remove(iCrashCallback);
            this.f6614d.remove(iCrashCallback);
            return;
        }
        if (i10 == 2) {
            this.f6614d.remove(iCrashCallback);
            return;
        }
        if (i10 == 3) {
            this.f6612b.remove(iCrashCallback);
        } else if (i10 == 4) {
            this.f6611a.remove(iCrashCallback);
        } else {
            if (i10 != 5) {
                return;
            }
            this.f6613c.remove(iCrashCallback);
        }
    }

    @NonNull
    public final List<ICrashCallback> c() {
        return this.f6612b;
    }

    @NonNull
    public final List<ICrashCallback> d() {
        return this.f6613c;
    }

    @NonNull
    public final List<ICrashCallback> e() {
        return this.f6614d;
    }

    final void a(IOOMCallback iOOMCallback) {
        this.f6615e.add(iOOMCallback);
    }

    final void b(IOOMCallback iOOMCallback) {
        this.f6615e.remove(iOOMCallback);
    }

    @NonNull
    public final List<IOOMCallback> a() {
        return this.f6615e;
    }

    @NonNull
    public final List<ICrashCallback> b() {
        return this.f6611a;
    }
}
