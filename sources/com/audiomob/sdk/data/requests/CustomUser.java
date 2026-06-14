package com.audiomob.sdk.data.requests;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class CustomUser {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final String f10338id;

    @NotNull
    private final String type;

    public CustomUser(@NotNull String type, @NotNull String id2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id2, "id");
        this.type = type;
        this.f10338id = id2;
    }

    public static /* synthetic */ CustomUser copy$default(CustomUser customUser, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = customUser.type;
        }
        if ((i10 & 2) != 0) {
            str2 = customUser.f10338id;
        }
        return customUser.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.f10338id;
    }

    @NotNull
    public final CustomUser copy(@NotNull String type, @NotNull String id2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id2, "id");
        return new CustomUser(type, id2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomUser)) {
            return false;
        }
        CustomUser customUser = (CustomUser) obj;
        return Intrinsics.areEqual(this.type, customUser.type) && Intrinsics.areEqual(this.f10338id, customUser.f10338id);
    }

    @NotNull
    public final String getId() {
        return this.f10338id;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.f10338id.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomUser(type=" + this.type + ", id=" + this.f10338id + ')';
    }
}
