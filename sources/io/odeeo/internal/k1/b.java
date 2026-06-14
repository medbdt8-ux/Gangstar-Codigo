package io.odeeo.internal.k1;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f72782a;

    @NotNull
    public final String getAppKey() {
        String str = this.f72782a;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("AppKey has not been set. Call setAppKey() before using the SDK.");
    }

    public final boolean isSet() {
        return this.f72782a != null;
    }

    public final void setAppKey(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f72782a = value;
    }
}
