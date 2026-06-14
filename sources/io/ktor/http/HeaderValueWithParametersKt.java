package io.ktor.http;

import com.ironsource.D5;
import io.ktor.util.d0;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HeaderValueWithParametersKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f69366a = s0.setOf((Object[]) new Character[]{'(', ')', '<', '>', '@', ',', ';', ':', '\\', '\"', '/', '[', ']', '?', Character.valueOf(D5.T), '{', '}', ' ', '\t', '\n', '\r'});

    private static final boolean a(String str) {
        if (str.length() < 2 || j.first(str) != '\"' || j.last(str) != '\"') {
            return false;
        }
        int i10 = 1;
        do {
            int iIndexOf$default = j.indexOf$default((CharSequence) str, '\"', i10, false, 4, (Object) null);
            if (iIndexOf$default == j.getLastIndex(str)) {
                break;
            }
            int i11 = 0;
            for (int i12 = iIndexOf$default - 1; str.charAt(i12) == '\\'; i12--) {
                i11++;
            }
            if (i11 % 2 == 0) {
                return false;
            }
            i10 = iIndexOf$default + 1;
        } while (i10 < str.length());
        return true;
    }

    public static final void append(@NotNull d0 d0Var, @NotNull String name, @NotNull c value) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        d0Var.append(name, value.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(String str) {
        if (str.length() == 0) {
            return true;
        }
        if (a(str)) {
            return false;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (f69366a.contains(Character.valueOf(str.charAt(i10)))) {
                return true;
            }
        }
        return false;
    }

    private static final void c(String str, StringBuilder sb2) {
        sb2.append("\"");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\t') {
                sb2.append("\\t");
            } else if (cCharAt == '\n') {
                sb2.append("\\n");
            } else if (cCharAt == '\r') {
                sb2.append("\\r");
            } else if (cCharAt == '\"') {
                sb2.append("\\\"");
            } else if (cCharAt != '\\') {
                sb2.append(cCharAt);
            } else {
                sb2.append("\\\\");
            }
        }
        sb2.append("\"");
    }

    @NotNull
    public static final String escapeIfNeeded(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return b(str) ? quote(str) : str;
    }

    @NotNull
    public static final String quote(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb2 = new StringBuilder();
        c(str, sb2);
        return sb2.toString();
    }
}
