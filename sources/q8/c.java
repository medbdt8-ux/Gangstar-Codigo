package q8;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f81961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f81962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f81964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f81965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i[] f81966g;

    public c(String str, int i10, int i11, long j10, long j11, i[] iVarArr) {
        super("CHAP");
        this.f81961b = str;
        this.f81962c = i10;
        this.f81963d = i11;
        this.f81964e = j10;
        this.f81965f = j11;
        this.f81966g = iVarArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f81962c == cVar.f81962c && this.f81963d == cVar.f81963d && this.f81964e == cVar.f81964e && this.f81965f == cVar.f81965f && Objects.equals(this.f81961b, cVar.f81961b) && Arrays.equals(this.f81966g, cVar.f81966g);
    }

    public i getSubFrame(int i10) {
        return this.f81966g[i10];
    }

    public int getSubFrameCount() {
        return this.f81966g.length;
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
        int i10 = (((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f81962c) * 31) + this.f81963d) * 31) + ((int) this.f81964e)) * 31) + ((int) this.f81965f)) * 31;
        String str = this.f81961b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // q8.i, io.bidmachine.media3.common.r.a
    public /* bridge */ /* synthetic */ void populateMediaMetadata(MediaMetadata.b bVar) {
        super.populateMediaMetadata(bVar);
    }
}
