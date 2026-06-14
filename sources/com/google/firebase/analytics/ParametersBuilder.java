package com.google.firebase.analytics;

import android.os.Bundle;
import androidx.annotation.NonNull;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ParametersBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f28484a = new Bundle();

    @NotNull
    public final Bundle getBundle() {
        return this.f28484a;
    }

    public final void param(@NonNull String key, double d10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f28484a.putDouble(key, d10);
    }

    public final void param(@NonNull String key, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f28484a.putLong(key, j10);
    }

    public final void param(@NonNull String key, @NonNull Bundle value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f28484a.putBundle(key, value);
    }

    public final void param(@NonNull String key, @NonNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f28484a.putString(key, value);
    }

    public final void param(@NonNull String key, @NonNull Bundle[] value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f28484a.putParcelableArray(key, value);
    }
}
