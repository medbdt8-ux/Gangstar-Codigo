package com.google.firebase.crashlytics.internal.concurrency;

import android.os.Looper;
import com.google.firebase.crashlytics.internal.Logger;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class CrashlyticsWorkers {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f28943e = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f28944f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CrashlyticsWorker f28945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CrashlyticsWorker f28946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CrashlyticsWorker f28947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CrashlyticsWorker f28948d;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private final void a(oc.a aVar, oc.a aVar2) {
            if (((Boolean) aVar.invoke()).booleanValue()) {
                return;
            }
            Logger.getLogger().d((String) aVar2.invoke());
            getEnforcement();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b() {
            return Thread.currentThread().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c() {
            String threadName = b();
            Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
            return j.contains$default((CharSequence) threadName, (CharSequence) "Firebase Background Thread #", false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d() {
            String threadName = b();
            Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
            return j.contains$default((CharSequence) threadName, (CharSequence) "Firebase Blocking Thread #", false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean e() {
            return !Looper.getMainLooper().isCurrentThread();
        }

        public static /* synthetic */ void getEnforcement$annotations() {
        }

        public final void checkBackgroundThread() {
            a(new CrashlyticsWorkers$Companion$checkBackgroundThread$1(this), new oc.a() { // from class: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$checkBackgroundThread$2
                @Override // oc.a
                @NotNull
                public final String invoke() {
                    return "Must be called on a background thread, was called on " + CrashlyticsWorkers.f28943e.b() + '.';
                }
            });
        }

        public final void checkBlockingThread() {
            a(new CrashlyticsWorkers$Companion$checkBlockingThread$1(this), new oc.a() { // from class: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$checkBlockingThread$2
                @Override // oc.a
                @NotNull
                public final String invoke() {
                    return "Must be called on a blocking thread, was called on " + CrashlyticsWorkers.f28943e.b() + '.';
                }
            });
        }

        public final void checkNotMainThread() {
            a(new CrashlyticsWorkers$Companion$checkNotMainThread$1(this), new oc.a() { // from class: com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers$Companion$checkNotMainThread$2
                @Override // oc.a
                @NotNull
                public final String invoke() {
                    return "Must not be called on a main thread, was called on " + CrashlyticsWorkers.f28943e.b() + '.';
                }
            });
        }

        public final boolean getEnforcement() {
            return CrashlyticsWorkers.f28944f;
        }

        public final void setEnforcement(boolean z10) {
            CrashlyticsWorkers.f28944f = z10;
        }

        private Companion() {
        }
    }

    public CrashlyticsWorkers(@NotNull ExecutorService backgroundExecutorService, @NotNull ExecutorService blockingExecutorService) {
        Intrinsics.checkNotNullParameter(backgroundExecutorService, "backgroundExecutorService");
        Intrinsics.checkNotNullParameter(blockingExecutorService, "blockingExecutorService");
        this.f28945a = new CrashlyticsWorker(backgroundExecutorService);
        this.f28946b = new CrashlyticsWorker(backgroundExecutorService);
        this.f28947c = new CrashlyticsWorker(backgroundExecutorService);
        this.f28948d = new CrashlyticsWorker(blockingExecutorService);
    }

    public static final void checkBackgroundThread() {
        f28943e.checkBackgroundThread();
    }

    public static final void checkBlockingThread() {
        f28943e.checkBlockingThread();
    }

    public static final void checkNotMainThread() {
        f28943e.checkNotMainThread();
    }

    public static final boolean getEnforcement() {
        return f28943e.getEnforcement();
    }

    public static final void setEnforcement(boolean z10) {
        f28943e.setEnforcement(z10);
    }
}
