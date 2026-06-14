package qd;

import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f82033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okio.d f82034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Random f82035c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f82036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f82037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f82038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Buffer f82039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Buffer f82040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f82041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f82042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final byte[] f82043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Buffer.a f82044m;

    public e(boolean z10, @NotNull okio.d sink, @NotNull Random random, boolean z11, boolean z12, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(random, "random");
        this.f82033a = z10;
        this.f82034b = sink;
        this.f82035c = random;
        this.f82036e = z11;
        this.f82037f = z12;
        this.f82038g = j10;
        this.f82039h = new Buffer();
        this.f82040i = sink.getBuffer();
        this.f82043l = z10 ? new byte[4] : null;
        this.f82044m = z10 ? new Buffer.a() : null;
    }

    private final void a(int i10, ByteString byteString) throws IOException {
        if (this.f82041j) {
            throw new IOException("closed");
        }
        int size = byteString.size();
        if (size > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.f82040i.writeByte(i10 | 128);
        if (this.f82033a) {
            this.f82040i.writeByte(size | 128);
            Random random = this.f82035c;
            byte[] bArr = this.f82043l;
            Intrinsics.checkNotNull(bArr);
            random.nextBytes(bArr);
            this.f82040i.write(this.f82043l);
            if (size > 0) {
                long size2 = this.f82040i.size();
                this.f82040i.write(byteString);
                Buffer buffer = this.f82040i;
                Buffer.a aVar = this.f82044m;
                Intrinsics.checkNotNull(aVar);
                buffer.readAndWriteUnsafe(aVar);
                this.f82044m.seek(size2);
                c.f82016a.toggleMask(this.f82044m, this.f82043l);
                this.f82044m.close();
            }
        } else {
            this.f82040i.writeByte(size);
            this.f82040i.write(byteString);
        }
        this.f82034b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        a aVar = this.f82042k;
        if (aVar == null) {
            return;
        }
        aVar.close();
    }

    @NotNull
    public final Random getRandom() {
        return this.f82035c;
    }

    @NotNull
    public final okio.d getSink() {
        return this.f82034b;
    }

    public final void writeClose(int i10, @Nullable ByteString byteString) throws IOException {
        ByteString byteString2 = ByteString.f81072e;
        if (i10 != 0 || byteString != null) {
            if (i10 != 0) {
                c.f82016a.validateCloseCode(i10);
            }
            Buffer buffer = new Buffer();
            buffer.writeShort(i10);
            if (byteString != null) {
                buffer.write(byteString);
            }
            byteString2 = buffer.readByteString();
        }
        try {
            a(8, byteString2);
        } finally {
            this.f82041j = true;
        }
    }

    public final void writeMessageFrame(int i10, @NotNull ByteString data) throws IOException {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.f82041j) {
            throw new IOException("closed");
        }
        this.f82039h.write(data);
        int i11 = i10 | 128;
        if (this.f82036e && data.size() >= this.f82038g) {
            a aVar = this.f82042k;
            if (aVar == null) {
                aVar = new a(this.f82037f);
                this.f82042k = aVar;
            }
            aVar.deflate(this.f82039h);
            i11 = i10 | 192;
        }
        long size = this.f82039h.size();
        this.f82040i.writeByte(i11);
        int i12 = this.f82033a ? 128 : 0;
        if (size <= 125) {
            this.f82040i.writeByte(i12 | ((int) size));
        } else if (size <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            this.f82040i.writeByte(i12 | 126);
            this.f82040i.writeShort((int) size);
        } else {
            this.f82040i.writeByte(i12 | 127);
            this.f82040i.writeLong(size);
        }
        if (this.f82033a) {
            Random random = this.f82035c;
            byte[] bArr = this.f82043l;
            Intrinsics.checkNotNull(bArr);
            random.nextBytes(bArr);
            this.f82040i.write(this.f82043l);
            if (size > 0) {
                Buffer buffer = this.f82039h;
                Buffer.a aVar2 = this.f82044m;
                Intrinsics.checkNotNull(aVar2);
                buffer.readAndWriteUnsafe(aVar2);
                this.f82044m.seek(0L);
                c.f82016a.toggleMask(this.f82044m, this.f82043l);
                this.f82044m.close();
            }
        }
        this.f82040i.write(this.f82039h, size);
        this.f82034b.emit();
    }

    public final void writePing(@NotNull ByteString payload) throws IOException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        a(9, payload);
    }

    public final void writePong(@NotNull ByteString payload) throws IOException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        a(10, payload);
    }
}
