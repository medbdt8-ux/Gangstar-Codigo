package okhttp3.internal.cache2;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;
import okio.a0;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Relay {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f80596k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ByteString f80597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ByteString f80598m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RandomAccessFile f80599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z f80600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f80601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ByteString f80602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f80603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Thread f80604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Buffer f80605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f80606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Buffer f80607i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f80608j;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final Relay edit(@NotNull File file, @NotNull z upstream, @NotNull ByteString metadata, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(upstream, "upstream");
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            Relay relay = new Relay(randomAccessFile, upstream, 0L, metadata, j10, null);
            randomAccessFile.setLength(0L);
            relay.a(Relay.f80598m, -1L, -1L);
            return relay;
        }

        @NotNull
        public final Relay read(@NotNull File file) throws IOException {
            Intrinsics.checkNotNullParameter(file, "file");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            FileChannel channel = randomAccessFile.getChannel();
            Intrinsics.checkNotNullExpressionValue(channel, "randomAccessFile.channel");
            hd.a aVar = new hd.a(channel);
            Buffer buffer = new Buffer();
            aVar.read(0L, buffer, 32L);
            if (!Intrinsics.areEqual(buffer.readByteString(r1.size()), Relay.f80597l)) {
                throw new IOException("unreadable cache file");
            }
            long j10 = buffer.readLong();
            long j11 = buffer.readLong();
            Buffer buffer2 = new Buffer();
            aVar.read(j10 + 32, buffer2, j11);
            return new Relay(randomAccessFile, null, j10, buffer2.readByteString(), 0L, null);
        }

        private a() {
        }
    }

    public final class b implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0 f80609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private hd.a f80610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f80611c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Relay f80612e;

        public b(Relay this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f80612e = this$0;
            this.f80609a = new a0();
            RandomAccessFile file = this$0.getFile();
            Intrinsics.checkNotNull(file);
            FileChannel channel = file.getChannel();
            Intrinsics.checkNotNullExpressionValue(channel, "file!!.channel");
            this.f80610b = new hd.a(channel);
        }

        @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f80610b == null) {
                return;
            }
            RandomAccessFile randomAccessFile = null;
            this.f80610b = null;
            Relay relay = this.f80612e;
            synchronized (relay) {
                try {
                    relay.setSourceCount(relay.getSourceCount() - 1);
                    if (relay.getSourceCount() == 0) {
                        RandomAccessFile file = relay.getFile();
                        relay.setFile(null);
                        randomAccessFile = file;
                    }
                    m mVar = m.f77947a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (randomAccessFile == null) {
                return;
            }
            Util.closeQuietly(randomAccessFile);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
        
            if (r0 != 2) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
        
            r10 = java.lang.Math.min(r23, r21.f80612e.getUpstreamPos() - r21.f80611c);
            r2 = r21.f80610b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2);
            r2.read(r21.f80611c + 32, r22, r10);
            r21.f80611c += r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0099, code lost:
        
            return r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x009b, code lost:
        
            r0 = r21.f80612e.getUpstream();
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
            r11 = r0.read(r21.f80612e.getUpstreamBuffer(), r21.f80612e.getBufferMaxSize());
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
        
            if (r11 != (-1)) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00b8, code lost:
        
            r0 = r21.f80612e;
            r0.commit(r0.getUpstreamPos());
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00c1, code lost:
        
            r2 = r21.f80612e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00c3, code lost:
        
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00c4, code lost:
        
            r2.setUpstreamReader(null);
            r2.notifyAll();
            r0 = kotlin.m.f77947a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00cc, code lost:
        
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00cd, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d1, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d4, code lost:
        
            r19 = java.lang.Math.min(r11, r23);
            r21.f80612e.getUpstreamBuffer().copyTo(r22, 0, r19);
            r21.f80611c += r19;
            r13 = r21.f80610b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13);
            r13.write(r21.f80612e.getUpstreamPos() + 32, r21.f80612e.getUpstreamBuffer().clone(), r11);
            r2 = r21.f80612e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x010c, code lost:
        
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x010d, code lost:
        
            r2.getBuffer().write(r2.getUpstreamBuffer(), r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0126, code lost:
        
            if (r2.getBuffer().size() <= r2.getBufferMaxSize()) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0128, code lost:
        
            r2.getBuffer().skip(r2.getBuffer().size() - r2.getBufferMaxSize());
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x013d, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x013f, code lost:
        
            r2.setUpstreamPos(r2.getUpstreamPos() + r11);
            r0 = kotlin.m.f77947a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0149, code lost:
        
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x014a, code lost:
        
            r2 = r21.f80612e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x014c, code lost:
        
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x014d, code lost:
        
            r2.setUpstreamReader(null);
            r2.notifyAll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0153, code lost:
        
            monitor-exit(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x0154, code lost:
        
            return r19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x0159, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x015a, code lost:
        
            r2 = r21.f80612e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x015c, code lost:
        
            monitor-enter(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x015d, code lost:
        
            r2.setUpstreamReader(null);
            r2.notifyAll();
            r3 = kotlin.m.f77947a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x0166, code lost:
        
            throw r0;
         */
        @Override // okio.z
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long read(@org.jetbrains.annotations.NotNull okio.Buffer r22, long r23) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 372
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache2.Relay.b.read(okio.Buffer, long):long");
        }

        @Override // okio.z
        @NotNull
        public a0 timeout() {
            return this.f80609a;
        }
    }

    static {
        ByteString.Companion companion = ByteString.f81071c;
        f80597l = companion.encodeUtf8("OkHttp cache v1\n");
        f80598m = companion.encodeUtf8("OkHttp DIRTY :(\n");
    }

    public /* synthetic */ Relay(RandomAccessFile randomAccessFile, z zVar, long j10, ByteString byteString, long j11, l lVar) {
        this(randomAccessFile, zVar, j10, byteString, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ByteString byteString, long j10, long j11) throws IOException {
        Buffer buffer = new Buffer();
        buffer.write(byteString);
        buffer.writeLong(j10);
        buffer.writeLong(j11);
        if (buffer.size() != 32) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        RandomAccessFile randomAccessFile = this.f80599a;
        Intrinsics.checkNotNull(randomAccessFile);
        FileChannel channel = randomAccessFile.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "file!!.channel");
        new hd.a(channel).write(0L, buffer, 32L);
    }

    private final void b(long j10) throws IOException {
        Buffer buffer = new Buffer();
        buffer.write(this.f80602d);
        RandomAccessFile randomAccessFile = this.f80599a;
        Intrinsics.checkNotNull(randomAccessFile);
        FileChannel channel = randomAccessFile.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "file!!.channel");
        new hd.a(channel).write(32 + j10, buffer, this.f80602d.size());
    }

    public final void commit(long j10) throws IOException {
        b(j10);
        RandomAccessFile randomAccessFile = this.f80599a;
        Intrinsics.checkNotNull(randomAccessFile);
        randomAccessFile.getChannel().force(false);
        a(f80597l, j10, this.f80602d.size());
        RandomAccessFile randomAccessFile2 = this.f80599a;
        Intrinsics.checkNotNull(randomAccessFile2);
        randomAccessFile2.getChannel().force(false);
        synchronized (this) {
            setComplete(true);
            m mVar = m.f77947a;
        }
        z zVar = this.f80600b;
        if (zVar != null) {
            Util.closeQuietly(zVar);
        }
        this.f80600b = null;
    }

    @NotNull
    public final Buffer getBuffer() {
        return this.f80607i;
    }

    public final long getBufferMaxSize() {
        return this.f80603e;
    }

    public final boolean getComplete() {
        return this.f80606h;
    }

    @Nullable
    public final RandomAccessFile getFile() {
        return this.f80599a;
    }

    public final int getSourceCount() {
        return this.f80608j;
    }

    @Nullable
    public final z getUpstream() {
        return this.f80600b;
    }

    @NotNull
    public final Buffer getUpstreamBuffer() {
        return this.f80605g;
    }

    public final long getUpstreamPos() {
        return this.f80601c;
    }

    @Nullable
    public final Thread getUpstreamReader() {
        return this.f80604f;
    }

    public final boolean isClosed() {
        return this.f80599a == null;
    }

    @NotNull
    public final ByteString metadata() {
        return this.f80602d;
    }

    @Nullable
    public final z newSource() {
        synchronized (this) {
            if (getFile() == null) {
                return null;
            }
            setSourceCount(getSourceCount() + 1);
            return new b(this);
        }
    }

    public final void setComplete(boolean z10) {
        this.f80606h = z10;
    }

    public final void setFile(@Nullable RandomAccessFile randomAccessFile) {
        this.f80599a = randomAccessFile;
    }

    public final void setSourceCount(int i10) {
        this.f80608j = i10;
    }

    public final void setUpstream(@Nullable z zVar) {
        this.f80600b = zVar;
    }

    public final void setUpstreamPos(long j10) {
        this.f80601c = j10;
    }

    public final void setUpstreamReader(@Nullable Thread thread) {
        this.f80604f = thread;
    }

    private Relay(RandomAccessFile randomAccessFile, z zVar, long j10, ByteString byteString, long j11) {
        this.f80599a = randomAccessFile;
        this.f80600b = zVar;
        this.f80601c = j10;
        this.f80602d = byteString;
        this.f80603e = j11;
        this.f80605g = new Buffer();
        this.f80606h = this.f80600b == null;
        this.f80607i = new Buffer();
    }
}
