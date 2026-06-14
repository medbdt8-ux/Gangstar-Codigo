package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class m implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f81209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RealBufferedSource f81210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Inflater f81211c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f81212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CRC32 f81213f;

    public m(@NotNull z source) {
        Intrinsics.checkNotNullParameter(source, "source");
        RealBufferedSource realBufferedSource = new RealBufferedSource(source);
        this.f81210b = realBufferedSource;
        Inflater inflater = new Inflater(true);
        this.f81211c = inflater;
        this.f81212e = new n((e) realBufferedSource, inflater);
        this.f81213f = new CRC32();
    }

    private final void a(String str, int i10, int i11) throws IOException {
        if (i11 == i10) {
            return;
        }
        throw new IOException(str + ": actual 0x" + kotlin.text.j.padStart(SegmentedByteString.toHexString(i11), 8, '0') + " != expected 0x" + kotlin.text.j.padStart(SegmentedByteString.toHexString(i10), 8, '0'));
    }

    private final void d() throws IOException {
        this.f81210b.require(10L);
        byte b10 = this.f81210b.f81116b.getByte(3L);
        boolean z10 = ((b10 >> 1) & 1) == 1;
        if (z10) {
            i(this.f81210b.f81116b, 0L, 10L);
        }
        a("ID1ID2", 8075, this.f81210b.readShort());
        this.f81210b.skip(8L);
        if (((b10 >> 2) & 1) == 1) {
            this.f81210b.require(2L);
            if (z10) {
                i(this.f81210b.f81116b, 0L, 2L);
            }
            long shortLe = this.f81210b.f81116b.readShortLe() & 65535;
            this.f81210b.require(shortLe);
            if (z10) {
                i(this.f81210b.f81116b, 0L, shortLe);
            }
            this.f81210b.skip(shortLe);
        }
        if (((b10 >> 3) & 1) == 1) {
            long jIndexOf = this.f81210b.indexOf((byte) 0);
            if (jIndexOf == -1) {
                throw new EOFException();
            }
            if (z10) {
                i(this.f81210b.f81116b, 0L, jIndexOf + 1);
            }
            this.f81210b.skip(jIndexOf + 1);
        }
        if (((b10 >> 4) & 1) == 1) {
            long jIndexOf2 = this.f81210b.indexOf((byte) 0);
            if (jIndexOf2 == -1) {
                throw new EOFException();
            }
            if (z10) {
                i(this.f81210b.f81116b, 0L, jIndexOf2 + 1);
            }
            this.f81210b.skip(jIndexOf2 + 1);
        }
        if (z10) {
            a("FHCRC", this.f81210b.readShortLe(), (short) this.f81213f.getValue());
            this.f81213f.reset();
        }
    }

    private final void h() throws IOException {
        a("CRC", this.f81210b.readIntLe(), (int) this.f81213f.getValue());
        a("ISIZE", this.f81210b.readIntLe(), (int) this.f81211c.getBytesWritten());
    }

    private final void i(Buffer buffer, long j10, long j11) {
        w wVar = buffer.f81060a;
        Intrinsics.checkNotNull(wVar);
        while (true) {
            int i10 = wVar.f81234c;
            int i11 = wVar.f81233b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
        }
        while (j11 > 0) {
            int i12 = (int) (((long) wVar.f81233b) + j10);
            int iMin = (int) Math.min(wVar.f81234c - i12, j11);
            this.f81213f.update(wVar.f81232a, i12, iMin);
            j11 -= (long) iMin;
            wVar = wVar.f81237f;
            Intrinsics.checkNotNull(wVar);
            j10 = 0;
        }
    }

    @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f81212e.close();
    }

    @Override // okio.z
    public long read(@NotNull Buffer sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        if (this.f81209a == 0) {
            d();
            this.f81209a = (byte) 1;
        }
        if (this.f81209a == 1) {
            long size = sink.size();
            long j11 = this.f81212e.read(sink, j10);
            if (j11 != -1) {
                i(sink, size, j11);
                return j11;
            }
            this.f81209a = (byte) 2;
        }
        if (this.f81209a == 2) {
            h();
            this.f81209a = (byte) 3;
            if (!this.f81210b.exhausted()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // okio.z
    @NotNull
    public a0 timeout() {
        return this.f81210b.timeout();
    }
}
