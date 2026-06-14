package io.bidmachine.media3.extractor.ogg;

import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.ExtractorUtil;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f62141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f62142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f62143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f62144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f62145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f62146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f62147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f62148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f62149j = new int[255];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final v f62150k = new v(255);

    e() {
    }

    public boolean populate(e8.f fVar, boolean z10) throws IOException {
        reset();
        this.f62150k.reset(27);
        if (!ExtractorUtil.peekFullyQuietly(fVar, this.f62150k.getData(), 0, 27, z10) || this.f62150k.readUnsignedInt() != 1332176723) {
            return false;
        }
        int unsignedByte = this.f62150k.readUnsignedByte();
        this.f62140a = unsignedByte;
        if (unsignedByte != 0) {
            if (z10) {
                return false;
            }
            throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
        this.f62141b = this.f62150k.readUnsignedByte();
        this.f62142c = this.f62150k.readLittleEndianLong();
        this.f62143d = this.f62150k.readLittleEndianUnsignedInt();
        this.f62144e = this.f62150k.readLittleEndianUnsignedInt();
        this.f62145f = this.f62150k.readLittleEndianUnsignedInt();
        int unsignedByte2 = this.f62150k.readUnsignedByte();
        this.f62146g = unsignedByte2;
        this.f62147h = unsignedByte2 + 27;
        this.f62150k.reset(unsignedByte2);
        if (!ExtractorUtil.peekFullyQuietly(fVar, this.f62150k.getData(), 0, this.f62146g, z10)) {
            return false;
        }
        for (int i10 = 0; i10 < this.f62146g; i10++) {
            this.f62149j[i10] = this.f62150k.readUnsignedByte();
            this.f62148i += this.f62149j[i10];
        }
        return true;
    }

    public void reset() {
        this.f62140a = 0;
        this.f62141b = 0;
        this.f62142c = 0L;
        this.f62143d = 0L;
        this.f62144e = 0L;
        this.f62145f = 0L;
        this.f62146g = 0;
        this.f62147h = 0;
        this.f62148i = 0;
    }

    public boolean skipToNextPage(e8.f fVar) throws IOException {
        return skipToNextPage(fVar, -1L);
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
    public boolean skipToNextPage(e8.f r9, long r10) throws java.io.IOException {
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
            io.bidmachine.media3.common.util.Assertions.checkArgument(r0)
            io.bidmachine.media3.common.util.v r0 = r8.f62150k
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
            io.bidmachine.media3.common.util.v r4 = r8.f62150k
            byte[] r4 = r4.getData()
            boolean r4 = io.bidmachine.media3.extractor.ExtractorUtil.peekFullyQuietly(r9, r4, r1, r3, r2)
            if (r4 == 0) goto L51
            io.bidmachine.media3.common.util.v r0 = r8.f62150k
            r0.setPosition(r1)
            io.bidmachine.media3.common.util.v r0 = r8.f62150k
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
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.ogg.e.skipToNextPage(e8.f, long):boolean");
    }
}
