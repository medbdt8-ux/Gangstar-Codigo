package com.google.firebase.analytics.ktx;

import android.os.Bundle;
import androidx.annotation.NonNull;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ParametersBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f28524a = new Bundle();

    @NotNull
    public final Bundle getBundle() {
        return this.f28524a;
    }

    public final void param(@NonNull String key, double d10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f28524a.putDouble(key, d10);
    }

    public final void param(@NonNull String key, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f28524a.putLong(key, j10);
    }

    public final void param(@NonNull String key, @NonNull Bundle value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f28524a.putBundle(key, value);
    }

    public final void param(@NonNull String key, @NonNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f28524a.putString(key, value);
    }

    public final void param(@NonNull String key, @NonNull Bundle[] value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f28524a.putParcelableArray(key, value);
    }
}
