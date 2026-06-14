package p8;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.r;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f81598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f81599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81600c;

    public b(byte[] bArr, @Nullable String str, @Nullable String str2) {
        this.f81598a = bArr;
        this.f81599b = str;
        this.f81600c = str2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f81598a, ((b) obj).f81598a);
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
        return Arrays.hashCode(this.f81598a);
    }

    @Override // io.bidmachine.media3.common.r.a
    public void populateMediaMetadata(MediaMetadata.b bVar) {
        String str = this.f81599b;
        if (str != null) {
            bVar.setTitle(str);
        }
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f81599b, this.f81600c, Integer.valueOf(this.f81598a.length));
    }
}
