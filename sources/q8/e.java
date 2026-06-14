package q8;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f81972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81974d;

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f81972b = str;
        this.f81973c = str2;
        this.f81974d = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return Objects.equals(this.f81973c, eVar.f81973c) && Objects.equals(this.f81972b, eVar.f81972b) && Objects.equals(this.f81974d, eVar.f81974d);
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
        String str = this.f81972b;
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f81973c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f81974d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // q8.i, io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    @Override // q8.i
    public String toString() {
        return this.f81984a + ": language=" + this.f81972b + ", description=" + this.f81973c + ", text=" + this.f81974d;
    }
}
