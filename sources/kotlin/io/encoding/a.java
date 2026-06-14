package kotlin.io.encoding;

import java.io.IOException;
import java.io.InputStream;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f77814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Base64 f77815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f77816c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f77817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f77818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f77819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f77820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f77821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f77822j;

    public a(@NotNull InputStream input, @NotNull Base64 base64) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(base64, "base64");
        this.f77814a = input;
        this.f77815b = base64;
        this.f77818f = new byte[1];
        this.f77819g = new byte[1024];
        this.f77820h = new byte[1024];
    }

    private final void a(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = this.f77820h;
        int i12 = this.f77821i;
        n.copyInto(bArr2, bArr, i10, i12, i12 + i11);
        this.f77821i += i11;
        k();
    }

    private final int b(byte[] bArr, int i10, int i11, int i12) {
        int i13 = this.f77822j;
        this.f77822j = i13 + this.f77815b.decodeIntoByteArray(this.f77819g, this.f77820h, i13, 0, i12);
        int iMin = Math.min(d(), i11 - i10);
        a(bArr, i10, iMin);
        l();
        return iMin;
    }

    private final int d() {
        return this.f77822j - this.f77821i;
    }

    private final int e(int i10) throws IOException {
        this.f77819g[i10] = 61;
        if ((i10 & 3) != 2) {
            return i10 + 1;
        }
        int iH = h();
        if (iH >= 0) {
            this.f77819g[i10 + 1] = (byte) iH;
        }
        return i10 + 2;
    }

    private final int h() throws IOException {
        int i10;
        if (!this.f77815b.isMimeScheme$kotlin_stdlib()) {
            return this.f77814a.read();
        }
        do {
            i10 = this.f77814a.read();
            if (i10 == -1) {
                break;
            }
        } while (!Base64Kt.isInMimeAlphabet(i10));
        return i10;
    }

    private final void k() {
        if (this.f77821i == this.f77822j) {
            this.f77821i = 0;
            this.f77822j = 0;
        }
    }

    private final void l() {
        byte[] bArr = this.f77820h;
        int length = bArr.length;
        int i10 = this.f77822j;
        if ((this.f77819g.length / 4) * 3 > length - i10) {
            n.copyInto(bArr, bArr, 0, this.f77821i, i10);
            this.f77822j -= this.f77821i;
            this.f77821i = 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f77816c) {
            return;
        }
        this.f77816c = true;
        this.f77814a.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i10 = this.f77821i;
        if (i10 < this.f77822j) {
            int i11 = this.f77820h[i10] & 255;
            this.f77821i = i10 + 1;
            k();
            return i11;
        }
        int i12 = read(this.f77818f, 0, 1);
        if (i12 == -1) {
            return -1;
        }
        if (i12 == 1) {
            return this.f77818f[0] & 255;
        }
        throw new IllegalStateException("Unreachable");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        if (r3 != r11) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        if (r4 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007e, code lost:
    
        return r3 - r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return -1;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int read(@org.jetbrains.annotations.NotNull byte[] r10, int r11, int r12) throws java.io.IOException {
        /*
            r9 = this;
            java.lang.String r0 = "destination"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            if (r11 < 0) goto L87
            if (r12 < 0) goto L87
            int r0 = r11 + r12
            int r1 = r10.length
            if (r0 > r1) goto L87
            boolean r1 = r9.f77816c
            if (r1 != 0) goto L7f
            boolean r1 = r9.f77817e
            r2 = -1
            if (r1 == 0) goto L18
            return r2
        L18:
            r1 = 0
            if (r12 != 0) goto L1c
            return r1
        L1c:
            int r3 = r9.d()
            if (r3 < r12) goto L26
            r9.a(r10, r11, r12)
            return r12
        L26:
            int r3 = r9.d()
            int r12 = r12 - r3
            int r12 = r12 + 2
            int r12 = r12 / 3
            int r12 = r12 * 4
            r3 = r11
        L32:
            boolean r4 = r9.f77817e
            if (r4 != 0) goto L77
            if (r12 <= 0) goto L77
            byte[] r4 = r9.f77819g
            int r4 = r4.length
            int r4 = java.lang.Math.min(r4, r12)
            r5 = r1
        L40:
            boolean r6 = r9.f77817e
            if (r6 != 0) goto L63
            if (r5 >= r4) goto L63
            int r6 = r9.h()
            r7 = 1
            if (r6 == r2) goto L60
            r8 = 61
            if (r6 == r8) goto L59
            byte[] r7 = r9.f77819g
            byte r6 = (byte) r6
            r7[r5] = r6
            int r5 = r5 + 1
            goto L40
        L59:
            int r5 = r9.e(r5)
            r9.f77817e = r7
            goto L40
        L60:
            r9.f77817e = r7
            goto L40
        L63:
            if (r6 != 0) goto L70
            if (r5 != r4) goto L68
            goto L70
        L68:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Check failed."
            r10.<init>(r11)
            throw r10
        L70:
            int r12 = r12 - r5
            int r4 = r9.b(r10, r3, r0, r5)
            int r3 = r3 + r4
            goto L32
        L77:
            if (r3 != r11) goto L7c
            if (r4 == 0) goto L7c
            goto L7e
        L7c:
            int r2 = r3 - r11
        L7e:
            return r2
        L7f:
            java.io.IOException r10 = new java.io.IOException
            java.lang.String r11 = "The input stream is closed."
            r10.<init>(r11)
            throw r10
        L87:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "offset: "
            r1.append(r2)
            r1.append(r11)
            java.lang.String r11 = ", length: "
            r1.append(r11)
            r1.append(r12)
            java.lang.String r11 = ", buffer size: "
            r1.append(r11)
            int r10 = r10.length
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.a.read(byte[], int, int):int");
    }
}
