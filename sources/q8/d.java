package q8;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f81967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f81970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i[] f81971f;

    public d(String str, boolean z10, boolean z11, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f81967b = str;
        this.f81968c = z10;
        this.f81969d = z11;
        this.f81970e = strArr;
        this.f81971f = iVarArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f81968c == dVar.f81968c && this.f81969d == dVar.f81969d && Objects.equals(this.f81967b, dVar.f81967b) && Arrays.equals(this.f81970e, dVar.f81970e) && Arrays.equals(this.f81971f, dVar.f81971f);
    }

    public i getSubFrame(int i10) {
        return this.f81971f[i10];
    }

    public int getSubFrameCount() {
        return this.f81971f.length;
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
        int i10 = (((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (this.f81968c ? 1 : 0)) * 31) + (this.f81969d ? 1 : 0)) * 31;
        String str = this.f81967b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // q8.i, io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }
}
