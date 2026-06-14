package com.moloco.sdk.acm.http;

import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import na.x;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    @NotNull
    public final l a(@Nullable final String str, @Nullable final String str2, @Nullable final String str3, @Nullable final String str4, @Nullable final String str5, @Nullable final String str6) {
        return new l() { // from class: com.moloco.sdk.acm.http.d
            @Override // oc.l
            public final Object invoke(Object obj) {
                return a.a(str4, str5, str3, str, str6, str2, (x) obj);
            }
        };
    }

    public static final m a(String str, String str2, String str3, String str4, String str5, String str6, x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append("AppBundle/" + str + ';');
        }
        if (str2 != null) {
            sb2.append("AppVersion/" + str2 + ';');
        }
        if (str3 != null) {
            sb2.append("AppKey/" + str3 + ';');
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb3 = new StringBuilder();
        if (str4 != null) {
            sb3.append("SdkVersion/" + str4 + ';');
        }
        if (str5 != null) {
            sb3.append("Mediator/" + str5 + ';');
        }
        String string2 = sb3.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("OS/Android;");
        if (str6 != null) {
            sb4.append("osv/" + str6 + ';');
        }
        String string3 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        xVar.append("X-Moloco-App-Info", string);
        xVar.append("X-Moloco-Device-Info", string3);
        xVar.append("X-Moloco-SDK-Info", string2);
        return m.f77947a;
    }
}
