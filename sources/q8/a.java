package q8;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f81956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f81959e;

    public a(String str, @Nullable String str2, int i10, byte[] bArr) {
        super("APIC");
        this.f81956b = str;
        this.f81957c = str2;
        this.f81958d = i10;
        this.f81959e = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81958d == aVar.f81958d && Objects.equals(this.f81956b, aVar.f81956b) && Objects.equals(this.f81957c, aVar.f81957c) && Arrays.equals(this.f81959e, aVar.f81959e);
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
        int i10 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f81958d) * 31;
        String str = this.f81956b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f81957c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f81959e);
    }

    @Override // q8.i, io.bidmachine.media3.common.r.a
    public void populateMediaMetadata(MediaMetadata.b bVar) {
        bVar.maybeSetArtworkData(this.f81959e, this.f81958d);
    }

    @Override // q8.i
    public String toString() {
        return this.f81984a + ": mimeType=" + this.f81956b + ", description=" + this.f81957c;
    }
}
