package kotlinx.serialization.json.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class AbstractJsonLexerKt {
    public static final byte charToTokenClass(char c10) {
        if (c10 < '~') {
            return m.f79589c[c10];
        }
        return (byte) 0;
    }

    public static final char escapeToChar(int i10) {
        if (i10 < 117) {
            return m.f79588b[i10];
        }
        return (char) 0;
    }

    @NotNull
    public static final String tokenDescription(byte b10) {
        return b10 == 1 ? "quotation mark '\"'" : b10 == 2 ? "string escape sequence '\\'" : b10 == 4 ? "comma ','" : b10 == 5 ? "colon ':'" : b10 == 6 ? "start of the object '{'" : b10 == 7 ? "end of the object '}'" : b10 == 8 ? "start of the array '['" : b10 == 9 ? "end of the array ']'" : b10 == 10 ? "end of the input" : b10 == 127 ? "invalid token" : "valid token";
    }
}
