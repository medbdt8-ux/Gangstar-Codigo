package q8;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f81975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f81978e;

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f81975b = str;
        this.f81976c = str2;
        this.f81977d = str3;
        this.f81978e = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return Objects.equals(this.f81975b, fVar.f81975b) && Objects.equals(this.f81976c, fVar.f81976c) && Objects.equals(this.f81977d, fVar.f81977d) && Arrays.equals(this.f81978e, fVar.f81978e);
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
        String str = this.f81975b;
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f81976c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f81977d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f81978e);
    }

    @Override // q8.i, io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    @Override // q8.i
    public String toString() {
        return this.f81984a + ": mimeType=" + this.f81975b + ", filename=" + this.f81976c + ", description=" + this.f81977d;
    }
}
