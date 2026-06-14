package kotlinx.serialization.json.internal;

import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class x0 extends AbstractJsonLexer {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f79641e;

    public x0(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f79641e = source;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public boolean canConsumeValue() {
        int i10 = this.f79507a;
        if (i10 == -1) {
            return false;
        }
        String source = getSource();
        while (i10 < source.length()) {
            char cCharAt = source.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f79507a = i10;
                return m(cCharAt);
            }
            i10++;
        }
        this.f79507a = i10;
        return false;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    @NotNull
    public String consumeKeyString() {
        consumeNextToken('\"');
        int i10 = this.f79507a;
        int iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) getSource(), '\"', i10, false, 4, (Object) null);
        if (iIndexOf$default != -1) {
            for (int i11 = i10; i11 < iIndexOf$default; i11++) {
                if (getSource().charAt(i11) == '\\') {
                    return h(getSource(), this.f79507a, i11);
                }
            }
            this.f79507a = iIndexOf$default + 1;
            String strSubstring = getSource().substring(i10, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        consumeStringLenient();
        String str = AbstractJsonLexerKt.tokenDescription((byte) 1);
        int i12 = this.f79507a;
        AbstractJsonLexer.fail$default(this, "Expected " + str + ", but had '" + ((i12 == getSource().length() || i12 < 0) ? "EOF" : String.valueOf(getSource().charAt(i12))) + "' instead", i12, null, 4, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public byte consumeNextToken() {
        String source = getSource();
        int i10 = this.f79507a;
        while (i10 != -1 && i10 < source.length()) {
            int i11 = i10 + 1;
            char cCharAt = source.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f79507a = i11;
                return AbstractJsonLexerKt.charToTokenClass(cCharAt);
            }
            i10 = i11;
        }
        this.f79507a = source.length();
        return (byte) 10;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public void consumeStringChunked(boolean z10, @NotNull oc.l consumeChunk) {
        Intrinsics.checkNotNullParameter(consumeChunk, "consumeChunk");
        Iterator<T> it = kotlin.text.j.chunked(z10 ? consumeStringLenient() : consumeString(), 16384).iterator();
        while (it.hasNext()) {
            consumeChunk.invoke(it.next());
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    @Nullable
    public String peekLeadingMatchingValue(@NotNull String keyToMatch, boolean z10) {
        Intrinsics.checkNotNullParameter(keyToMatch, "keyToMatch");
        int i10 = this.f79507a;
        try {
            if (consumeNextToken() == 6 && Intrinsics.areEqual(peekString(z10), keyToMatch)) {
                discardPeeked();
                if (consumeNextToken() == 5) {
                    return peekString(z10);
                }
            }
            return null;
        } finally {
            this.f79507a = i10;
            discardPeeked();
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public int prefetchOrEof(int i10) {
        if (i10 < getSource().length()) {
            return i10;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String getSource() {
        return this.f79641e;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public int skipWhitespaces() {
        char cCharAt;
        int i10 = this.f79507a;
        if (i10 == -1) {
            return i10;
        }
        String source = getSource();
        while (i10 < source.length() && ((cCharAt = source.charAt(i10)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i10++;
        }
        this.f79507a = i10;
        return i10;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public void consumeNextToken(char c10) {
        if (this.f79507a == -1) {
            o(c10);
        }
        String source = getSource();
        int i10 = this.f79507a;
        while (i10 < source.length()) {
            int i11 = i10 + 1;
            char cCharAt = source.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f79507a = i11;
                if (cCharAt == c10) {
                    return;
                } else {
                    o(c10);
                }
            }
            i10 = i11;
        }
        this.f79507a = -1;
        o(c10);
    }
}
