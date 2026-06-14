package j$.sun.nio.cs;

import java.nio.CharBuffer;
import java.nio.charset.CoderResult;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CoderResult f76958a = CoderResult.UNDERFLOW;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f76959b;

    public final CoderResult a() {
        return this.f76958a;
    }

    public final CoderResult d() {
        return CoderResult.unmappableForLength(this.f76959b ? 2 : 1);
    }

    public final int b(char c10, CharBuffer charBuffer) {
        if (Character.isHighSurrogate(c10)) {
            if (!charBuffer.hasRemaining()) {
                this.f76958a = CoderResult.UNDERFLOW;
                return -1;
            }
            char c11 = charBuffer.get();
            if (Character.isLowSurrogate(c11)) {
                int codePoint = Character.toCodePoint(c10, c11);
                this.f76959b = true;
                this.f76958a = null;
                return codePoint;
            }
            this.f76958a = CoderResult.malformedForLength(1);
            return -1;
        }
        if (Character.isLowSurrogate(c10)) {
            this.f76958a = CoderResult.malformedForLength(1);
            return -1;
        }
        this.f76959b = false;
        this.f76958a = null;
        return c10;
    }

    public final int c(char c10, char[] cArr, int i10, int i11) {
        if (!Character.isHighSurrogate(c10)) {
            if (Character.isLowSurrogate(c10)) {
                this.f76958a = CoderResult.malformedForLength(1);
                return -1;
            }
            this.f76959b = false;
            this.f76958a = null;
            return c10;
        }
        if (i11 - i10 < 2) {
            this.f76958a = CoderResult.UNDERFLOW;
            return -1;
        }
        char c11 = cArr[i10 + 1];
        if (Character.isLowSurrogate(c11)) {
            int codePoint = Character.toCodePoint(c10, c11);
            this.f76959b = true;
            this.f76958a = null;
            return codePoint;
        }
        this.f76958a = CoderResult.malformedForLength(1);
        return -1;
    }
}
