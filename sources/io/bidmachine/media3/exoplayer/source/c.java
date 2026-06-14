package io.bidmachine.media3.exoplayer.source;

import io.bidmachine.media3.common.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e8.i f60566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e8.e f60567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e8.f f60568c;

    public c(e8.i iVar) {
        this.f60566a = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String b(e8.e eVar) {
        return eVar.getUnderlyingImplementation().getClass().getSimpleName();
    }

    @Override // io.bidmachine.media3.exoplayer.source.l0
    public void disableSeekingOnMp3Streams() {
        e8.e eVar = this.f60567b;
        if (eVar == null) {
            return;
        }
        e8.e underlyingImplementation = eVar.getUnderlyingImplementation();
        if (underlyingImplementation instanceof io.bidmachine.media3.extractor.mp3.e) {
            ((io.bidmachine.media3.extractor.mp3.e) underlyingImplementation).disableSeeking();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.l0
    public long getCurrentInputPosition() {
        e8.f fVar = this.f60568c;
        if (fVar != null) {
            return fVar.getPosition();
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    @Override // io.bidmachine.media3.exoplayer.source.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void init(io.bidmachine.media3.common.f r8, android.net.Uri r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, long r11, long r13, e8.g r15) throws java.io.IOException {
        /*
            r7 = this;
            e8.a r6 = new e8.a
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.f60568c = r6
            e8.e r8 = r7.f60567b
            if (r8 == 0) goto L10
            return
        L10:
            e8.i r8 = r7.f60566a
            e8.e[] r8 = r8.createExtractors(r9, r10)
            int r10 = r8.length
            com.google.common.collect.ImmutableList$a r10 = com.google.common.collect.ImmutableList.builderWithExpectedSize(r10)
            int r13 = r8.length
            r14 = 0
            r0 = 1
            if (r13 != r0) goto L25
            r8 = r8[r14]
            r7.f60567b = r8
            goto L82
        L25:
            int r13 = r8.length
            r1 = r14
        L27:
            if (r1 >= r13) goto L7e
            r2 = r8[r1]
            boolean r3 = r2.sniff(r6)     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            if (r3 == 0) goto L3c
            r7.f60567b = r2     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            io.bidmachine.media3.common.util.Assertions.checkState(r0)
            r6.resetPeekPosition()
            goto L7e
        L3a:
            r8 = move-exception
            goto L5a
        L3c:
            java.util.List r2 = r2.getSniffFailureDetails()     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            r10.addAll(r2)     // Catch: java.lang.Throwable -> L3a java.io.EOFException -> L6e
            e8.e r2 = r7.f60567b
            if (r2 != 0) goto L52
            long r2 = r6.getPosition()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L50
            goto L52
        L50:
            r2 = r14
            goto L53
        L52:
            r2 = r0
        L53:
            io.bidmachine.media3.common.util.Assertions.checkState(r2)
            r6.resetPeekPosition()
            goto L7b
        L5a:
            e8.e r9 = r7.f60567b
            if (r9 != 0) goto L66
            long r9 = r6.getPosition()
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L67
        L66:
            r14 = r0
        L67:
            io.bidmachine.media3.common.util.Assertions.checkState(r14)
            r6.resetPeekPosition()
            throw r8
        L6e:
            e8.e r2 = r7.f60567b
            if (r2 != 0) goto L52
            long r2 = r6.getPosition()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L50
            goto L52
        L7b:
            int r1 = r1 + 1
            goto L27
        L7e:
            e8.e r11 = r7.f60567b
            if (r11 == 0) goto L88
        L82:
            e8.e r8 = r7.f60567b
            r8.init(r15)
            return
        L88:
            io.bidmachine.media3.exoplayer.source.UnrecognizedInputFormatException r11 = new io.bidmachine.media3.exoplayer.source.UnrecognizedInputFormatException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "None of the available extractors ("
            r12.append(r13)
            java.lang.String r13 = ", "
            com.google.common.base.Joiner r13 = com.google.common.base.Joiner.on(r13)
            com.google.common.collect.ImmutableList r8 = com.google.common.collect.ImmutableList.copyOf(r8)
            io.bidmachine.media3.exoplayer.source.b r14 = new io.bidmachine.media3.exoplayer.source.b
            r14.<init>()
            java.util.List r8 = com.google.common.collect.Lists.transform(r8, r14)
            java.lang.String r8 = r13.join(r8)
            r12.append(r8)
            java.lang.String r8 = ") could read the stream."
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            java.lang.Object r9 = io.bidmachine.media3.common.util.Assertions.checkNotNull(r9)
            android.net.Uri r9 = (android.net.Uri) r9
            com.google.common.collect.ImmutableList r10 = r10.build()
            r11.<init>(r8, r9, r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.source.c.init(io.bidmachine.media3.common.f, android.net.Uri, java.util.Map, long, long, e8.g):void");
    }

    @Override // io.bidmachine.media3.exoplayer.source.l0
    public int read(e8.n nVar) throws IOException {
        return ((e8.e) Assertions.checkNotNull(this.f60567b)).read((e8.f) Assertions.checkNotNull(this.f60568c), nVar);
    }

    @Override // io.bidmachine.media3.exoplayer.source.l0
    public void release() {
        e8.e eVar = this.f60567b;
        if (eVar != null) {
            eVar.release();
            this.f60567b = null;
        }
        this.f60568c = null;
    }

    @Override // io.bidmachine.media3.exoplayer.source.l0
    public void seek(long j10, long j11) {
        ((e8.e) Assertions.checkNotNull(this.f60567b)).seek(j10, j11);
    }
}
