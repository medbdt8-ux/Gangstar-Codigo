package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f68561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f68562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f68563c;

    public z1(@NotNull String label, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.f68561a = label;
        this.f68562b = str;
        this.f68563c = str2;
    }

    @NotNull
    public final String a() {
        return this.f68561a;
    }

    @Nullable
    public final String b() {
        return this.f68562b;
    }

    @Nullable
    public final String c() {
        return this.f68563c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return Intrinsics.areEqual(this.f68561a, z1Var.f68561a) && Intrinsics.areEqual(this.f68562b, z1Var.f68562b) && Intrinsics.areEqual(this.f68563c, z1Var.f68563c);
    }

    public int hashCode() {
        int iHashCode = this.f68561a.hashCode() * 31;
        String str = this.f68562b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f68563c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DataProcessingDisplay(label=" + this.f68561a + ", retentionTimeLabel=" + this.f68562b + ", retentionTimePrefix=" + this.f68563c + ")";
    }

    public /* synthetic */ z1(String str, String str2, String str3, int i10, kotlin.jvm.internal.l lVar) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
