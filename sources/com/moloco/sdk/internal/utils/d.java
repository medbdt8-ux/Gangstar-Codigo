package com.moloco.sdk.internal.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class d implements CoroutineContext.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mutex f49564a;

    public d(@NotNull Mutex mutex) {
        Intrinsics.checkNotNullParameter(mutex, "mutex");
        this.f49564a = mutex;
    }

    @NotNull
    public final Mutex a() {
        return this.f49564a;
    }

    @NotNull
    public final Mutex b() {
        return this.f49564a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.areEqual(this.f49564a, ((d) obj).f49564a);
    }

    public int hashCode() {
        return this.f49564a.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReentrantMutexContextKey(mutex=" + this.f49564a + ')';
    }

    @NotNull
    public final d a(@NotNull Mutex mutex) {
        Intrinsics.checkNotNullParameter(mutex, "mutex");
        return new d(mutex);
    }

    public static /* synthetic */ d a(d dVar, Mutex mutex, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mutex = dVar.f49564a;
        }
        return dVar.a(mutex);
    }
}
