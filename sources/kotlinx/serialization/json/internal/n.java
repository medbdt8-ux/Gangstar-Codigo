package kotlinx.serialization.json.internal;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f79592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Charset f79593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharsetDecoder f79594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ByteBuffer f79595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f79596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private char f79597f;

    public n(@NotNull InputStream inputStream, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.f79592a = inputStream;
        this.f79593b = charset;
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetDecoder charsetDecoderOnUnmappableCharacter = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        Intrinsics.checkNotNullExpressionValue(charsetDecoderOnUnmappableCharacter, "onUnmappableCharacter(...)");
        this.f79594c = charsetDecoderOnUnmappableCharacter;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(g.f79564c.take());
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        this.f79595d = byteBufferWrap;
        byteBufferWrap.flip();
    }

    private final int a(char[] cArr, int i10, int i11) throws CharacterCodingException {
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr, i10, i11);
        if (charBufferWrap.position() != 0) {
            charBufferWrap = charBufferWrap.slice();
        }
        boolean z10 = false;
        while (true) {
            CoderResult coderResultDecode = this.f79594c.decode(this.f79595d, charBufferWrap, z10);
            if (coderResultDecode.isUnderflow()) {
                if (!z10 && charBufferWrap.hasRemaining()) {
                    if (b() < 0) {
                        if (charBufferWrap.position() == 0 && !this.f79595d.hasRemaining()) {
                            z10 = true;
                            break;
                        }
                        this.f79594c.reset();
                        z10 = true;
                    } else {
                        continue;
                    }
                } else {
                    break;
                }
            } else {
                if (coderResultDecode.isOverflow()) {
                    charBufferWrap.position();
                    break;
                }
                coderResultDecode.throwException();
            }
        }
        if (z10) {
            this.f79594c.reset();
        }
        if (charBufferWrap.position() == 0) {
            return -1;
        }
        return charBufferWrap.position();
    }

    private final int b() {
        this.f79595d.compact();
        try {
            int iLimit = this.f79595d.limit();
            int iPosition = this.f79595d.position();
            int i10 = this.f79592a.read(this.f79595d.array(), this.f79595d.arrayOffset() + iPosition, iPosition <= iLimit ? iLimit - iPosition : 0);
            if (i10 < 0) {
                return i10;
            }
            ByteBuffer byteBuffer = this.f79595d;
            Intrinsics.checkNotNull(byteBuffer, "null cannot be cast to non-null type java.nio.Buffer");
            byteBuffer.position(iPosition + i10);
            this.f79595d.flip();
            return this.f79595d.remaining();
        } finally {
            this.f79595d.flip();
        }
    }

    private final int c() {
        if (this.f79596e) {
            this.f79596e = false;
            return this.f79597f;
        }
        char[] cArr = new char[2];
        int i10 = read(cArr, 0, 2);
        if (i10 == -1) {
            return -1;
        }
        if (i10 == 1) {
            return cArr[0];
        }
        if (i10 == 2) {
            this.f79597f = cArr[1];
            this.f79596e = true;
            return cArr[0];
        }
        throw new IllegalStateException(("Unreachable state: " + i10).toString());
    }

    public final int read(@NotNull char[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i12 = 0;
        if (i11 == 0) {
            return 0;
        }
        if (i10 < 0 || i10 >= array.length || i11 < 0 || i10 + i11 > array.length) {
            throw new IllegalArgumentException(("Unexpected arguments: " + i10 + ", " + i11 + ", " + array.length).toString());
        }
        if (this.f79596e) {
            array[i10] = this.f79597f;
            i10++;
            i11--;
            this.f79596e = false;
            if (i11 == 0) {
                return 1;
            }
            i12 = 1;
        }
        if (i11 != 1) {
            return a(array, i10, i11) + i12;
        }
        int iC = c();
        if (iC != -1) {
            array[i10] = (char) iC;
            return i12 + 1;
        }
        if (i12 == 0) {
            return -1;
        }
        return i12;
    }

    public final void release() {
        g gVar = g.f79564c;
        byte[] bArrArray = this.f79595d.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        gVar.release(bArrArray);
    }
}
