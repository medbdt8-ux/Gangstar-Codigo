package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l2.j f23689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l2.f f23690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l2.g f23691c;

    public b(l2.j jVar) {
        this.f23689a = jVar;
    }

    @Override // com.google.android.exoplayer2.source.g0
    public void disableSeekingOnMp3Streams() {
        l2.f fVar = this.f23690b;
        if (fVar instanceof com.google.android.exoplayer2.extractor.mp3.e) {
            ((com.google.android.exoplayer2.extractor.mp3.e) fVar).disableSeeking();
        }
    }

    @Override // com.google.android.exoplayer2.source.g0
    public long getCurrentInputPosition() {
        l2.g gVar = this.f23691c;
        if (gVar != null) {
            return gVar.getPosition();
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    @Override // com.google.android.exoplayer2.source.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void init(f3.d r8, android.net.Uri r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, long r11, long r13, l2.h r15) throws java.io.IOException {
        /*
            r7 = this;
            l2.a r6 = new l2.a
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.f23691c = r6
            l2.f r8 = r7.f23690b
            if (r8 == 0) goto L10
            return
        L10:
            l2.j r8 = r7.f23689a
            l2.f[] r8 = r8.createExtractors(r9, r10)
            int r10 = r8.length
            r13 = 0
            r14 = 1
            if (r10 != r14) goto L20
            r8 = r8[r13]
            r7.f23690b = r8
            goto L76
        L20:
            int r10 = r8.length
            r0 = r13
        L22:
            if (r0 >= r10) goto L72
            r1 = r8[r0]
            boolean r2 = r1.sniff(r6)     // Catch: java.lang.Throwable -> L35 java.io.EOFException -> L62
            if (r2 == 0) goto L37
            r7.f23690b = r1     // Catch: java.lang.Throwable -> L35 java.io.EOFException -> L62
            com.google.android.exoplayer2.util.Assertions.checkState(r14)
            r6.resetPeekPosition()
            goto L72
        L35:
            r8 = move-exception
            goto L4e
        L37:
            l2.f r1 = r7.f23690b
            if (r1 != 0) goto L46
            long r1 = r6.getPosition()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L44
            goto L46
        L44:
            r1 = r13
            goto L47
        L46:
            r1 = r14
        L47:
            com.google.android.exoplayer2.util.Assertions.checkState(r1)
            r6.resetPeekPosition()
            goto L6f
        L4e:
            l2.f r9 = r7.f23690b
            if (r9 != 0) goto L5a
            long r9 = r6.getPosition()
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L5b
        L5a:
            r13 = r14
        L5b:
            com.google.android.exoplayer2.util.Assertions.checkState(r13)
            r6.resetPeekPosition()
            throw r8
        L62:
            l2.f r1 = r7.f23690b
            if (r1 != 0) goto L46
            long r1 = r6.getPosition()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L44
            goto L46
        L6f:
            int r0 = r0 + 1
            goto L22
        L72:
            l2.f r10 = r7.f23690b
            if (r10 == 0) goto L7c
        L76:
            l2.f r8 = r7.f23690b
            r8.init(r15)
            return
        L7c:
            com.google.android.exoplayer2.source.UnrecognizedInputFormatException r10 = new com.google.android.exoplayer2.source.UnrecognizedInputFormatException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "None of the available extractors ("
            r11.append(r12)
            java.lang.String r8 = com.google.android.exoplayer2.util.Util.getCommaDelimitedSimpleClassNames(r8)
            r11.append(r8)
            java.lang.String r8 = ") could read the stream."
            r11.append(r8)
            java.lang.String r8 = r11.toString()
            java.lang.Object r9 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r9)
            android.net.Uri r9 = (android.net.Uri) r9
            r10.<init>(r8, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.b.init(f3.d, android.net.Uri, java.util.Map, long, long, l2.h):void");
    }

    @Override // com.google.android.exoplayer2.source.g0
    public int read(l2.n nVar) throws IOException {
        return ((l2.f) Assertions.checkNotNull(this.f23690b)).read((l2.g) Assertions.checkNotNull(this.f23691c), nVar);
    }

    @Override // com.google.android.exoplayer2.source.g0
    public void release() {
        l2.f fVar = this.f23690b;
        if (fVar != null) {
            fVar.release();
            this.f23690b = null;
        }
        this.f23691c = null;
    }

    @Override // com.google.android.exoplayer2.source.g0
    public void seek(long j10, long j11) {
        ((l2.f) Assertions.checkNotNull(this.f23690b)).seek(j10, j11);
    }
}
