package io.ktor.http;

import io.ktor.http.Parameters;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import na.h0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class QueryKt {
    private static final void a(h0 h0Var, String str, int i10, int i11, int i12, boolean z10) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        if (i11 == -1) {
            int iD = d(i10, i12, str);
            int iC = c(iD, i12, str);
            if (iC > iD) {
                if (z10) {
                    strSubstring3 = CodecsKt.decodeURLQueryComponent$default(str, iD, iC, false, null, 12, null);
                } else {
                    strSubstring3 = str.substring(iD, iC);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                }
                h0Var.appendAll(strSubstring3, b0.emptyList());
                return;
            }
            return;
        }
        int iD2 = d(i10, i11, str);
        int iC2 = c(iD2, i11, str);
        if (iC2 > iD2) {
            if (z10) {
                strSubstring = CodecsKt.decodeURLQueryComponent$default(str, iD2, iC2, false, null, 12, null);
            } else {
                strSubstring = str.substring(iD2, iC2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            int iD3 = d(i11 + 1, i12, str);
            int iC3 = c(iD3, i12, str);
            if (z10) {
                strSubstring2 = CodecsKt.decodeURLQueryComponent$default(str, iD3, iC3, true, null, 8, null);
            } else {
                strSubstring2 = str.substring(iD3, iC3);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            }
            h0Var.append(strSubstring, strSubstring2);
        }
    }

    private static final void b(h0 h0Var, String str, int i10, int i11, boolean z10) {
        int i12;
        int i13;
        int lastIndex = j.getLastIndex(str);
        int i14 = 0;
        if (i10 <= lastIndex) {
            int i15 = 0;
            int i16 = -1;
            int i17 = i10;
            int i18 = i17;
            while (i15 != i11) {
                char cCharAt = str.charAt(i17);
                if (cCharAt == '&') {
                    a(h0Var, str, i18, i16, i17, z10);
                    i15++;
                    i16 = -1;
                    i18 = i17 + 1;
                } else if (cCharAt == '=' && i16 == -1) {
                    i16 = i17;
                }
                if (i17 != lastIndex) {
                    i17++;
                } else {
                    i13 = i18;
                    i12 = i16;
                    i14 = i15;
                }
            }
            return;
        }
        i12 = -1;
        i13 = i10;
        if (i14 == i11) {
            return;
        }
        a(h0Var, str, i13, i12, str.length(), z10);
    }

    private static final int c(int i10, int i11, CharSequence charSequence) {
        while (i11 > i10 && kotlin.text.b.isWhitespace(charSequence.charAt(i11 - 1))) {
            i11--;
        }
        return i11;
    }

    private static final int d(int i10, int i11, CharSequence charSequence) {
        while (i10 < i11 && kotlin.text.b.isWhitespace(charSequence.charAt(i10))) {
            i10++;
        }
        return i10;
    }

    @NotNull
    public static final Parameters parseQueryString(@NotNull String query, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(query, "query");
        if (i10 > j.getLastIndex(query)) {
            return Parameters.f69480b.getEmpty();
        }
        Parameters.a aVar = Parameters.f69480b;
        h0 h0VarParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        b(h0VarParametersBuilder$default, query, i10, i11, z10);
        return h0VarParametersBuilder$default.build();
    }

    public static /* synthetic */ Parameters parseQueryString$default(String str, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 1000;
        }
        if ((i12 & 8) != 0) {
            z10 = true;
        }
        return parseQueryString(str, i10, i11, z10);
    }
}
