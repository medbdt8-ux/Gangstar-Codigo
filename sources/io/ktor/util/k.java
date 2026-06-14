package io.ktor.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f69948b;

    public k(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.f69947a = content;
        int length = content.length();
        int lowerCase = 0;
        for (int i10 = 0; i10 < length; i10++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(content.charAt(i10));
        }
        this.f69948b = lowerCase;
    }

    public boolean equals(@Nullable Object obj) {
        String str;
        k kVar = obj instanceof k ? (k) obj : null;
        return (kVar == null || (str = kVar.f69947a) == null || !kotlin.text.j.equals(str, this.f69947a, true)) ? false : true;
    }

    @NotNull
    public final String getContent() {
        return this.f69947a;
    }

    public int hashCode() {
        return this.f69948b;
    }

    @NotNull
    public String toString() {
        return this.f69947a;
    }
}
