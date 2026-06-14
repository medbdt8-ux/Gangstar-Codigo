package s8;

import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.u;
import io.bidmachine.media3.common.util.v;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends l8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f82498a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f82499b = new u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimestampAdjuster f82500c;

    @Override // l8.c
    protected r a(l8.b bVar, ByteBuffer byteBuffer) {
        TimestampAdjuster timestampAdjuster = this.f82500c;
        if (timestampAdjuster == null || bVar.f79739k != timestampAdjuster.getTimestampOffsetUs()) {
            TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(bVar.f58456g);
            this.f82500c = timestampAdjuster2;
            timestampAdjuster2.adjustSampleTimestamp(bVar.f58456g - bVar.f79739k);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f82498a.reset(bArrArray, iLimit);
        this.f82499b.reset(bArrArray, iLimit);
        this.f82499b.skipBits(39);
        long bits = (((long) this.f82499b.readBits(1)) << 32) | ((long) this.f82499b.readBits(32));
        this.f82499b.skipBits(20);
        int bits2 = this.f82499b.readBits(12);
        int bits3 = this.f82499b.readBits(8);
        this.f82498a.skipBytes(14);
        r.a aVarA = bits3 != 0 ? bits3 != 255 ? bits3 != 4 ? bits3 != 5 ? bits3 != 6 ? null : g.a(this.f82498a, bits, this.f82500c) : d.a(this.f82498a, bits, this.f82500c) : f.a(this.f82498a) : a.a(this.f82498a, bits2, bits) : new e();
        return aVarA == null ? new r(new r.a[0]) : new r(aVarA);
    }
}
