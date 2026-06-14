package io.ktor.http.parsing.regex;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f69668b;

    public a(@NotNull String regexRaw, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(regexRaw, "regexRaw");
        if (z10) {
            regexRaw = '(' + regexRaw + ')';
        }
        this.f69667a = regexRaw;
        this.f69668b = z10 ? i10 + 1 : i10;
    }

    public final int getGroupsCount() {
        return this.f69668b;
    }

    @NotNull
    public final String getRegex() {
        return this.f69667a;
    }

    public /* synthetic */ a(String str, int i10, boolean z10, int i11, l lVar) {
        this(str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? false : z10);
    }
}
