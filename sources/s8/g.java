package s8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.v;

/* JADX INFO: loaded from: classes9.dex */
public final class g extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f82532b;

    private g(long j10, long j11) {
        this.f82531a = j10;
        this.f82532b = j11;
    }

    static g a(v vVar, long j10, TimestampAdjuster timestampAdjuster) {
        long jB = b(vVar, j10);
        return new g(jB, timestampAdjuster.adjustTsTimestamp(jB));
    }

    static long b(v vVar, long j10) {
        long unsignedByte = vVar.readUnsignedByte();
        if ((128 & unsignedByte) != 0) {
            return 8589934591L & ((((unsignedByte & 1) << 32) | vVar.readUnsignedInt()) + j10);
        }
        return -9223372036854775807L;
    }

    @Override // s8.b, io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // s8.b, io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    @Override // s8.b, io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    @Override // s8.b
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f82531a + ", playbackPositionUs= " + this.f82532b + " }";
    }
}
