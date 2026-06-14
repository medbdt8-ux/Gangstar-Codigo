package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Zc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f36289a;

    public Zc(@NotNull String baseControllerUrl) {
        Intrinsics.checkNotNullParameter(baseControllerUrl, "baseControllerUrl");
        this.f36289a = baseControllerUrl;
    }

    @NotNull
    public final String a() {
        String str = this.f36289a;
        String strSubstring = str.substring(0, kotlin.text.j.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
