package s8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.util.v;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f82496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f82497c;

    private a(long j10, byte[] bArr, long j11) {
        this.f82495a = j11;
        this.f82496b = j10;
        this.f82497c = bArr;
    }

    static a a(v vVar, int i10, long j10) {
        long unsignedInt = vVar.readUnsignedInt();
        int i11 = i10 - 4;
        byte[] bArr = new byte[i11];
        vVar.readBytes(bArr, 0, i11);
        return new a(unsignedInt, bArr, j10);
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
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f82495a + ", identifier= " + this.f82496b + " }";
    }
}
