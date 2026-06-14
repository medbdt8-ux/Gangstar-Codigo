package io.ktor.http;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HeaderValueParam {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f69365c;

    public HeaderValueParam(@NotNull String name, @NotNull String value, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f69363a = name;
        this.f69364b = value;
        this.f69365c = z10;
    }

    public static /* synthetic */ HeaderValueParam copy$default(HeaderValueParam headerValueParam, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = headerValueParam.f69363a;
        }
        if ((i10 & 2) != 0) {
            str2 = headerValueParam.f69364b;
        }
        if ((i10 & 4) != 0) {
            z10 = headerValueParam.f69365c;
        }
        return headerValueParam.copy(str, str2, z10);
    }

    @NotNull
    public final String component1() {
        return this.f69363a;
    }

    @NotNull
    public final String component2() {
        return this.f69364b;
    }

    public final boolean component3() {
        return this.f69365c;
    }

    @NotNull
    public final HeaderValueParam copy(@NotNull String name, @NotNull String value, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return new HeaderValueParam(name, value, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof HeaderValueParam) {
            HeaderValueParam headerValueParam = (HeaderValueParam) obj;
            if (j.equals(headerValueParam.f69363a, this.f69363a, true) && j.equals(headerValueParam.f69364b, this.f69364b, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean getEscapeValue() {
        return this.f69365c;
    }

    @NotNull
    public final String getName() {
        return this.f69363a;
    }

    @NotNull
    public final String getValue() {
        return this.f69364b;
    }

    public int hashCode() {
        String str = this.f69363a;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.f69364b.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return iHashCode + (iHashCode * 31) + lowerCase2.hashCode();
    }

    @NotNull
    public String toString() {
        return "HeaderValueParam(name=" + this.f69363a + ", value=" + this.f69364b + ", escapeValue=" + this.f69365c + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderValueParam(@NotNull String name, @NotNull String value) {
        this(name, value, false);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
