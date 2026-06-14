package qd;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f82017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okio.e f82018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f82019c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f82020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f82021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f82022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f82023h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f82024i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f82025j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f82026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f82027l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Buffer f82028m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Buffer f82029n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f82030o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final byte[] f82031p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Buffer.a f82032q;

    public interface a {
        void onReadClose(int i10, @NotNull String str);

        void onReadMessage(@NotNull String str) throws IOException;

        void onReadMessage(@NotNull ByteString byteString) throws IOException;

        void onReadPing(@NotNull ByteString byteString);

        void onReadPong(@NotNull ByteString byteString);
    }

    public d(boolean z10, @NotNull okio.e source, @NotNull a frameCallback, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(frameCallback, "frameCallback");
        this.f82017a = z10;
        this.f82018b = source;
        this.f82019c = frameCallback;
        this.f82020e = z11;
        this.f82021f = z12;
        this.f82028m = new Buffer();
        this.f82029n = new Buffer();
        this.f82031p = z10 ? null : new byte[4];
        this.f82032q = z10 ? null : new Buffer.a();
    }

    private final void d() throws IOException {
        short s10;
        String utf8;
        long j10 = this.f82024i;
        if (j10 > 0) {
            this.f82018b.readFully(this.f82028m, j10);
            if (!this.f82017a) {
                Buffer buffer = this.f82028m;
                Buffer.a aVar = this.f82032q;
                Intrinsics.checkNotNull(aVar);
                buffer.readAndWriteUnsafe(aVar);
                this.f82032q.seek(0L);
                c cVar = c.f82016a;
                Buffer.a aVar2 = this.f82032q;
                byte[] bArr = this.f82031p;
                Intrinsics.checkNotNull(bArr);
                cVar.toggleMask(aVar2, bArr);
                this.f82032q.close();
            }
        }
        switch (this.f82023h) {
            case 8:
                long size = this.f82028m.size();
                if (size == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (size != 0) {
                    s10 = this.f82028m.readShort();
                    utf8 = this.f82028m.readUtf8();
                    String strCloseCodeExceptionMessage = c.f82016a.closeCodeExceptionMessage(s10);
                    if (strCloseCodeExceptionMessage != null) {
                        throw new ProtocolException(strCloseCodeExceptionMessage);
                    }
                } else {
                    s10 = 1005;
                    utf8 = "";
                }
                this.f82019c.onReadClose(s10, utf8);
                this.f82022g = true;
                return;
            case 9:
                this.f82019c.onReadPing(this.f82028m.readByteString());
                return;
            case 10:
                this.f82019c.onReadPong(this.f82028m.readByteString());
                return;
            default:
                throw new ProtocolException(Intrinsics.stringPlus("Unknown control opcode: ", Util.toHexString(this.f82023h)));
        }
    }

    private final void h() throws IOException {
        boolean z10;
        if (this.f82022g) {
            throw new IOException("closed");
        }
        long jTimeoutNanos = this.f82018b.timeout().timeoutNanos();
        this.f82018b.timeout().clearTimeout();
        try {
            int iAnd = Util.and(this.f82018b.readByte(), 255);
            this.f82018b.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            int i10 = iAnd & 15;
            this.f82023h = i10;
            boolean z11 = (iAnd & 128) != 0;
            this.f82025j = z11;
            boolean z12 = (iAnd & 8) != 0;
            this.f82026k = z12;
            if (z12 && !z11) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z13 = (iAnd & 64) != 0;
            if (i10 == 1 || i10 == 2) {
                if (!z13) {
                    z10 = false;
                } else {
                    if (!this.f82020e) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z10 = true;
                }
                this.f82027l = z10;
            } else if (z13) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iAnd & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iAnd & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int iAnd2 = Util.and(this.f82018b.readByte(), 255);
            boolean z14 = (iAnd2 & 128) != 0;
            if (z14 == this.f82017a) {
                throw new ProtocolException(this.f82017a ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j10 = iAnd2 & 127;
            this.f82024i = j10;
            if (j10 == 126) {
                this.f82024i = Util.and(this.f82018b.readShort(), 65535);
            } else if (j10 == 127) {
                long j11 = this.f82018b.readLong();
                this.f82024i = j11;
                if (j11 < 0) {
                    throw new ProtocolException("Frame length 0x" + Util.toHexString(this.f82024i) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f82026k && this.f82024i > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z14) {
                okio.e eVar = this.f82018b;
                byte[] bArr = this.f82031p;
                Intrinsics.checkNotNull(bArr);
                eVar.readFully(bArr);
            }
        } catch (Throwable th) {
            this.f82018b.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private final void k() throws IOException {
        while (!this.f82022g) {
            long j10 = this.f82024i;
            if (j10 > 0) {
                this.f82018b.readFully(this.f82029n, j10);
                if (!this.f82017a) {
                    Buffer buffer = this.f82029n;
                    Buffer.a aVar = this.f82032q;
                    Intrinsics.checkNotNull(aVar);
                    buffer.readAndWriteUnsafe(aVar);
                    this.f82032q.seek(this.f82029n.size() - this.f82024i);
                    c cVar = c.f82016a;
                    Buffer.a aVar2 = this.f82032q;
                    byte[] bArr = this.f82031p;
                    Intrinsics.checkNotNull(bArr);
                    cVar.toggleMask(aVar2, bArr);
                    this.f82032q.close();
                }
            }
            if (this.f82025j) {
                return;
            }
            m();
            if (this.f82023h != 0) {
                throw new ProtocolException(Intrinsics.stringPlus("Expected continuation opcode. Got: ", Util.toHexString(this.f82023h)));
            }
        }
        throw new IOException("closed");
    }

    private final void l() throws IOException {
        int i10 = this.f82023h;
        if (i10 != 1 && i10 != 2) {
            throw new ProtocolException(Intrinsics.stringPlus("Unknown opcode: ", Util.toHexString(i10)));
        }
        k();
        if (this.f82027l) {
            b bVar = this.f82030o;
            if (bVar == null) {
                bVar = new b(this.f82021f);
                this.f82030o = bVar;
            }
            bVar.inflate(this.f82029n);
        }
        if (i10 == 1) {
            this.f82019c.onReadMessage(this.f82029n.readUtf8());
        } else {
            this.f82019c.onReadMessage(this.f82029n.readByteString());
        }
    }

    private final void m() throws IOException {
        while (!this.f82022g) {
            h();
            if (!this.f82026k) {
                return;
            } else {
                d();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b bVar = this.f82030o;
        if (bVar == null) {
            return;
        }
        bVar.close();
    }

    @NotNull
    public final okio.e getSource() {
        return this.f82018b;
    }

    public final void processNextFrame() throws IOException {
        h();
        if (this.f82026k) {
            d();
        } else {
            l();
        }
    }
}
