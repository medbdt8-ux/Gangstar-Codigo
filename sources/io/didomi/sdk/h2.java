package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f65947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f65948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f65949c;

    public h2(long j10, @NotNull String title, @NotNull String description) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f65947a = j10;
        this.f65948b = title;
        this.f65949c = description;
    }

    @NotNull
    public final String a() {
        return this.f65949c;
    }

    public final long b() {
        return this.f65947a;
    }

    @NotNull
    public final String c() {
        return this.f65948b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return this.f65947a == h2Var.f65947a && Intrinsics.areEqual(this.f65948b, h2Var.f65948b) && Intrinsics.areEqual(this.f65949c, h2Var.f65949c);
    }

    public int hashCode() {
        return (((Long.hashCode(this.f65947a) * 31) + this.f65948b.hashCode()) * 31) + this.f65949c.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeviceStorageDisclosureItem(id=" + this.f65947a + ", title=" + this.f65948b + ", description=" + this.f65949c + ")";
    }
}
