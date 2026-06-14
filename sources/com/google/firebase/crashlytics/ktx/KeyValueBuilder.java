package com.google.firebase.crashlytics.ktx;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class KeyValueBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FirebaseCrashlytics f29558a;

    public KeyValueBuilder(@NotNull FirebaseCrashlytics crashlytics) {
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.f29558a = crashlytics;
    }

    public final void key(@NotNull String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f29558a.setCustomKey(key, z10);
    }

    public final void key(@NotNull String key, double d10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f29558a.setCustomKey(key, d10);
    }

    public final void key(@NotNull String key, float f10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f29558a.setCustomKey(key, f10);
    }

    public final void key(@NotNull String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f29558a.setCustomKey(key, i10);
    }

    public final void key(@NotNull String key, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f29558a.setCustomKey(key, j10);
    }

    public final void key(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f29558a.setCustomKey(key, value);
    }
}
