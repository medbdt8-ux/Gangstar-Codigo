package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class el {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f65647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f65648b;

    public el(@NotNull String text, @Nullable String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.f65647a = text;
        this.f65648b = str;
    }

    @Nullable
    public final String a() {
        return this.f65648b;
    }

    @NotNull
    public final String b() {
        return this.f65647a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof el)) {
            return false;
        }
        el elVar = (el) obj;
        return Intrinsics.areEqual(this.f65647a, elVar.f65647a) && Intrinsics.areEqual(this.f65648b, elVar.f65648b);
    }

    public int hashCode() {
        int iHashCode = this.f65647a.hashCode() * 31;
        String str = this.f65648b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "UserInfoItemDisplay(text=" + this.f65647a + ", accessibilityDescription=" + this.f65648b + ")";
    }

    public /* synthetic */ el(String str, String str2, int i10, kotlin.jvm.internal.l lVar) {
        this(str, (i10 & 2) != 0 ? null : str2);
    }
}
