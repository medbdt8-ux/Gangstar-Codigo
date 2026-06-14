package com.google.common.io;

import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.ironsource.D5;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseEncoding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BaseEncoding f27728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BaseEncoding f27729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BaseEncoding f27730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BaseEncoding f27731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BaseEncoding f27732e;

    public static final class DecodingException extends IOException {
        DecodingException(String str) {
            super(str);
        }
    }

    class a extends com.google.common.io.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.io.g f27733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseEncoding f27734b;

        a(BaseEncoding baseEncoding, com.google.common.io.g gVar) {
            this.f27733a = gVar;
            this.f27734b = baseEncoding;
        }

        @Override // com.google.common.io.e
        public OutputStream openStream() throws IOException {
            return this.f27734b.encodingStream(this.f27733a.openStream());
        }
    }

    class b extends ByteSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSource f27735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseEncoding f27736b;

        b(BaseEncoding baseEncoding, CharSource charSource) {
            this.f27735a = charSource;
            this.f27736b = baseEncoding;
        }

        @Override // com.google.common.io.ByteSource
        public InputStream openStream() throws IOException {
            return this.f27736b.decodingStream(this.f27735a.openStream());
        }
    }

    class e extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Appendable f27743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Writer f27744b;

        e(Appendable appendable, Writer writer) {
            this.f27743a = appendable;
            this.f27744b = writer;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f27744b.close();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.f27744b.flush();
        }

        @Override // java.io.Writer
        public void write(int i10) throws IOException {
            this.f27743a.append((char) i10);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) throws IOException {
            throw new UnsupportedOperationException();
        }
    }

    static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f27745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char[] f27746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f27747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f27748d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f27749e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f27750f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f27751g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean[] f27752h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f27753i;

        f(String str, char[] cArr) {
            this(str, cArr, c(cArr), false);
        }

        private static byte[] c(char[] cArr) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i10 = 0; i10 < cArr.length; i10++) {
                char c10 = cArr[i10];
                boolean z10 = true;
                Preconditions.checkArgument(c10 < 128, "Non-ASCII character: %s", c10);
                if (bArr[c10] != -1) {
                    z10 = false;
                }
                Preconditions.checkArgument(z10, "Duplicate character: %s", c10);
                bArr[c10] = (byte) i10;
            }
            return bArr;
        }

        private boolean f() {
            for (char c10 : this.f27746b) {
                if (Ascii.isLowerCase(c10)) {
                    return true;
                }
            }
            return false;
        }

        private boolean g() {
            for (char c10 : this.f27746b) {
                if (Ascii.isUpperCase(c10)) {
                    return true;
                }
            }
            return false;
        }

        boolean b(char c10) {
            return c10 <= 127 && this.f27751g[c10] != -1;
        }

        int d(char c10) throws DecodingException {
            if (c10 > 127) {
                throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c10));
            }
            byte b10 = this.f27751g[c10];
            if (b10 != -1) {
                return b10;
            }
            if (c10 <= ' ' || c10 == 127) {
                throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c10));
            }
            throw new DecodingException("Unrecognized character: " + c10);
        }

        char e(int i10) {
            return this.f27746b[i10];
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f27753i == fVar.f27753i && Arrays.equals(this.f27746b, fVar.f27746b);
        }

        f h() {
            if (this.f27753i) {
                return this;
            }
            byte[] bArr = this.f27751g;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            int i10 = 65;
            while (true) {
                if (i10 > 90) {
                    return new f(this.f27745a + ".ignoreCase()", this.f27746b, bArrCopyOf, true);
                }
                int i11 = i10 | 32;
                byte[] bArr2 = this.f27751g;
                byte b10 = bArr2[i10];
                byte b11 = bArr2[i11];
                if (b10 == -1) {
                    bArrCopyOf[i10] = b11;
                } else {
                    Preconditions.checkState(b11 == -1, "Can't ignoreCase() since '%s' and '%s' encode different values", (char) i10, (char) i11);
                    bArrCopyOf[i11] = b10;
                }
                i10++;
            }
        }

        public int hashCode() {
            return Arrays.hashCode(this.f27746b) + (this.f27753i ? 1231 : 1237);
        }

        boolean i(int i10) {
            return this.f27752h[i10 % this.f27749e];
        }

        f j() {
            if (!g()) {
                return this;
            }
            Preconditions.checkState(!f(), "Cannot call lowerCase() on a mixed-case alphabet");
            char[] cArr = new char[this.f27746b.length];
            int i10 = 0;
            while (true) {
                char[] cArr2 = this.f27746b;
                if (i10 >= cArr2.length) {
                    break;
                }
                cArr[i10] = Ascii.toLowerCase(cArr2[i10]);
                i10++;
            }
            f fVar = new f(this.f27745a + ".lowerCase()", cArr);
            return this.f27753i ? fVar.h() : fVar;
        }

        f k() {
            if (!f()) {
                return this;
            }
            Preconditions.checkState(!g(), "Cannot call upperCase() on a mixed-case alphabet");
            char[] cArr = new char[this.f27746b.length];
            int i10 = 0;
            while (true) {
                char[] cArr2 = this.f27746b;
                if (i10 >= cArr2.length) {
                    break;
                }
                cArr[i10] = Ascii.toUpperCase(cArr2[i10]);
                i10++;
            }
            f fVar = new f(this.f27745a + ".upperCase()", cArr);
            return this.f27753i ? fVar.h() : fVar;
        }

        public boolean matches(char c10) {
            byte[] bArr = this.f27751g;
            return c10 < bArr.length && bArr[c10] != -1;
        }

        public String toString() {
            return this.f27745a;
        }

        private f(String str, char[] cArr, byte[] bArr, boolean z10) {
            this.f27745a = (String) Preconditions.checkNotNull(str);
            this.f27746b = (char[]) Preconditions.checkNotNull(cArr);
            try {
                int iLog2 = IntMath.log2(cArr.length, RoundingMode.UNNECESSARY);
                this.f27748d = iLog2;
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iLog2);
                int i10 = 1 << (3 - iNumberOfTrailingZeros);
                this.f27749e = i10;
                this.f27750f = iLog2 >> iNumberOfTrailingZeros;
                this.f27747c = cArr.length - 1;
                this.f27751g = bArr;
                boolean[] zArr = new boolean[i10];
                for (int i11 = 0; i11 < this.f27750f; i11++) {
                    zArr[IntMath.divide(i11 * 8, this.f27748d, RoundingMode.CEILING)] = true;
                }
                this.f27752h = zArr;
                this.f27753i = z10;
            } catch (ArithmeticException e10) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e10);
            }
        }
    }

    private static final class g extends j {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final char[] f27754k;

        g(String str, String str2) {
            this(new f(str, str2.toCharArray()));
        }

        @Override // com.google.common.io.BaseEncoding.j, com.google.common.io.BaseEncoding
        int b(byte[] bArr, CharSequence charSequence) throws DecodingException {
            Preconditions.checkNotNull(bArr);
            if (charSequence.length() % 2 == 1) {
                throw new DecodingException("Invalid input length " + charSequence.length());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequence.length()) {
                bArr[i11] = (byte) ((this.f27758f.d(charSequence.charAt(i10)) << 4) | this.f27758f.d(charSequence.charAt(i10 + 1)));
                i10 += 2;
                i11++;
            }
            return i11;
        }

        @Override // com.google.common.io.BaseEncoding.j, com.google.common.io.BaseEncoding
        void c(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            Preconditions.checkNotNull(appendable);
            Preconditions.checkPositionIndexes(i10, i10 + i11, bArr.length);
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = bArr[i10 + i12] & 255;
                appendable.append(this.f27754k[i13]);
                appendable.append(this.f27754k[i13 | 256]);
            }
        }

        @Override // com.google.common.io.BaseEncoding.j
        BaseEncoding l(f fVar, Character ch) {
            return new g(fVar);
        }

        private g(f fVar) {
            super(fVar, null);
            this.f27754k = new char[512];
            Preconditions.checkArgument(fVar.f27746b.length == 16);
            for (int i10 = 0; i10 < 256; i10++) {
                this.f27754k[i10] = fVar.e(i10 >>> 4);
                this.f27754k[i10 | 256] = fVar.e(i10 & 15);
            }
        }
    }

    private static final class h extends j {
        h(String str, String str2, Character ch) {
            this(new f(str, str2.toCharArray()), ch);
        }

        @Override // com.google.common.io.BaseEncoding.j, com.google.common.io.BaseEncoding
        int b(byte[] bArr, CharSequence charSequence) throws DecodingException {
            Preconditions.checkNotNull(bArr);
            CharSequence charSequenceJ = j(charSequence);
            if (!this.f27758f.i(charSequenceJ.length())) {
                throw new DecodingException("Invalid input length " + charSequenceJ.length());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequenceJ.length()) {
                int i12 = i10 + 2;
                int iD = (this.f27758f.d(charSequenceJ.charAt(i10)) << 18) | (this.f27758f.d(charSequenceJ.charAt(i10 + 1)) << 12);
                int i13 = i11 + 1;
                bArr[i11] = (byte) (iD >>> 16);
                if (i12 < charSequenceJ.length()) {
                    int i14 = i10 + 3;
                    int iD2 = iD | (this.f27758f.d(charSequenceJ.charAt(i12)) << 6);
                    int i15 = i11 + 2;
                    bArr[i13] = (byte) ((iD2 >>> 8) & 255);
                    if (i14 < charSequenceJ.length()) {
                        i10 += 4;
                        i11 += 3;
                        bArr[i15] = (byte) ((iD2 | this.f27758f.d(charSequenceJ.charAt(i14))) & 255);
                    } else {
                        i11 = i15;
                        i10 = i14;
                    }
                } else {
                    i11 = i13;
                    i10 = i12;
                }
            }
            return i11;
        }

        @Override // com.google.common.io.BaseEncoding.j, com.google.common.io.BaseEncoding
        void c(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            Preconditions.checkNotNull(appendable);
            int i12 = i10 + i11;
            Preconditions.checkPositionIndexes(i10, i12, bArr.length);
            while (i11 >= 3) {
                int i13 = i10 + 2;
                int i14 = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16);
                i10 += 3;
                int i15 = i14 | (bArr[i13] & 255);
                appendable.append(this.f27758f.e(i15 >>> 18));
                appendable.append(this.f27758f.e((i15 >>> 12) & 63));
                appendable.append(this.f27758f.e((i15 >>> 6) & 63));
                appendable.append(this.f27758f.e(i15 & 63));
                i11 -= 3;
            }
            if (i10 < i12) {
                k(appendable, bArr, i10, i12 - i10);
            }
        }

        @Override // com.google.common.io.BaseEncoding.j
        BaseEncoding l(f fVar, Character ch) {
            return new h(fVar, ch);
        }

        private h(f fVar, Character ch) {
            super(fVar, ch);
            Preconditions.checkArgument(fVar.f27746b.length == 64);
        }
    }

    static final class i extends BaseEncoding {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final BaseEncoding f27755f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f27756g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f27757h;

        i(BaseEncoding baseEncoding, String str, int i10) {
            this.f27755f = (BaseEncoding) Preconditions.checkNotNull(baseEncoding);
            this.f27756g = (String) Preconditions.checkNotNull(str);
            this.f27757h = i10;
            Preconditions.checkArgument(i10 > 0, "Cannot add a separator after every %s chars", i10);
        }

        @Override // com.google.common.io.BaseEncoding
        int b(byte[] bArr, CharSequence charSequence) {
            StringBuilder sb2 = new StringBuilder(charSequence.length());
            for (int i10 = 0; i10 < charSequence.length(); i10++) {
                char cCharAt = charSequence.charAt(i10);
                if (this.f27756g.indexOf(cCharAt) < 0) {
                    sb2.append(cCharAt);
                }
            }
            return this.f27755f.b(bArr, sb2);
        }

        @Override // com.google.common.io.BaseEncoding
        void c(Appendable appendable, byte[] bArr, int i10, int i11) {
            this.f27755f.c(BaseEncoding.h(appendable, this.f27756g, this.f27757h), bArr, i10, i11);
        }

        @Override // com.google.common.io.BaseEncoding
        public boolean canDecode(CharSequence charSequence) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < charSequence.length(); i10++) {
                char cCharAt = charSequence.charAt(i10);
                if (this.f27756g.indexOf(cCharAt) < 0) {
                    sb2.append(cCharAt);
                }
            }
            return this.f27755f.canDecode(sb2);
        }

        @Override // com.google.common.io.BaseEncoding
        public InputStream decodingStream(Reader reader) {
            return this.f27755f.decodingStream(BaseEncoding.e(reader, this.f27756g));
        }

        @Override // com.google.common.io.BaseEncoding
        public OutputStream encodingStream(Writer writer) {
            return this.f27755f.encodingStream(BaseEncoding.i(writer, this.f27756g, this.f27757h));
        }

        @Override // com.google.common.io.BaseEncoding
        int f(int i10) {
            return this.f27755f.f(i10);
        }

        @Override // com.google.common.io.BaseEncoding
        int g(int i10) {
            int iG = this.f27755f.g(i10);
            return iG + (this.f27756g.length() * IntMath.divide(Math.max(0, iG - 1), this.f27757h, RoundingMode.FLOOR));
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding ignoreCase() {
            return this.f27755f.ignoreCase().withSeparator(this.f27756g, this.f27757h);
        }

        @Override // com.google.common.io.BaseEncoding
        CharSequence j(CharSequence charSequence) {
            return this.f27755f.j(charSequence);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding lowerCase() {
            return this.f27755f.lowerCase().withSeparator(this.f27756g, this.f27757h);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding omitPadding() {
            return this.f27755f.omitPadding().withSeparator(this.f27756g, this.f27757h);
        }

        public String toString() {
            return this.f27755f + ".withSeparator(\"" + this.f27756g + "\", " + this.f27757h + ")";
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding upperCase() {
            return this.f27755f.upperCase().withSeparator(this.f27756g, this.f27757h);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding withPadChar(char c10) {
            return this.f27755f.withPadChar(c10).withSeparator(this.f27756g, this.f27757h);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding withSeparator(String str, int i10) {
            throw new UnsupportedOperationException("Already have a separator");
        }
    }

    private static class j extends BaseEncoding {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final f f27758f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Character f27759g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile BaseEncoding f27760h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile BaseEncoding f27761i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private volatile BaseEncoding f27762j;

        class a extends OutputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f27763a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f27764b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f27765c = 0;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Writer f27766e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ j f27767f;

            a(j jVar, Writer writer) {
                this.f27766e = writer;
                this.f27767f = jVar;
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                int i10 = this.f27764b;
                if (i10 > 0) {
                    int i11 = this.f27763a;
                    f fVar = this.f27767f.f27758f;
                    this.f27766e.write(fVar.e((i11 << (fVar.f27748d - i10)) & fVar.f27747c));
                    this.f27765c++;
                    if (this.f27767f.f27759g != null) {
                        while (true) {
                            int i12 = this.f27765c;
                            j jVar = this.f27767f;
                            if (i12 % jVar.f27758f.f27749e == 0) {
                                break;
                            }
                            this.f27766e.write(jVar.f27759g.charValue());
                            this.f27765c++;
                        }
                    }
                }
                this.f27766e.close();
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                this.f27766e.flush();
            }

            @Override // java.io.OutputStream
            public void write(int i10) throws IOException {
                this.f27763a = (i10 & 255) | (this.f27763a << 8);
                this.f27764b += 8;
                while (true) {
                    int i11 = this.f27764b;
                    f fVar = this.f27767f.f27758f;
                    int i12 = fVar.f27748d;
                    if (i11 < i12) {
                        return;
                    }
                    this.f27766e.write(fVar.e((this.f27763a >> (i11 - i12)) & fVar.f27747c));
                    this.f27765c++;
                    this.f27764b -= this.f27767f.f27758f.f27748d;
                }
            }
        }

        j(String str, String str2, Character ch) {
            this(new f(str, str2.toCharArray()), ch);
        }

        @Override // com.google.common.io.BaseEncoding
        int b(byte[] bArr, CharSequence charSequence) throws DecodingException {
            f fVar;
            Preconditions.checkNotNull(bArr);
            CharSequence charSequenceJ = j(charSequence);
            if (!this.f27758f.i(charSequenceJ.length())) {
                throw new DecodingException("Invalid input length " + charSequenceJ.length());
            }
            int i10 = 0;
            int i11 = 0;
            while (i10 < charSequenceJ.length()) {
                long jD = 0;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    fVar = this.f27758f;
                    if (i12 >= fVar.f27749e) {
                        break;
                    }
                    jD <<= fVar.f27748d;
                    if (i10 + i12 < charSequenceJ.length()) {
                        jD |= (long) this.f27758f.d(charSequenceJ.charAt(i13 + i10));
                        i13++;
                    }
                    i12++;
                }
                int i14 = fVar.f27750f;
                int i15 = (i14 * 8) - (i13 * fVar.f27748d);
                int i16 = (i14 - 1) * 8;
                while (i16 >= i15) {
                    bArr[i11] = (byte) ((jD >>> i16) & 255);
                    i16 -= 8;
                    i11++;
                }
                i10 += this.f27758f.f27749e;
            }
            return i11;
        }

        @Override // com.google.common.io.BaseEncoding
        void c(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            Preconditions.checkNotNull(appendable);
            Preconditions.checkPositionIndexes(i10, i10 + i11, bArr.length);
            int i12 = 0;
            while (i12 < i11) {
                k(appendable, bArr, i10 + i12, Math.min(this.f27758f.f27750f, i11 - i12));
                i12 += this.f27758f.f27750f;
            }
        }

        @Override // com.google.common.io.BaseEncoding
        public boolean canDecode(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            CharSequence charSequenceJ = j(charSequence);
            if (!this.f27758f.i(charSequenceJ.length())) {
                return false;
            }
            for (int i10 = 0; i10 < charSequenceJ.length(); i10++) {
                if (!this.f27758f.b(charSequenceJ.charAt(i10))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.io.BaseEncoding
        public InputStream decodingStream(Reader reader) {
            Preconditions.checkNotNull(reader);
            return new b(this, reader);
        }

        @Override // com.google.common.io.BaseEncoding
        public OutputStream encodingStream(Writer writer) {
            Preconditions.checkNotNull(writer);
            return new a(this, writer);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return this.f27758f.equals(jVar.f27758f) && Objects.equals(this.f27759g, jVar.f27759g);
        }

        @Override // com.google.common.io.BaseEncoding
        int f(int i10) {
            return (int) (((((long) this.f27758f.f27748d) * ((long) i10)) + 7) / 8);
        }

        @Override // com.google.common.io.BaseEncoding
        int g(int i10) {
            f fVar = this.f27758f;
            return fVar.f27749e * IntMath.divide(i10, fVar.f27750f, RoundingMode.CEILING);
        }

        public int hashCode() {
            return this.f27758f.hashCode() ^ Objects.hashCode(this.f27759g);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding ignoreCase() {
            BaseEncoding baseEncodingL = this.f27762j;
            if (baseEncodingL == null) {
                f fVarH = this.f27758f.h();
                baseEncodingL = fVarH == this.f27758f ? this : l(fVarH, this.f27759g);
                this.f27762j = baseEncodingL;
            }
            return baseEncodingL;
        }

        @Override // com.google.common.io.BaseEncoding
        CharSequence j(CharSequence charSequence) {
            Preconditions.checkNotNull(charSequence);
            Character ch = this.f27759g;
            if (ch == null) {
                return charSequence;
            }
            char cCharValue = ch.charValue();
            int length = charSequence.length() - 1;
            while (length >= 0 && charSequence.charAt(length) == cCharValue) {
                length--;
            }
            return charSequence.subSequence(0, length + 1);
        }

        void k(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
            Preconditions.checkNotNull(appendable);
            Preconditions.checkPositionIndexes(i10, i10 + i11, bArr.length);
            int i12 = 0;
            Preconditions.checkArgument(i11 <= this.f27758f.f27750f);
            long j10 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                j10 = (j10 | ((long) (bArr[i10 + i13] & 255))) << 8;
            }
            int i14 = ((i11 + 1) * 8) - this.f27758f.f27748d;
            while (i12 < i11 * 8) {
                f fVar = this.f27758f;
                appendable.append(fVar.e(((int) (j10 >>> (i14 - i12))) & fVar.f27747c));
                i12 += this.f27758f.f27748d;
            }
            if (this.f27759g != null) {
                while (i12 < this.f27758f.f27750f * 8) {
                    appendable.append(this.f27759g.charValue());
                    i12 += this.f27758f.f27748d;
                }
            }
        }

        BaseEncoding l(f fVar, Character ch) {
            return new j(fVar, ch);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding lowerCase() {
            BaseEncoding baseEncodingL = this.f27761i;
            if (baseEncodingL == null) {
                f fVarJ = this.f27758f.j();
                baseEncodingL = fVarJ == this.f27758f ? this : l(fVarJ, this.f27759g);
                this.f27761i = baseEncodingL;
            }
            return baseEncodingL;
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding omitPadding() {
            return this.f27759g == null ? this : l(this.f27758f, null);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            sb2.append(this.f27758f);
            if (8 % this.f27758f.f27748d != 0) {
                if (this.f27759g == null) {
                    sb2.append(".omitPadding()");
                } else {
                    sb2.append(".withPadChar('");
                    sb2.append(this.f27759g);
                    sb2.append("')");
                }
            }
            return sb2.toString();
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding upperCase() {
            BaseEncoding baseEncodingL = this.f27760h;
            if (baseEncodingL == null) {
                f fVarK = this.f27758f.k();
                baseEncodingL = fVarK == this.f27758f ? this : l(fVarK, this.f27759g);
                this.f27760h = baseEncodingL;
            }
            return baseEncodingL;
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding withPadChar(char c10) {
            Character ch;
            return (8 % this.f27758f.f27748d == 0 || ((ch = this.f27759g) != null && ch.charValue() == c10)) ? this : l(this.f27758f, Character.valueOf(c10));
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding withSeparator(String str, int i10) {
            for (int i11 = 0; i11 < str.length(); i11++) {
                Preconditions.checkArgument(!this.f27758f.matches(str.charAt(i11)), "Separator (%s) cannot contain alphabet characters", str);
            }
            Character ch = this.f27759g;
            if (ch != null) {
                Preconditions.checkArgument(str.indexOf(ch.charValue()) < 0, "Separator (%s) cannot contain padding character", str);
            }
            return new i(this, str, i10);
        }

        j(f fVar, Character ch) {
            this.f27758f = (f) Preconditions.checkNotNull(fVar);
            Preconditions.checkArgument(ch == null || !fVar.matches(ch.charValue()), "Padding character %s was already in alphabet", ch);
            this.f27759g = ch;
        }

        class b extends InputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f27768a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f27769b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f27770c = 0;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            boolean f27771e = false;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Reader f27772f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ j f27773g;

            b(j jVar, Reader reader) {
                this.f27772f = reader;
                this.f27773g = jVar;
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.f27772f.close();
            }

            /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
            
                throw new com.google.common.io.BaseEncoding.DecodingException("Padding cannot start at index " + r4.f27770c);
             */
            @Override // java.io.InputStream
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public int read() throws java.io.IOException {
                /*
                    r4 = this;
                L0:
                    java.io.Reader r0 = r4.f27772f
                    int r0 = r0.read()
                    r1 = -1
                    if (r0 != r1) goto L34
                    boolean r0 = r4.f27771e
                    if (r0 != 0) goto L33
                    com.google.common.io.BaseEncoding$j r0 = r4.f27773g
                    com.google.common.io.BaseEncoding$f r0 = r0.f27758f
                    int r2 = r4.f27770c
                    boolean r0 = r0.i(r2)
                    if (r0 == 0) goto L1a
                    goto L33
                L1a:
                    com.google.common.io.BaseEncoding$DecodingException r0 = new com.google.common.io.BaseEncoding$DecodingException
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>()
                    java.lang.String r2 = "Invalid input length "
                    r1.append(r2)
                    int r2 = r4.f27770c
                    r1.append(r2)
                    java.lang.String r1 = r1.toString()
                    r0.<init>(r1)
                    throw r0
                L33:
                    return r1
                L34:
                    int r1 = r4.f27770c
                    r2 = 1
                    int r1 = r1 + r2
                    r4.f27770c = r1
                    char r0 = (char) r0
                    com.google.common.io.BaseEncoding$j r1 = r4.f27773g
                    java.lang.Character r1 = r1.f27759g
                    if (r1 == 0) goto L78
                    char r1 = r1.charValue()
                    if (r1 != r0) goto L78
                    boolean r0 = r4.f27771e
                    if (r0 != 0) goto L75
                    int r0 = r4.f27770c
                    if (r0 == r2) goto L5c
                    com.google.common.io.BaseEncoding$j r1 = r4.f27773g
                    com.google.common.io.BaseEncoding$f r1 = r1.f27758f
                    int r0 = r0 + (-1)
                    boolean r0 = r1.i(r0)
                    if (r0 == 0) goto L5c
                    goto L75
                L5c:
                    com.google.common.io.BaseEncoding$DecodingException r0 = new com.google.common.io.BaseEncoding$DecodingException
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>()
                    java.lang.String r2 = "Padding cannot start at index "
                    r1.append(r2)
                    int r2 = r4.f27770c
                    r1.append(r2)
                    java.lang.String r1 = r1.toString()
                    r0.<init>(r1)
                    throw r0
                L75:
                    r4.f27771e = r2
                    goto L0
                L78:
                    boolean r1 = r4.f27771e
                    if (r1 != 0) goto La4
                    int r1 = r4.f27768a
                    com.google.common.io.BaseEncoding$j r2 = r4.f27773g
                    com.google.common.io.BaseEncoding$f r2 = r2.f27758f
                    int r3 = r2.f27748d
                    int r1 = r1 << r3
                    r4.f27768a = r1
                    int r0 = r2.d(r0)
                    r0 = r0 | r1
                    r4.f27768a = r0
                    int r1 = r4.f27769b
                    com.google.common.io.BaseEncoding$j r2 = r4.f27773g
                    com.google.common.io.BaseEncoding$f r2 = r2.f27758f
                    int r2 = r2.f27748d
                    int r1 = r1 + r2
                    r4.f27769b = r1
                    r2 = 8
                    if (r1 < r2) goto L0
                    int r1 = r1 - r2
                    r4.f27769b = r1
                    int r0 = r0 >> r1
                    r0 = r0 & 255(0xff, float:3.57E-43)
                    return r0
                La4:
                    com.google.common.io.BaseEncoding$DecodingException r1 = new com.google.common.io.BaseEncoding$DecodingException
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    r2.<init>()
                    java.lang.String r3 = "Expected padding character but found '"
                    r2.append(r3)
                    r2.append(r0)
                    java.lang.String r0 = "' at index "
                    r2.append(r0)
                    int r0 = r4.f27770c
                    r2.append(r0)
                    java.lang.String r0 = r2.toString()
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.common.io.BaseEncoding.j.b.read():int");
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = i11 + i10;
                Preconditions.checkPositionIndexes(i10, i12, bArr.length);
                int i13 = i10;
                while (i13 < i12) {
                    int i14 = read();
                    if (i14 == -1) {
                        int i15 = i13 - i10;
                        if (i15 == 0) {
                            return -1;
                        }
                        return i15;
                    }
                    bArr[i13] = (byte) i14;
                    i13++;
                }
                return i13 - i10;
            }
        }
    }

    static {
        Character chValueOf = Character.valueOf(D5.T);
        f27728a = new h("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", chValueOf);
        f27729b = new h("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", chValueOf);
        f27730c = new j("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", chValueOf);
        f27731d = new j("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", chValueOf);
        f27732e = new g("base16()", "0123456789ABCDEF");
    }

    BaseEncoding() {
    }

    public static BaseEncoding base16() {
        return f27732e;
    }

    public static BaseEncoding base32() {
        return f27730c;
    }

    public static BaseEncoding base32Hex() {
        return f27731d;
    }

    public static BaseEncoding base64() {
        return f27728a;
    }

    public static BaseEncoding base64Url() {
        return f27729b;
    }

    private static byte[] d(byte[] bArr, int i10) {
        if (i10 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return bArr2;
    }

    static Reader e(Reader reader, String str) {
        Preconditions.checkNotNull(reader);
        Preconditions.checkNotNull(str);
        return new c(reader, str);
    }

    static Appendable h(Appendable appendable, String str, int i10) {
        Preconditions.checkNotNull(appendable);
        Preconditions.checkNotNull(str);
        Preconditions.checkArgument(i10 > 0);
        return new d(i10, appendable, str);
    }

    static Writer i(Writer writer, String str, int i10) {
        return new e(h(writer, str, i10), writer);
    }

    final byte[] a(CharSequence charSequence) {
        CharSequence charSequenceJ = j(charSequence);
        byte[] bArr = new byte[f(charSequenceJ.length())];
        return d(bArr, b(bArr, charSequenceJ));
    }

    abstract int b(byte[] bArr, CharSequence charSequence);

    abstract void c(Appendable appendable, byte[] bArr, int i10, int i11);

    public abstract boolean canDecode(CharSequence charSequence);

    public final byte[] decode(CharSequence charSequence) {
        try {
            return a(charSequence);
        } catch (DecodingException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final ByteSource decodingSource(CharSource charSource) {
        Preconditions.checkNotNull(charSource);
        return new b(this, charSource);
    }

    public abstract InputStream decodingStream(Reader reader);

    public String encode(byte[] bArr) {
        return encode(bArr, 0, bArr.length);
    }

    public final com.google.common.io.e encodingSink(com.google.common.io.g gVar) {
        Preconditions.checkNotNull(gVar);
        return new a(this, gVar);
    }

    public abstract OutputStream encodingStream(Writer writer);

    abstract int f(int i10);

    abstract int g(int i10);

    public abstract BaseEncoding ignoreCase();

    CharSequence j(CharSequence charSequence) {
        return (CharSequence) Preconditions.checkNotNull(charSequence);
    }

    public abstract BaseEncoding lowerCase();

    public abstract BaseEncoding omitPadding();

    public abstract BaseEncoding upperCase();

    public abstract BaseEncoding withPadChar(char c10);

    public abstract BaseEncoding withSeparator(String str, int i10);

    class c extends Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Reader f27737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f27738b;

        c(Reader reader, String str) {
            this.f27737a = reader;
            this.f27738b = str;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f27737a.close();
        }

        @Override // java.io.Reader
        public int read() throws IOException {
            int i10;
            do {
                i10 = this.f27737a.read();
                if (i10 == -1) {
                    break;
                }
            } while (this.f27738b.indexOf((char) i10) >= 0);
            return i10;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i10, int i11) throws IOException {
            throw new UnsupportedOperationException();
        }
    }

    public final String encode(byte[] bArr, int i10, int i11) {
        Preconditions.checkPositionIndexes(i10, i10 + i11, bArr.length);
        StringBuilder sb2 = new StringBuilder(g(i11));
        try {
            c(sb2, bArr, i10, i11);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    class d implements Appendable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f27740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Appendable f27741c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f27742e;

        d(int i10, Appendable appendable, String str) {
            this.f27740b = i10;
            this.f27741c = appendable;
            this.f27742e = str;
            this.f27739a = i10;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c10) throws IOException {
            if (this.f27739a == 0) {
                this.f27741c.append(this.f27742e);
                this.f27739a = this.f27740b;
            }
            this.f27741c.append(c10);
            this.f27739a--;
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i10, int i11) {
            throw new UnsupportedOperationException();
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            throw new UnsupportedOperationException();
        }
    }
}
