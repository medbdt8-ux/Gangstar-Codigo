package app.cash.zipline.internal;

import app.cash.zipline.internal.bridge.ThrowablesKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class CoroutineEventLoop {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineDispatcher f4686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f4687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final GuestService f4688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f4689d;

    /* JADX INFO: Access modifiers changed from: private */
    final class DelayedJob implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4692c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Job f4693e;

        public DelayedJob(int i10, int i11) {
            this.f4690a = i10;
            this.f4691b = i11;
        }

        public final void cancel() {
            this.f4692c = true;
            Job job = this.f4693e;
            if (job != null) {
                job.cancel(ThrowablesKt.getTheOnlyCancellationException());
            }
        }

        public final boolean getCanceled() {
            return this.f4692c;
        }

        public final int getDelayMillis() {
            return this.f4691b;
        }

        @Nullable
        public final Job getJob() {
            return this.f4693e;
        }

        public final int getTimeoutId() {
            return this.f4690a;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4692c) {
                return;
            }
            this.f4693e = BuildersKt__Builders_commonKt.launch$default(CoroutineEventLoop.this.f4687b, null, CoroutineStart.f78398e, new CoroutineEventLoop$DelayedJob$run$1(this, CoroutineEventLoop.this, null), 1, null);
        }

        public final void setCanceled(boolean z10) {
            this.f4692c = z10;
        }

        public final void setJob(@Nullable Job job) {
            this.f4693e = job;
        }
    }

    public CoroutineEventLoop(@NotNull CoroutineDispatcher dispatcher, @NotNull s scope, @NotNull GuestService guestService) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(guestService, "guestService");
        this.f4686a = dispatcher;
        this.f4687b = scope;
        this.f4688c = guestService;
        this.f4689d = new LinkedHashMap();
    }

    public final void clearTimeout(int i10) {
        DelayedJob delayedJob = (DelayedJob) this.f4689d.remove(Integer.valueOf(i10));
        if (delayedJob != null) {
            delayedJob.cancel();
        }
    }

    public final void setTimeout(int i10, int i11) {
        DelayedJob delayedJob = new DelayedJob(i10, i11);
        this.f4689d.put(Integer.valueOf(i10), delayedJob);
        this.f4686a.mo8874dispatch(this.f4687b.getCoroutineContext(), delayedJob);
    }
}
