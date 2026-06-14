package io.bidmachine.media3.extractor.metadata.flac;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.v;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class PictureFrame implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f61762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f61763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f61764h;

    public PictureFrame(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f61757a = i10;
        this.f61758b = str;
        this.f61759c = str2;
        this.f61760d = i11;
        this.f61761e = i12;
        this.f61762f = i13;
        this.f61763g = i14;
        this.f61764h = bArr;
    }

    public static PictureFrame fromPictureBlock(v vVar) {
        int i10 = vVar.readInt();
        String strNormalizeMimeType = MimeTypes.normalizeMimeType(vVar.readString(vVar.readInt(), StandardCharsets.US_ASCII));
        String string = vVar.readString(vVar.readInt());
        int i11 = vVar.readInt();
        int i12 = vVar.readInt();
        int i13 = vVar.readInt();
        int i14 = vVar.readInt();
        int i15 = vVar.readInt();
        byte[] bArr = new byte[i15];
        vVar.readBytes(bArr, 0, i15);
        return new PictureFrame(i10, strNormalizeMimeType, string, i11, i12, i13, i14, bArr);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.f61757a == pictureFrame.f61757a && this.f61758b.equals(pictureFrame.f61758b) && this.f61759c.equals(pictureFrame.f61759c) && this.f61760d == pictureFrame.f61760d && this.f61761e == pictureFrame.f61761e && this.f61762f == pictureFrame.f61762f && this.f61763g == pictureFrame.f61763g && Arrays.equals(this.f61764h, pictureFrame.f61764h);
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
        return ((((((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f61757a) * 31) + this.f61758b.hashCode()) * 31) + this.f61759c.hashCode()) * 31) + this.f61760d) * 31) + this.f61761e) * 31) + this.f61762f) * 31) + this.f61763g) * 31) + Arrays.hashCode(this.f61764h);
    }

    @Override // io.bidmachine.media3.common.r.a
    public void populateMediaMetadata(MediaMetadata.b bVar) {
        bVar.maybeSetArtworkData(this.f61764h, this.f61757a);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f61758b + ", description=" + this.f61759c;
    }
}
