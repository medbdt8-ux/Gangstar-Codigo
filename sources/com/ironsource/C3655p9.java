package com.ironsource;

import android.os.Handler;
import com.ironsource.environment.thread.IronSourceThreadManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.p9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3655p9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Handler f38668a;

    /* JADX INFO: renamed from: com.ironsource.p9$a */
    public static final class a extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f38669b;

        a(Runnable runnable) {
            this.f38669b = runnable;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            this.f38669b.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3655p9() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void c(Runnable runnable) {
        AbstractRunnableC3403ae aVar = runnable instanceof AbstractRunnableC3403ae ? (AbstractRunnableC3403ae) runnable : new a(runnable);
        if (Thread.currentThread().getId() == this.f38668a.getLooper().getThread().getId()) {
            aVar.run();
        } else {
            a(this, aVar, 0L, 2, null);
        }
    }

    @NotNull
    public final Handler a() {
        return this.f38668a;
    }

    public final void b(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        c(runnable);
    }

    public C3655p9(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f38668a = handler;
    }

    public static /* synthetic */ void a(C3655p9 c3655p9, AbstractRunnableC3403ae abstractRunnableC3403ae, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        c3655p9.a(abstractRunnableC3403ae, j10);
    }

    public /* synthetic */ C3655p9(Handler handler, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? new Handler(IronSourceThreadManager.INSTANCE.getSharedManagersThread().getLooper()) : handler);
    }

    public final void a(@NotNull AbstractRunnableC3403ae task, long j10) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.f38668a.postDelayed(task, j10);
    }

    public final void a(@NotNull AbstractRunnableC3403ae task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.f38668a.removeCallbacks(task);
    }

    public final void a(@NotNull Runnable callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        c(callback);
    }
}
