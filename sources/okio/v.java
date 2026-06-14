package okio;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class v implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f81225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Buffer f81226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w f81227c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f81228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f81229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f81230g;

    public v(@NotNull e upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.f81225a = upstream;
        Buffer buffer = upstream.getBuffer();
        this.f81226b = buffer;
        w wVar = buffer.f81060a;
        this.f81227c = wVar;
        this.f81228e = wVar != null ? wVar.f81233b : -1;
    }

    @Override // okio.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f81229f = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.f81233b) goto L15;
     */
    @Override // okio.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long read(@org.jetbrains.annotations.NotNull okio.Buffer r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L75
            boolean r3 = r8.f81229f
            if (r3 != 0) goto L6d
            okio.w r3 = r8.f81227c
            if (r3 == 0) goto L2b
            okio.Buffer r4 = r8.f81226b
            okio.w r4 = r4.f81060a
            if (r3 != r4) goto L23
            int r3 = r8.f81228e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r4 = r4.f81233b
            if (r3 != r4) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            okio.e r0 = r8.f81225a
            long r1 = r8.f81230g
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.request(r1)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            okio.w r0 = r8.f81227c
            if (r0 != 0) goto L51
            okio.Buffer r0 = r8.f81226b
            okio.w r0 = r0.f81060a
            if (r0 == 0) goto L51
            r8.f81227c = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.f81233b
            r8.f81228e = r0
        L51:
            okio.Buffer r0 = r8.f81226b
            long r0 = r0.size()
            long r2 = r8.f81230g
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            okio.Buffer r2 = r8.f81226b
            long r4 = r8.f81230g
            r3 = r9
            r6 = r10
            r2.copyTo(r3, r4, r6)
            long r0 = r8.f81230g
            long r0 = r0 + r10
            r8.f81230g = r0
            return r10
        L6d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L75:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.v.read(okio.Buffer, long):long");
    }

    @Override // okio.z
    @NotNull
    public a0 timeout() {
        return this.f81225a.timeout();
    }
}
