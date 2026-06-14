package com.google.firebase.crashlytics.internal.send;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.ForcedSender;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.common.OnDemandCounter;
import com.google.firebase.crashlytics.internal.common.Utils;
import com.google.firebase.crashlytics.internal.settings.Settings;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import y1.d;

/* JADX INFO: loaded from: classes5.dex */
final class ReportQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f29486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f29487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f29488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f29489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f29490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue f29491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ThreadPoolExecutor f29492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y1.b f29493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final OnDemandCounter f29494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f29495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f29496k;

    private final class ReportRunnable implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CrashlyticsReportWithSessionId f29497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TaskCompletionSource f29498b;

        @Override // java.lang.Runnable
        public void run() {
            ReportQueue.this.o(this.f29497a, this.f29498b);
            ReportQueue.this.f29494i.resetDroppedOnDemandExceptions();
            double dG = ReportQueue.this.g();
            Logger.getLogger().d("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dG / 1000.0d)) + " s for report: " + this.f29497a.getSessionId());
            ReportQueue.p(dG);
        }

        private ReportRunnable(CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, TaskCompletionSource taskCompletionSource) {
            this.f29497a = crashlyticsReportWithSessionId;
            this.f29498b = taskCompletionSource;
        }
    }

    ReportQueue(y1.b bVar, Settings settings, OnDemandCounter onDemandCounter) {
        this(settings.f29515f, settings.f29516g, ((long) settings.f29517h) * 1000, bVar, onDemandCounter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double g() {
        return Math.min(3600000.0d, (60000.0d / this.f29486a) * Math.pow(this.f29487b, h()));
    }

    private int h() {
        if (this.f29496k == 0) {
            this.f29496k = n();
        }
        int iN = (int) ((n() - this.f29496k) / this.f29488c);
        int iMin = k() ? Math.min(100, this.f29495j + iN) : Math.max(0, this.f29495j - iN);
        if (this.f29495j != iMin) {
            this.f29495j = iMin;
            this.f29496k = n();
        }
        return iMin;
    }

    private boolean j() {
        return this.f29491f.size() < this.f29490e;
    }

    private boolean k() {
        return this.f29491f.size() == this.f29490e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(CountDownLatch countDownLatch) {
        try {
            ForcedSender.sendBlocking(this.f29493h, Priority.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(TaskCompletionSource taskCompletionSource, boolean z10, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, Exception exc) {
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (z10) {
            flushScheduledReportsIfAble();
        }
        taskCompletionSource.trySetResult(crashlyticsReportWithSessionId);
    }

    private long n() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(final CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, final TaskCompletionSource taskCompletionSource) {
        Logger.getLogger().d("Sending report through Google DataTransport: " + crashlyticsReportWithSessionId.getSessionId());
        final boolean z10 = SystemClock.elapsedRealtime() - this.f29489d < 2000;
        this.f29493h.schedule(Event.ofUrgent(crashlyticsReportWithSessionId.getReport()), new d() { // from class: com.google.firebase.crashlytics.internal.send.c
            @Override // y1.d
            public final void onSchedule(Exception exc) {
                this.f29502a.m(taskCompletionSource, z10, crashlyticsReportWithSessionId, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p(double d10) {
        try {
            Thread.sleep((long) d10);
        } catch (InterruptedException unused) {
        }
    }

    @SuppressLint({"DiscouragedApi", "ThreadPoolCreation"})
    public void flushScheduledReportsIfAble() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: com.google.firebase.crashlytics.internal.send.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f29500a.l(countDownLatch);
            }
        }).start();
        Utils.awaitUninterruptibly(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    TaskCompletionSource i(CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, boolean z10) {
        synchronized (this.f29491f) {
            try {
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                if (!z10) {
                    o(crashlyticsReportWithSessionId, taskCompletionSource);
                    return taskCompletionSource;
                }
                this.f29494i.incrementRecordedOnDemandExceptions();
                if (!j()) {
                    h();
                    Logger.getLogger().d("Dropping report due to queue being full: " + crashlyticsReportWithSessionId.getSessionId());
                    this.f29494i.incrementDroppedOnDemandExceptions();
                    taskCompletionSource.trySetResult(crashlyticsReportWithSessionId);
                    return taskCompletionSource;
                }
                Logger.getLogger().d("Enqueueing report: " + crashlyticsReportWithSessionId.getSessionId());
                Logger.getLogger().d("Queue size: " + this.f29491f.size());
                this.f29492g.execute(new ReportRunnable(crashlyticsReportWithSessionId, taskCompletionSource));
                Logger.getLogger().d("Closing task for report: " + crashlyticsReportWithSessionId.getSessionId());
                taskCompletionSource.trySetResult(crashlyticsReportWithSessionId);
                return taskCompletionSource;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    ReportQueue(double d10, double d11, long j10, y1.b bVar, OnDemandCounter onDemandCounter) {
        this.f29486a = d10;
        this.f29487b = d11;
        this.f29488c = j10;
        this.f29493h = bVar;
        this.f29494i = onDemandCounter;
        this.f29489d = SystemClock.elapsedRealtime();
        int i10 = (int) d10;
        this.f29490e = i10;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i10);
        this.f29491f = arrayBlockingQueue;
        this.f29492g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f29495j = 0;
        this.f29496k = 0L;
    }
}
