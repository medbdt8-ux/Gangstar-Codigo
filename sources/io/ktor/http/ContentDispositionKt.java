package io.ktor.http;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;

/* JADX INFO: loaded from: classes10.dex */
public final class ContentDispositionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String a(String str, String str2) {
        if (!Intrinsics.areEqual(str, "filename*") || j.startsWith(str2, "utf-8''", true)) {
            return str2;
        }
        for (int i10 = 0; i10 < str2.length(); i10++) {
            if (!CodecsKt.getATTRIBUTE_CHARACTERS().contains(Character.valueOf(str2.charAt(i10)))) {
                return "utf-8''" + CodecsKt.percentEncode(str2, CodecsKt.getATTRIBUTE_CHARACTERS());
            }
        }
        return str2;
    }
}
