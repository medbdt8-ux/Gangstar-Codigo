package io.didomi.sdk;

import io.didomi.sdk.functionalinterfaces.DidomiVendorStatusListener;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class yl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f68545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private Boolean f68546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final DidomiVendorStatusListener f68547c;

    public yl(@NotNull String id2, @Nullable Boolean bool, @NotNull DidomiVendorStatusListener listener) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f68545a = id2;
        this.f68546b = bool;
        this.f68547c = listener;
    }

    @Nullable
    public final Boolean a() {
        return this.f68546b;
    }

    @NotNull
    public final String b() {
        return this.f68545a;
    }

    @NotNull
    public final DidomiVendorStatusListener c() {
        return this.f68547c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yl)) {
            return false;
        }
        yl ylVar = (yl) obj;
        return Intrinsics.areEqual(this.f68545a, ylVar.f68545a) && Intrinsics.areEqual(this.f68546b, ylVar.f68546b) && Intrinsics.areEqual(this.f68547c, ylVar.f68547c);
    }

    public int hashCode() {
        int iHashCode = this.f68545a.hashCode() * 31;
        Boolean bool = this.f68546b;
        return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.f68547c.hashCode();
    }

    @NotNull
    public String toString() {
        return "VendorStatusListener(id=" + this.f68545a + ", enabled=" + this.f68546b + ", listener=" + this.f68547c + ")";
    }

    public final void a(@Nullable Boolean bool) {
        this.f68546b = bool;
    }
}
