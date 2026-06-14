package io.bidmachine.media3.container;

import androidx.annotation.Nullable;
import com.google.common.primitives.Longs;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.r;

/* JADX INFO: loaded from: classes9.dex */
public final class Mp4TimestampData implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f58153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f58154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f58155c;

    public Mp4TimestampData(long j10, long j11) {
        this.f58153a = j10;
        this.f58154b = j11;
        this.f58155c = -1L;
    }

    public static long unixTimeToMp4TimeSeconds(long j10) {
        return (j10 / 1000) + 2082844800;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Mp4TimestampData)) {
            return false;
        }
        Mp4TimestampData mp4TimestampData = (Mp4TimestampData) obj;
        return this.f58153a == mp4TimestampData.f58153a && this.f58154b == mp4TimestampData.f58154b && this.f58155c == mp4TimestampData.f58155c;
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
        return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Longs.hashCode(this.f58153a)) * 31) + Longs.hashCode(this.f58154b)) * 31) + Longs.hashCode(this.f58155c);
    }

    @Override // io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f58153a + ", modification time=" + this.f58154b + ", timescale=" + this.f58155c;
    }

    public Mp4TimestampData(long j10, long j11, long j12) {
        this.f58153a = j10;
        this.f58154b = j11;
        this.f58155c = j12;
    }
}
