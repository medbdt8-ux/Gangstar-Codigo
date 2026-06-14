package com.ironsource;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3421be extends ScheduledThreadPoolExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final oc.l f36799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final oc.l f36800b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.ironsource.be$a */
    public static final class a extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f36801a = new a();

        a() {
            super(1);
        }

        public final void a(@Nullable Throwable th) {
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.ironsource.be$b */
    public static final class b extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f36802a = new b();

        b() {
            super(1);
        }

        public final void a(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return kotlin.m.f77947a;
        }
    }

    public C3421be() {
        this(0, null, null, 7, null);
    }

    private final String a(String str) {
        return C3421be.class.getName() + " RuntimeException caught: " + str;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(@Nullable Runnable runnable, @Nullable Throwable th) {
        super.afterExecute(runnable, th);
        if (th != null) {
            this.f36800b.invoke(a(th.toString()));
            this.f36799a.invoke(th);
            return;
        }
        if ((runnable instanceof Future) && ((Future) runnable).isDone()) {
            try {
                ((Future) runnable).get();
            } catch (InterruptedException e10) {
                C3633o4.d().a(e10);
                this.f36800b.invoke(a(e10.toString()));
                Thread.currentThread().interrupt();
            } catch (CancellationException e11) {
                C3633o4.d().a(e11);
                this.f36800b.invoke(a(e11.toString()));
                this.f36799a.invoke(e11);
            } catch (ExecutionException e12) {
                C3633o4.d().a(e12);
                this.f36800b.invoke(a(e12.toString()));
                this.f36799a.invoke(e12.getCause());
            }
        }
    }

    public /* synthetic */ C3421be(int i10, oc.l lVar, oc.l lVar2, int i11, kotlin.jvm.internal.l lVar3) {
        this((i11 & 1) != 0 ? C3438ce.f36869a : i10, (i11 & 2) != 0 ? a.f36801a : lVar, (i11 & 4) != 0 ? b.f36802a : lVar2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3421be(int i10, @NotNull oc.l report, @NotNull oc.l log) {
        super(i10, new ThreadFactoryC3485fa());
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(log, "log");
        this.f36799a = report;
        this.f36800b = log;
    }
}
