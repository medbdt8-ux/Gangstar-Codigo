package yc;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Source f83450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Buffer f83451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Segment f83452c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f83453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f83454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f83455g;

    public b(@NotNull Source upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.f83450a = upstream;
        Buffer buffer = upstream.getBuffer();
        this.f83451b = buffer;
        this.f83452c = buffer.getHead();
        Segment head = buffer.getHead();
        this.f83453e = head != null ? head.getPos() : -1;
    }

    @Override // yc.d, java.lang.AutoCloseable
    public void close() {
        this.f83454f = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (r3 == r4.getPos()) goto L15;
     */
    @Override // yc.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readAtMostTo(@org.jetbrains.annotations.NotNull kotlinx.io.Buffer r7, long r8) {
        /*
            r6 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.f83454f
            if (r0 != 0) goto La8
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 < 0) goto L88
            kotlinx.io.Segment r3 = r6.f83452c
            if (r3 == 0) goto L35
            kotlinx.io.Buffer r4 = r6.f83451b
            kotlinx.io.Segment r4 = r4.getHead()
            if (r3 != r4) goto L2d
            int r3 = r6.f83453e
            kotlinx.io.Buffer r4 = r6.f83451b
            kotlinx.io.Segment r4 = r4.getHead()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = r4.getPos()
            if (r3 != r4) goto L2d
            goto L35
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            r7.<init>(r8)
            throw r7
        L35:
            if (r2 != 0) goto L38
            return r0
        L38:
            kotlinx.io.Source r0 = r6.f83450a
            long r1 = r6.f83455g
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.request(r1)
            if (r0 != 0) goto L48
            r7 = -1
            return r7
        L48:
            kotlinx.io.Segment r0 = r6.f83452c
            if (r0 != 0) goto L6b
            kotlinx.io.Buffer r0 = r6.f83451b
            kotlinx.io.Segment r0 = r0.getHead()
            if (r0 == 0) goto L6b
            kotlinx.io.Buffer r0 = r6.f83451b
            kotlinx.io.Segment r0 = r0.getHead()
            r6.f83452c = r0
            kotlinx.io.Buffer r0 = r6.f83451b
            kotlinx.io.Segment r0 = r0.getHead()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getPos()
            r6.f83453e = r0
        L6b:
            kotlinx.io.Buffer r0 = r6.f83451b
            long r0 = r0.getSize()
            long r2 = r6.f83455g
            long r0 = r0 - r2
            long r8 = java.lang.Math.min(r8, r0)
            kotlinx.io.Buffer r0 = r6.f83451b
            long r2 = r6.f83455g
            long r4 = r2 + r8
            r1 = r7
            r0.copyTo(r1, r2, r4)
            long r0 = r6.f83455g
            long r0 = r0 + r8
            r6.f83455g = r0
            return r8
        L88:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "byteCount ("
            r7.append(r0)
            r7.append(r8)
            java.lang.String r8 = ") < 0"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        La8:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Source is closed."
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: yc.b.readAtMostTo(kotlinx.io.Buffer, long):long");
    }
}
