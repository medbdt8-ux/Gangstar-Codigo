package q8;

import androidx.annotation.Nullable;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class k extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f81988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f81989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f81991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f81992f;

    public k(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super(MlltFrame.ID);
        this.f81988b = i10;
        this.f81989c = i11;
        this.f81990d = i12;
        this.f81991e = iArr;
        this.f81992f = iArr2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f81988b == kVar.f81988b && this.f81989c == kVar.f81989c && this.f81990d == kVar.f81990d && Arrays.equals(this.f81991e, kVar.f81991e) && Arrays.equals(this.f81992f, kVar.f81992f);
    }

    @Override // q8.i, io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // q8.i, io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f81988b) * 31) + this.f81989c) * 31) + this.f81990d) * 31) + Arrays.hashCode(this.f81991e)) * 31) + Arrays.hashCode(this.f81992f);
    }

    @Override // q8.i, io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }
}
