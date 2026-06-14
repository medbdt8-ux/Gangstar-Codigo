package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Verification {

    @SerializedName("nodes")
    @NotNull
    private final List<OMVerification> nodes;

    @SerializedName("type")
    @NotNull
    private final String type;

    public Verification(@NotNull String type, @NotNull List<OMVerification> nodes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.type = type;
        this.nodes = nodes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Verification copy$default(Verification verification, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = verification.type;
        }
        if ((i10 & 2) != 0) {
            list = verification.nodes;
        }
        return verification.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final List<OMVerification> component2() {
        return this.nodes;
    }

    @NotNull
    public final Verification copy(@NotNull String type, @NotNull List<OMVerification> nodes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        return new Verification(type, nodes);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Verification)) {
            return false;
        }
        Verification verification = (Verification) obj;
        return Intrinsics.areEqual(this.type, verification.type) && Intrinsics.areEqual(this.nodes, verification.nodes);
    }

    @NotNull
    public final List<OMVerification> getNodes() {
        return this.nodes;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.nodes.hashCode();
    }

    @NotNull
    public String toString() {
        return "Verification(type=" + this.type + ", nodes=" + this.nodes + ')';
    }
}
