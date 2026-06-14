package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f67940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f67941b;

    public u1(@NotNull String title, @NotNull String description) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f67940a = title;
        this.f67941b = description;
    }

    @NotNull
    public final String a() {
        return this.f67941b;
    }

    @NotNull
    public final String b() {
        return this.f67940a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return Intrinsics.areEqual(this.f67940a, u1Var.f67940a) && Intrinsics.areEqual(this.f67941b, u1Var.f67941b);
    }

    public int hashCode() {
        return (this.f67940a.hashCode() * 31) + this.f67941b.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataCategoryDisplay(title=" + this.f67940a + ", description=" + this.f67941b + ")";
    }
}
