package q8;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class j extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f81985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81987d;

    public j(String str, String str2, String str3) {
        super("----");
        this.f81985b = str;
        this.f81986c = str2;
        this.f81987d = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return Objects.equals(this.f81986c, jVar.f81986c) && Objects.equals(this.f81985b, jVar.f81985b) && Objects.equals(this.f81987d, jVar.f81987d);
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
        String str = this.f81985b;
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f81986c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f81987d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // q8.i, io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    @Override // q8.i
    public String toString() {
        return this.f81984a + ": domain=" + this.f81985b + ", description=" + this.f81986c;
    }
}
