package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class S7 implements Kf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f35747c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final S9 f35749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final S9 f35750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final S9 f35751g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final S7 f35745a = new S7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final Handler f35746b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final kotlin.f f35748d = kotlin.g.lazy(a.f35752a);

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35752a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3421be invoke() {
            return new C3421be(0, null, null, 7, null);
        }
    }

    static {
        S9 s92 = new S9("isadplayer-background");
        s92.start();
        s92.a();
        f35749e = s92;
        S9 s93 = new S9("isadplayer-publisher-callbacks");
        s93.start();
        s93.a();
        f35750f = s93;
        S9 s94 = new S9("isadplayer-release");
        s94.start();
        s94.a();
        f35751g = s94;
    }

    private S7() {
    }

    private final boolean f(Runnable runnable) {
        return f35747c && b().getQueue().contains(runnable);
    }

    public final void a(boolean z10) {
        f35747c = z10;
    }

    public final void b(@NotNull Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        a(this, action, 0L, 2, (Object) null);
    }

    public final void c(@NotNull Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        b(this, action, 0L, 2, null);
    }

    public final void d(@NotNull Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        c(this, action, 0L, 2, null);
    }

    public final void e(@NotNull Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (f(action)) {
            b().remove(action);
        } else {
            f35751g.b(action);
        }
    }

    private final C3421be b() {
        return (C3421be) f35748d.getValue();
    }

    public static /* synthetic */ void c(S7 s72, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        s72.d(runnable, j10);
    }

    @Override // com.ironsource.Kf
    public void a(@NotNull Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        c(this, action, 0L, 2, null);
    }

    public final boolean d() {
        return f35747c;
    }

    public static /* synthetic */ void a(S7 s72, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        s72.b(runnable, j10);
    }

    public final void b(@NotNull Runnable action, long j10) {
        Intrinsics.checkNotNullParameter(action, "action");
        f35749e.a(action, j10);
    }

    public final void c(@NotNull Runnable action, long j10) {
        Intrinsics.checkNotNullParameter(action, "action");
        f35750f.a(action, j10);
    }

    public final void d(@NotNull Runnable action, long j10) {
        Intrinsics.checkNotNullParameter(action, "action");
        f35746b.postDelayed(action, j10);
    }

    public static /* synthetic */ void b(S7 s72, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        s72.c(runnable, j10);
    }

    @Override // com.ironsource.Kf
    public void a(@NotNull Runnable action, long j10) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (f35747c) {
            b().schedule(action, j10, TimeUnit.MILLISECONDS);
        } else {
            f35751g.a(action, j10);
        }
    }

    @NotNull
    public final ThreadPoolExecutor c() {
        return b();
    }

    @Nullable
    public final Looper a() {
        return f35749e.getLooper();
    }
}
