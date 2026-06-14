package n8;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.r;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements r.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Format f80018g = new Format.b().setSampleMimeType("application/id3").build();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Format f80019h = new Format.b().setSampleMimeType("application/x-scte35").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f80022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f80023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f80024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f80025f;

    public a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f80020a = str;
        this.f80021b = str2;
        this.f80022c = j10;
        this.f80023d = j11;
        this.f80024e = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f80022c == aVar.f80022c && this.f80023d == aVar.f80023d && Objects.equals(this.f80020a, aVar.f80020a) && Objects.equals(this.f80021b, aVar.f80021b) && Arrays.equals(this.f80024e, aVar.f80024e);
    }

    @Override // io.bidmachine.media3.common.r.a
    @Nullable
    public byte[] getWrappedMetadataBytes() {
        if (getWrappedMetadataFormat() != null) {
            return this.f80024e;
        }
        return null;
    }

    @Override // io.bidmachine.media3.common.r.a
    @Nullable
    public Format getWrappedMetadataFormat() {
        String str = this.f80020a;
        str.hashCode();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f80019h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f80018g;
            default:
                return null;
        }
    }

    public int hashCode() {
        if (this.f80025f == 0) {
            String str = this.f80020a;
            int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f80021b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j10 = this.f80022c;
            int i10 = (((iHashCode + iHashCode2) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f80023d;
            this.f80025f = ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + Arrays.hashCode(this.f80024e);
        }
        return this.f80025f;
    }

    @Override // io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "EMSG: scheme=" + this.f80020a + ", id=" + this.f80023d + ", durationMs=" + this.f80022c + ", value=" + this.f80021b;
    }
}
