package o8;

import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.Ints;
import com.ironsource.C3411b4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.r;

/* JADX INFO: loaded from: classes9.dex */
public class a implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80101b;

    public a(String str, String str2) {
        this.f80100a = Ascii.toUpperCase(str);
        this.f80101b = str2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f80100a.equals(aVar.f80100a) && this.f80101b.equals(aVar.f80101b);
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
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f80100a.hashCode()) * 31) + this.f80101b.hashCode();
    }

    @Override // io.bidmachine.media3.common.r.a
    public void populateMediaMetadata(MediaMetadata.b bVar) {
        String str = this.f80100a;
        str.hashCode();
        switch (str) {
            case "TOTALTRACKS":
                Integer numTryParse = Ints.tryParse(this.f80101b);
                if (numTryParse != null) {
                    bVar.setTotalTrackCount(numTryParse);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numTryParse2 = Ints.tryParse(this.f80101b);
                if (numTryParse2 != null) {
                    bVar.setTotalDiscCount(numTryParse2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numTryParse3 = Ints.tryParse(this.f80101b);
                if (numTryParse3 != null) {
                    bVar.setTrackNumber(numTryParse3);
                    break;
                }
                break;
            case "ALBUM":
                bVar.setAlbumTitle(this.f80101b);
                break;
            case "GENRE":
                bVar.setGenre(this.f80101b);
                break;
            case "TITLE":
                bVar.setTitle(this.f80101b);
                break;
            case "DESCRIPTION":
                bVar.setDescription(this.f80101b);
                break;
            case "DISCNUMBER":
                Integer numTryParse4 = Ints.tryParse(this.f80101b);
                if (numTryParse4 != null) {
                    bVar.setDiscNumber(numTryParse4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                bVar.setAlbumArtist(this.f80101b);
                break;
            case "ARTIST":
                bVar.setArtist(this.f80101b);
                break;
        }
    }

    public String toString() {
        return "VC: " + this.f80100a + C3411b4.j.f36696b + this.f80101b;
    }
}
