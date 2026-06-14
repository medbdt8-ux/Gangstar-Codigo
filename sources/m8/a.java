package m8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.r;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f79941b;

    public a(int i10, String str) {
        this.f79940a = i10;
        this.f79941b = str;
    }

    @Override // io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // io.bidmachine.media3.common.r.a
    @Nullable
    public /* bridge */ /* synthetic */ Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    @Override // io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "Ait(controlCode=" + this.f79940a + ",url=" + this.f79941b + ")";
    }
}
