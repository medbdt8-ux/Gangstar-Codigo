package r8;

import androidx.annotation.Nullable;
import com.google.common.primitives.Longs;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.r;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f82336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f82337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f82338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f82339e;

    public a(long j10, long j11, long j12, long j13, long j14) {
        this.f82335a = j10;
        this.f82336b = j11;
        this.f82337c = j12;
        this.f82338d = j13;
        this.f82339e = j14;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f82335a == aVar.f82335a && this.f82336b == aVar.f82336b && this.f82337c == aVar.f82337c && this.f82338d == aVar.f82338d && this.f82339e == aVar.f82339e;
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
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Longs.hashCode(this.f82335a)) * 31) + Longs.hashCode(this.f82336b)) * 31) + Longs.hashCode(this.f82337c)) * 31) + Longs.hashCode(this.f82338d)) * 31) + Longs.hashCode(this.f82339e);
    }

    @Override // io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f82335a + ", photoSize=" + this.f82336b + ", photoPresentationTimestampUs=" + this.f82337c + ", videoStartPosition=" + this.f82338d + ", videoSize=" + this.f82339e;
    }
}
