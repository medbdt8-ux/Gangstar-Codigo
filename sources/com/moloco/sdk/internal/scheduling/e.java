package com.moloco.sdk.internal.scheduling;

import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f49001a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f49002b = CoroutineScopeKt.CoroutineScope(b.a().getIo());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f49003c = CoroutineScopeKt.CoroutineScope(b.a().getDefault());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f49004d = 8;

    @NotNull
    public final s a() {
        return f49003c;
    }

    @NotNull
    public final s b() {
        return f49002b;
    }
}
