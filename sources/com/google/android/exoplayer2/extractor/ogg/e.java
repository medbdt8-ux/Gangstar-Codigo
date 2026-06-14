package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f22466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f22468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f22472j = new int[255];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final q f22473k = new q(255);

    e() {
    }

    public boolean populate(l2.g gVar, boolean z10) throws IOException {
        reset();
        this.f22473k.reset(27);
        if (!ExtractorUtil.peekFullyQuietly(gVar, this.f22473k.getData(), 0, 27, z10) || this.f22473k.readUnsignedInt() != 1332176723) {
            return false;
        }
        int unsignedByte = this.f22473k.readUnsignedByte();
        this.f22463a = unsignedByte;
        if (unsignedByte != 0) {
            if (z10) {
                return false;
            }
            throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
        this.f22464b = this.f22473k.readUnsignedByte();
        this.f22465c = this.f22473k.readLittleEndianLong();
        this.f22466d = this.f22473k.readLittleEndianUnsignedInt();
        this.f22467e = this.f22473k.readLittleEndianUnsignedInt();
        this.f22468f = this.f22473k.readLittleEndianUnsignedInt();
        int unsignedByte2 = this.f22473k.readUnsignedByte();
        this.f22469g = unsignedByte2;
        this.f22470h = unsignedByte2 + 27;
        this.f22473k.reset(unsignedByte2);
        if (!ExtractorUtil.peekFullyQuietly(gVar, this.f22473k.getData(), 0, this.f22469g, z10)) {
            return false;
        }
        for (int i10 = 0; i10 < this.f22469g; i10++) {
            this.f22472j[i10] = this.f22473k.readUnsignedByte();
            this.f22471i += this.f22472j[i10];
        }
        return true;
    }

    public void reset() {
        this.f22463a = 0;
        this.f22464b = 0;
        this.f22465c = 0L;
        this.f22466d = 0L;
        this.f22467e = 0L;
        this.f22468f = 0L;
        this.f22469g = 0;
        this.f22470h = 0;
        this.f22471i = 0;
    }

    public boolean skipToNextPage(l2.g gVar) throws IOException {
        return skipToNextPage(gVar, -1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r10 == (-1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r9.getPosition() >= r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r9.skip(1) == (-1)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean skipToNextPage(l2.g r9, long r10) throws java.io.IOException {
        /*
            r8 = this;
            long r0 = r9.getPosition()
            long r2 = r9.getPeekPosition()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            com.google.android.exoplayer2.util.q r0 = r8.f22473k
            r3 = 4
            r0.reset(r3)
        L1a:
            r4 = -1
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L2b
            long r4 = r9.getPosition()
            r6 = 4
            long r4 = r4 + r6
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L51
        L2b:
            com.google.android.exoplayer2.util.q r4 = r8.f22473k
            byte[] r4 = r4.getData()
            boolean r4 = com.google.android.exoplayer2.extractor.ExtractorUtil.peekFullyQuietly(r9, r4, r1, r3, r2)
            if (r4 == 0) goto L51
            com.google.android.exoplayer2.util.q r0 = r8.f22473k
            r0.setPosition(r1)
            com.google.android.exoplayer2.util.q r0 = r8.f22473k
            long r4 = r0.readUnsignedInt()
            r6 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L4d
            r9.resetPeekPosition()
            return r2
        L4d:
            r9.skipFully(r2)
            goto L1a
        L51:
            if (r0 == 0) goto L5b
            long r3 = r9.getPosition()
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L63
        L5b:
            int r3 = r9.skip(r2)
            r4 = -1
            if (r3 == r4) goto L63
            goto L51
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ogg.e.skipToNextPage(l2.g, long):boolean");
    }
}
