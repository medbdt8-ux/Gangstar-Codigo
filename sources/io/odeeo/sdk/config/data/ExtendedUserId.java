package io.odeeo.sdk.config.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ExtendedUserId {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final String f76700id;

    @NotNull
    private final String partner;

    public ExtendedUserId(@NotNull String partner, @NotNull String id2) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(id2, "id");
        this.partner = partner;
        this.f76700id = id2;
    }

    public static /* synthetic */ ExtendedUserId copy$default(ExtendedUserId extendedUserId, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = extendedUserId.partner;
        }
        if ((i10 & 2) != 0) {
            str2 = extendedUserId.f76700id;
        }
        return extendedUserId.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.partner;
    }

    @NotNull
    public final String component2() {
        return this.f76700id;
    }

    @NotNull
    public final ExtendedUserId copy(@NotNull String partner, @NotNull String id2) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(id2, "id");
        return new ExtendedUserId(partner, id2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtendedUserId)) {
            return false;
        }
        ExtendedUserId extendedUserId = (ExtendedUserId) obj;
        return Intrinsics.areEqual(this.partner, extendedUserId.partner) && Intrinsics.areEqual(this.f76700id, extendedUserId.f76700id);
    }

    @NotNull
    public final String getId() {
        return this.f76700id;
    }

    @NotNull
    public final String getPartner() {
        return this.partner;
    }

    public int hashCode() {
        return (this.partner.hashCode() * 31) + this.f76700id.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExtendedUserId(partner=" + this.partner + ", id=" + this.f76700id + ')';
    }
}
