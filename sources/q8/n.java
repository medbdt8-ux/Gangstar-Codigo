package q8;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class n extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f81998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81999c;

    public n(String str, @Nullable String str2, String str3) {
        super(str);
        this.f81998b = str2;
        this.f81999c = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f81984a.equals(nVar.f81984a) && Objects.equals(this.f81998b, nVar.f81998b) && Objects.equals(this.f81999c, nVar.f81999c);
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
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f81984a.hashCode()) * 31;
        String str = this.f81998b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f81999c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // q8.i, io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    @Override // q8.i
    public String toString() {
        return this.f81984a + ": url=" + this.f81999c;
    }
}
