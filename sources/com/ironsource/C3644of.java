package com.ironsource;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.of, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3644of {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3644of f38593a = new C3644of();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final kotlin.f f38594b = kotlin.g.lazy(a.f38595a);

    /* JADX INFO: renamed from: com.ironsource.of$a */
    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f38595a = new a();

        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3421be invoke() {
            return new C3421be(16, null, null, 6, null);
        }
    }

    private C3644of() {
    }

    public final void a(@NotNull Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        a(this, action, 0L, 2, null);
    }

    private final C3421be a() {
        return (C3421be) f38594b.getValue();
    }

    public static /* synthetic */ void a(C3644of c3644of, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        c3644of.a(runnable, j10);
    }

    public final void a(@NotNull Runnable action, long j10) {
        Intrinsics.checkNotNullParameter(action, "action");
        a().schedule(action, j10, TimeUnit.MILLISECONDS);
    }
}
