package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import com.ironsource.InterfaceC3610mf;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class T6 implements InterfaceC3610mf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final a f35809a;

    public interface a {

        /* JADX INFO: renamed from: com.ironsource.T6$a$a, reason: collision with other inner class name */
        public interface InterfaceC0424a {
            void cancel();
        }

        @NotNull
        InterfaceC0424a a(@NotNull Runnable runnable, long j10);
    }

    public static final class b extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f35810b;

        b(Runnable runnable) {
            this.f35810b = runnable;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            this.f35810b.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T6() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.ironsource.InterfaceC3610mf
    @NotNull
    public InterfaceC3610mf.a a(@NotNull Runnable task, long j10) {
        Intrinsics.checkNotNullParameter(task, "task");
        return new InterfaceC3610mf.a(this.f35809a.a(a(task), Duration.m8709getInWholeMillisecondsimpl(j10)));
    }

    public T6(@NotNull a handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f35809a = handler;
    }

    public /* synthetic */ T6(a aVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? U6.a(new Handler(Looper.getMainLooper())) : aVar);
    }

    @Override // com.ironsource.InterfaceC3610mf
    @NotNull
    public InterfaceC3610mf.a a(@NotNull InterfaceC3610mf.b task, long j10) {
        Intrinsics.checkNotNullParameter(task, "task");
        return a(task.a(), j10);
    }

    private final AbstractRunnableC3403ae a(Runnable runnable) {
        return runnable instanceof AbstractRunnableC3403ae ? (AbstractRunnableC3403ae) runnable : new b(runnable);
    }
}
