package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class t0 extends AbstractJsonLexer {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z f79616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final char[] f79617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f79618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f79619h;

    public /* synthetic */ t0(z zVar, char[] cArr, int i10, kotlin.jvm.internal.l lVar) {
        this(zVar, (i10 & 2) != 0 ? l.f79582c.take() : cArr);
    }

    private final void s(int i10) {
        char[] buffer$kotlinx_serialization_json = getSource().getBuffer$kotlinx_serialization_json();
        if (i10 != 0) {
            int i11 = this.f79507a;
            kotlin.collections.n.copyInto(buffer$kotlinx_serialization_json, buffer$kotlinx_serialization_json, 0, i11, i11 + i10);
        }
        int length = getSource().length();
        while (true) {
            if (i10 == length) {
                break;
            }
            int i12 = this.f79616e.read(buffer$kotlinx_serialization_json, i10, length - i10);
            if (i12 == -1) {
                getSource().trim(i10);
                this.f79618g = -1;
                break;
            }
            i10 += i12;
        }
        this.f79507a = 0;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public boolean canConsumeValue() {
        ensureHaveChars();
        int i10 = this.f79507a;
        while (true) {
            int iPrefetchOrEof = prefetchOrEof(i10);
            if (iPrefetchOrEof == -1) {
                this.f79507a = iPrefetchOrEof;
                return false;
            }
            char cCharAt = getSource().charAt(iPrefetchOrEof);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f79507a = iPrefetchOrEof;
                return m(cCharAt);
            }
            i10 = iPrefetchOrEof + 1;
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    @NotNull
    public String consumeKeyString() {
        consumeNextToken('\"');
        int i10 = this.f79507a;
        int iIndexOf = indexOf('\"', i10);
        if (iIndexOf != -1) {
            for (int i11 = i10; i11 < iIndexOf; i11++) {
                if (getSource().charAt(i11) == '\\') {
                    return h(getSource(), this.f79507a, i11);
                }
            }
            this.f79507a = iIndexOf + 1;
            return substring(i10, iIndexOf);
        }
        int iPrefetchOrEof = prefetchOrEof(i10);
        if (iPrefetchOrEof != -1) {
            return h(getSource(), this.f79507a, iPrefetchOrEof);
        }
        String str = AbstractJsonLexerKt.tokenDescription((byte) 1);
        int i12 = this.f79507a;
        int i13 = i12 - 1;
        AbstractJsonLexer.fail$default(this, "Expected " + str + ", but had '" + ((i12 == getSource().length() || i13 < 0) ? "EOF" : String.valueOf(getSource().charAt(i13))) + "' instead", i13, null, 4, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public byte consumeNextToken() {
        ensureHaveChars();
        f source = getSource();
        int i10 = this.f79507a;
        while (true) {
            int iPrefetchOrEof = prefetchOrEof(i10);
            if (iPrefetchOrEof == -1) {
                this.f79507a = iPrefetchOrEof;
                return (byte) 10;
            }
            int i11 = iPrefetchOrEof + 1;
            byte bCharToTokenClass = AbstractJsonLexerKt.charToTokenClass(source.charAt(iPrefetchOrEof));
            if (bCharToTokenClass != 3) {
                this.f79507a = i11;
                return bCharToTokenClass;
            }
            i10 = i11;
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    protected void d(int i10, int i11) {
        StringBuilder sbK = k();
        sbK.append(getSource().getBuffer$kotlinx_serialization_json(), i10, i11 - i10);
        Intrinsics.checkNotNullExpressionValue(sbK, "append(...)");
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public void ensureHaveChars() {
        int length = getSource().length() - this.f79507a;
        if (length > this.f79618g) {
            return;
        }
        s(length);
    }

    @NotNull
    public final char[] getBuffer() {
        return this.f79617f;
    }

    @NotNull
    public final z getReader() {
        return this.f79616e;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public int indexOf(char c10, int i10) {
        f source = getSource();
        int length = source.length();
        while (i10 < length) {
            if (source.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    @Nullable
    public String peekLeadingMatchingValue(@NotNull String keyToMatch, boolean z10) {
        Intrinsics.checkNotNullParameter(keyToMatch, "keyToMatch");
        return null;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public int prefetchOrEof(int i10) {
        if (i10 < getSource().length()) {
            return i10;
        }
        this.f79507a = i10;
        ensureHaveChars();
        return (this.f79507a != 0 || getSource().length() == 0) ? -1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public f getSource() {
        return this.f79619h;
    }

    public final void release() {
        l.f79582c.release(this.f79617f);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public int skipWhitespaces() {
        int iPrefetchOrEof;
        char cCharAt;
        int i10 = this.f79507a;
        while (true) {
            iPrefetchOrEof = prefetchOrEof(i10);
            if (iPrefetchOrEof == -1 || !((cCharAt = getSource().charAt(iPrefetchOrEof)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i10 = iPrefetchOrEof + 1;
        }
        this.f79507a = iPrefetchOrEof;
        return iPrefetchOrEof;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    @NotNull
    public String substring(int i10, int i11) {
        return getSource().substring(i10, i11);
    }

    public t0(@NotNull z reader, @NotNull char[] buffer) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.f79616e = reader;
        this.f79617f = buffer;
        this.f79618g = 128;
        this.f79619h = new f(buffer);
        s(0);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonLexer
    public void consumeNextToken(char c10) {
        ensureHaveChars();
        f source = getSource();
        int i10 = this.f79507a;
        while (true) {
            int iPrefetchOrEof = prefetchOrEof(i10);
            if (iPrefetchOrEof != -1) {
                int i11 = iPrefetchOrEof + 1;
                char cCharAt = source.charAt(iPrefetchOrEof);
                if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                    this.f79507a = i11;
                    if (cCharAt == c10) {
                        return;
                    } else {
                        o(c10);
                    }
                }
                i10 = i11;
            } else {
                this.f79507a = iPrefetchOrEof;
                o(c10);
                return;
            }
        }
    }
}
