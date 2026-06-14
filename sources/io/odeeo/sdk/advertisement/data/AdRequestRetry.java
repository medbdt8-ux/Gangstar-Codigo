package io.odeeo.sdk.advertisement.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AdRequestRetry {
    private final int delay;

    @NotNull
    private final String name;
    private final int retries;

    public AdRequestRetry(int i10, @NotNull String name, int i11) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.delay = i10;
        this.name = name;
        this.retries = i11;
    }

    public static /* synthetic */ AdRequestRetry copy$default(AdRequestRetry adRequestRetry, int i10, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = adRequestRetry.delay;
        }
        if ((i12 & 2) != 0) {
            str = adRequestRetry.name;
        }
        if ((i12 & 4) != 0) {
            i11 = adRequestRetry.retries;
        }
        return adRequestRetry.copy(i10, str, i11);
    }

    public final int component1() {
        return this.delay;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.retries;
    }

    @NotNull
    public final AdRequestRetry copy(int i10, @NotNull String name, int i11) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new AdRequestRetry(i10, name, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdRequestRetry)) {
            return false;
        }
        AdRequestRetry adRequestRetry = (AdRequestRetry) obj;
        return this.delay == adRequestRetry.delay && Intrinsics.areEqual(this.name, adRequestRetry.name) && this.retries == adRequestRetry.retries;
    }

    public final int getDelay() {
        return this.delay;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getRetries() {
        return this.retries;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.delay) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.retries);
    }

    @NotNull
    public String toString() {
        return "AdRequestRetry(delay=" + this.delay + ", name=" + this.name + ", retries=" + this.retries + ')';
    }
}
