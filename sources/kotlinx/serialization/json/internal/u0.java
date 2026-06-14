package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class u0 extends t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(@NotNull z reader, @NotNull char[] buffer) {
        super(reader, buffer);
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
    }

    private final Pair t(int i10) {
        int i11 = i10 + 2;
        char cCharAt = getSource().charAt(i10 + 1);
        if (cCharAt != '*') {
            if (cCharAt != '/') {
                return TuplesKt.to(Integer.valueOf(i10), Boolean.FALSE);
            }
            int iPrefetchOrEof = i11;
            while (i10 != -1) {
                int iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) getSource(), '\n', iPrefetchOrEof, false, 4, (Object) null);
                if (iIndexOf$default != -1) {
                    return TuplesKt.to(Integer.valueOf(iIndexOf$default + 1), Boolean.TRUE);
                }
                iPrefetchOrEof = prefetchOrEof(getSource().length());
                i10 = iPrefetchOrEof;
            }
            return TuplesKt.to(-1, Boolean.TRUE);
        }
        boolean z10 = false;
        int iU = i11;
        while (i10 != -1) {
            int iIndexOf$default2 = kotlin.text.j.indexOf$default((CharSequence) getSource(), "*/", iU, false, 4, (Object) null);
            if (iIndexOf$default2 != -1) {
                return TuplesKt.to(Integer.valueOf(iIndexOf$default2 + 2), Boolean.TRUE);
            }
            if (getSource().charAt(getSource().length() - 1) == '*') {
                iU = u(getSource().length() - 1);
                if (z10) {
                    break;
                }
                z10 = true;
            } else {
                iU = prefetchOrEof(getSource().length());
            }
            i10 = iU;
        }
        this.f79507a = getSource().length();
        AbstractJsonLexer.fail$default(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final int u(int i10) {
        if (getSource().length() - i10 > this.f79618g) {
            return i10;
        }
        this.f79507a = i10;
        ensureHaveChars();
        return (this.f79507a != 0 || getSource().length() == 0) ? -1 : 0;
    }

    @Override // kotlinx.serialization.json.internal.t0, kotlinx.serialization.json.internal.AbstractJsonLexer
    public boolean canConsumeValue() {
        ensureHaveChars();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= getSource().length() || iSkipWhitespaces == -1) {
            return false;
        }
        return m(getSource().charAt(iSkipWhitespaces));
    }

    @Override // kotlinx.serialization.json.internal.t0, kotlinx.serialization.json.internal.AbstractJsonLexer
    public void consumeNextToken(char c10) {
        ensureHaveChars();
        f source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1) {
            this.f79507a = -1;
            o(c10);
        }
        char cCharAt = source.charAt(iSkipWhitespaces);
        this.f79507a = iSkipWhitespaces + 1;
        if (cCharAt == c10) {
            return;
        }
        o(c10);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public byte peekNextToken() {
        ensureHaveChars();
        f source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1) {
            return (byte) 10;
        }
        this.f79507a = iSkipWhitespaces;
        return AbstractJsonLexerKt.charToTokenClass(source.charAt(iSkipWhitespaces));
    }

    @Override // kotlinx.serialization.json.internal.t0, kotlinx.serialization.json.internal.AbstractJsonLexer
    public int skipWhitespaces() {
        int iPrefetchOrEof;
        int i10 = this.f79507a;
        while (true) {
            iPrefetchOrEof = prefetchOrEof(i10);
            if (iPrefetchOrEof == -1) {
                break;
            }
            char cCharAt = getSource().charAt(iPrefetchOrEof);
            if (cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t') {
                i10 = iPrefetchOrEof + 1;
            } else {
                if (cCharAt != '/' || iPrefetchOrEof + 1 >= getSource().length()) {
                    break;
                }
                Pair pairT = t(iPrefetchOrEof);
                int iIntValue = ((Number) pairT.component1()).intValue();
                if (!((Boolean) pairT.component2()).booleanValue()) {
                    iPrefetchOrEof = iIntValue;
                    break;
                }
                i10 = iIntValue;
            }
        }
        this.f79507a = iPrefetchOrEof;
        return iPrefetchOrEof;
    }

    @Override // kotlinx.serialization.json.internal.t0, kotlinx.serialization.json.internal.AbstractJsonLexer
    public byte consumeNextToken() {
        ensureHaveChars();
        f source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1) {
            return (byte) 10;
        }
        this.f79507a = iSkipWhitespaces + 1;
        return AbstractJsonLexerKt.charToTokenClass(source.charAt(iSkipWhitespaces));
    }
}
