package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.lang.Thread;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f28372a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f28373b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f28374c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f28375d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ThreadFactory f28376e = null;

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThreadFactory f28377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f28378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AtomicLong f28379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Boolean f28380d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Integer f28381e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f28382f;

        a(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool, Integer num, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f28377a = threadFactory;
            this.f28378b = str;
            this.f28379c = atomicLong;
            this.f28380d = bool;
            this.f28381e = num;
            this.f28382f = uncaughtExceptionHandler;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f28377a.newThread(runnable);
            Objects.requireNonNull(threadNewThread);
            String str = this.f28378b;
            if (str != null) {
                AtomicLong atomicLong = this.f28379c;
                Objects.requireNonNull(atomicLong);
                threadNewThread.setName(b1.c(str, Long.valueOf(atomicLong.getAndIncrement())));
            }
            Boolean bool = this.f28380d;
            if (bool != null) {
                threadNewThread.setDaemon(bool.booleanValue());
            }
            Integer num = this.f28381e;
            if (num != null) {
                threadNewThread.setPriority(num.intValue());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f28382f;
            if (uncaughtExceptionHandler != null) {
                threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return threadNewThread;
        }
    }

    private static ThreadFactory b(b1 b1Var) {
        String str = b1Var.f28372a;
        Boolean bool = b1Var.f28373b;
        Integer num = b1Var.f28374c;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = b1Var.f28375d;
        ThreadFactory threadFactoryDefaultThreadFactory = b1Var.f28376e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        return new a(threadFactoryDefaultThreadFactory, str, str != null ? new AtomicLong(0L) : null, bool, num, uncaughtExceptionHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    public ThreadFactory build() {
        return b(this);
    }

    public b1 setDaemon(boolean z10) {
        this.f28373b = Boolean.valueOf(z10);
        return this;
    }

    public b1 setNameFormat(String str) {
        c(str, 0);
        this.f28372a = str;
        return this;
    }

    public b1 setPriority(int i10) {
        Preconditions.checkArgument(i10 >= 1, "Thread priority (%s) must be >= %s", i10, 1);
        Preconditions.checkArgument(i10 <= 10, "Thread priority (%s) must be <= %s", i10, 10);
        this.f28374c = Integer.valueOf(i10);
        return this;
    }

    public b1 setThreadFactory(ThreadFactory threadFactory) {
        this.f28376e = (ThreadFactory) Preconditions.checkNotNull(threadFactory);
        return this;
    }

    public b1 setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f28375d = (Thread.UncaughtExceptionHandler) Preconditions.checkNotNull(uncaughtExceptionHandler);
        return this;
    }
}
