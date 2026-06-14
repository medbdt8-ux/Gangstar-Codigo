package kotlin.io.encoding;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class b extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f77823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Base64 f77824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f77825c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f77826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f77827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f77828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f77829h;

    public b(@NotNull OutputStream output, @NotNull Base64 base64) {
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(base64, "base64");
        this.f77823a = output;
        this.f77824b = base64;
        this.f77826e = base64.isMimeScheme$kotlin_stdlib() ? base64.getMimeLineLength$kotlin_stdlib() : -1;
        this.f77827f = new byte[1024];
        this.f77828g = new byte[3];
    }

    private final void d() throws IOException {
        if (this.f77825c) {
            throw new IOException("The output stream is closed.");
        }
    }

    private final int e(byte[] bArr, int i10, int i11) {
        int iMin = Math.min(3 - this.f77829h, i11 - i10);
        n.copyInto(bArr, this.f77828g, this.f77829h, i10, i10 + iMin);
        int i12 = this.f77829h + iMin;
        this.f77829h = i12;
        if (i12 == 3) {
            h();
        }
        return iMin;
    }

    private final void h() {
        if (i(this.f77828g, 0, this.f77829h) != 4) {
            throw new IllegalStateException("Check failed.");
        }
        this.f77829h = 0;
    }

    private final int i(byte[] bArr, int i10, int i11) throws IOException {
        int iEncodeIntoByteArray = this.f77824b.encodeIntoByteArray(bArr, this.f77827f, 0, i10, i11);
        if (this.f77826e == 0) {
            this.f77823a.write(Base64.f77794f.getMimeLineSeparatorSymbols$kotlin_stdlib());
            this.f77826e = this.f77824b.getMimeLineLength$kotlin_stdlib();
            if (iEncodeIntoByteArray > this.f77824b.getMimeLineLength$kotlin_stdlib()) {
                throw new IllegalStateException("Check failed.");
            }
        }
        this.f77823a.write(this.f77827f, 0, iEncodeIntoByteArray);
        this.f77826e -= iEncodeIntoByteArray;
        return iEncodeIntoByteArray;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f77825c) {
            return;
        }
        this.f77825c = true;
        if (this.f77829h != 0) {
            h();
        }
        this.f77823a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        d();
        this.f77823a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        d();
        byte[] bArr = this.f77828g;
        int i11 = this.f77829h;
        int i12 = i11 + 1;
        this.f77829h = i12;
        bArr[i11] = (byte) i10;
        if (i12 == 3) {
            h();
        }
    }

    @Override // java.io.OutputStream
    public void write(@NotNull byte[] source, int i10, int i11) throws IOException {
        int i12;
        Intrinsics.checkNotNullParameter(source, "source");
        d();
        if (i10 < 0 || i11 < 0 || (i12 = i10 + i11) > source.length) {
            throw new IndexOutOfBoundsException("offset: " + i10 + ", length: " + i11 + ", source size: " + source.length);
        }
        if (i11 == 0) {
            return;
        }
        int i13 = this.f77829h;
        if (i13 < 3) {
            if (i13 != 0) {
                i10 += e(source, i10, i12);
                if (this.f77829h != 0) {
                    return;
                }
            }
            while (i10 + 3 <= i12) {
                int iMin = Math.min((this.f77824b.isMimeScheme$kotlin_stdlib() ? this.f77826e : this.f77827f.length) / 4, (i12 - i10) / 3);
                int i14 = (iMin * 3) + i10;
                if (i(source, i10, i14) != iMin * 4) {
                    throw new IllegalStateException("Check failed.");
                }
                i10 = i14;
            }
            n.copyInto(source, this.f77828g, 0, i10, i12);
            this.f77829h = i12 - i10;
            return;
        }
        throw new IllegalStateException("Check failed.");
    }
}
