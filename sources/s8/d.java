package s8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends s8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f82502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f82503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f82504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f82506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f82507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f82508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f82509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f82510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f82511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f82512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f82513m;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f82514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f82515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f82516c;

        private b(int i10, long j10, long j11) {
            this.f82514a = i10;
            this.f82515b = j10;
            this.f82516c = j11;
        }
    }

    private d(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List list, boolean z14, long j13, int i10, int i11, int i12) {
        this.f82501a = j10;
        this.f82502b = z10;
        this.f82503c = z11;
        this.f82504d = z12;
        this.f82505e = z13;
        this.f82506f = j11;
        this.f82507g = j12;
        this.f82508h = Collections.unmodifiableList(list);
        this.f82509i = z14;
        this.f82510j = j13;
        this.f82511k = i10;
        this.f82512l = i11;
        this.f82513m = i12;
    }

    static d a(v vVar, long j10, TimestampAdjuster timestampAdjuster) {
        List list;
        boolean z10;
        boolean z11;
        long j11;
        boolean z12;
        long j12;
        int unsignedShort;
        int unsignedByte;
        int unsignedByte2;
        boolean z13;
        boolean z14;
        long unsignedInt;
        long unsignedInt2 = vVar.readUnsignedInt();
        boolean z15 = (vVar.readUnsignedByte() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z15) {
            list = listEmptyList;
            z10 = false;
            z11 = false;
            j11 = -9223372036854775807L;
            z12 = false;
            j12 = -9223372036854775807L;
            unsignedShort = 0;
            unsignedByte = 0;
            unsignedByte2 = 0;
            z13 = false;
        } else {
            int unsignedByte3 = vVar.readUnsignedByte();
            boolean z16 = (unsignedByte3 & 128) != 0;
            boolean z17 = (unsignedByte3 & 64) != 0;
            boolean z18 = (unsignedByte3 & 32) != 0;
            boolean z19 = (unsignedByte3 & 16) != 0;
            long jB = (!z17 || z19) ? -9223372036854775807L : g.b(vVar, j10);
            if (!z17) {
                int unsignedByte4 = vVar.readUnsignedByte();
                ArrayList arrayList = new ArrayList(unsignedByte4);
                for (int i10 = 0; i10 < unsignedByte4; i10++) {
                    int unsignedByte5 = vVar.readUnsignedByte();
                    long jB2 = !z19 ? g.b(vVar, j10) : -9223372036854775807L;
                    arrayList.add(new b(unsignedByte5, jB2, timestampAdjuster.adjustTsTimestamp(jB2)));
                }
                listEmptyList = arrayList;
            }
            if (z18) {
                long unsignedByte6 = vVar.readUnsignedByte();
                boolean z20 = (128 & unsignedByte6) != 0;
                unsignedInt = ((((unsignedByte6 & 1) << 32) | vVar.readUnsignedInt()) * 1000) / 90;
                z14 = z20;
            } else {
                z14 = false;
                unsignedInt = -9223372036854775807L;
            }
            unsignedShort = vVar.readUnsignedShort();
            z13 = z17;
            unsignedByte = vVar.readUnsignedByte();
            unsignedByte2 = vVar.readUnsignedByte();
            list = listEmptyList;
            long j13 = jB;
            z12 = z14;
            j12 = unsignedInt;
            z11 = z19;
            z10 = z16;
            j11 = j13;
        }
        return new d(unsignedInt2, z15, z10, z13, z11, j11, timestampAdjuster.adjustTsTimestamp(j11), list, z12, j12, unsignedShort, unsignedByte, unsignedByte2);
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
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f82506f + ", programSplicePlaybackPositionUs= " + this.f82507g + " }";
    }
}
