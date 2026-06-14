package n7;

import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.google.common.primitives.Floats;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f80004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f80005b;

    public c(@FloatRange(from = -90.0d, to = 90.0d) float f10, @FloatRange(from = -180.0d, to = 180.0d) float f11) {
        Assertions.checkArgument(f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f, "Invalid latitude or longitude");
        this.f80004a = f10;
        this.f80005b = f11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f80004a == cVar.f80004a && this.f80005b == cVar.f80005b;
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

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Floats.hashCode(this.f80004a)) * 31) + Floats.hashCode(this.f80005b);
    }

    @Override // io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "xyz: latitude=" + this.f80004a + ", longitude=" + this.f80005b;
    }
}
