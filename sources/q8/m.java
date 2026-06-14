package q8;

import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.metadata.id3.Id3Util;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class m extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f81995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImmutableList f81997d;

    /* JADX WARN: Multi-variable type inference failed */
    public m(String str, @Nullable String str2, List<String> list) {
        super(str);
        Assertions.checkArgument(!list.isEmpty());
        this.f81995b = str2;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        this.f81997d = immutableListCopyOf;
        this.f81996c = (String) immutableListCopyOf.get(0);
    }

    private static List a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return Objects.equals(this.f81984a, mVar.f81984a) && Objects.equals(this.f81995b, mVar.f81995b) && this.f81997d.equals(mVar.f81997d);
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
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f81984a.hashCode()) * 31;
        String str = this.f81995b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f81997d.hashCode();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // q8.i, io.bidmachine.media3.common.r.a
    public void populateMediaMetadata(MediaMetadata.b bVar) {
        String str = this.f81984a;
        str.hashCode();
        byte b10 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b10 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b10 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b10 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b10 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b10 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b10 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b10 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b10 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b10 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b10 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b10 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b10 = 11;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    b10 = 12;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b10 = 13;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b10 = 14;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b10 = 15;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b10 = 16;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b10 = 17;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b10 = 18;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b10 = 19;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b10 = 20;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b10 = 21;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b10 = 22;
                }
                break;
        }
        try {
            switch (b10) {
                case 0:
                case 10:
                    bVar.setAlbumTitle((CharSequence) this.f81997d.get(0));
                    break;
                case 1:
                case 11:
                    bVar.setComposer((CharSequence) this.f81997d.get(0));
                    break;
                case 2:
                case 13:
                    String str2 = (String) this.f81997d.get(0);
                    bVar.setRecordingMonth(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).setRecordingDay(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 18:
                    bVar.setArtist((CharSequence) this.f81997d.get(0));
                    break;
                case 4:
                case 19:
                    bVar.setAlbumArtist((CharSequence) this.f81997d.get(0));
                    break;
                case 5:
                case 20:
                    bVar.setConductor((CharSequence) this.f81997d.get(0));
                    break;
                case 6:
                case 21:
                    String[] strArrSplit = Util.split((String) this.f81997d.get(0), "/");
                    bVar.setTrackNumber(Integer.valueOf(Integer.parseInt(strArrSplit[0]))).setTotalTrackCount(strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null);
                    break;
                case 7:
                case 17:
                    bVar.setTitle((CharSequence) this.f81997d.get(0));
                    break;
                case 8:
                case 16:
                    bVar.setWriter((CharSequence) this.f81997d.get(0));
                    break;
                case 9:
                case 22:
                    bVar.setRecordingYear(Integer.valueOf(Integer.parseInt((String) this.f81997d.get(0))));
                    break;
                case 12:
                    Integer numTryParse = Ints.tryParse((String) this.f81997d.get(0));
                    if (numTryParse != null) {
                        String strResolveV1Genre = Id3Util.resolveV1Genre(numTryParse.intValue());
                        if (strResolveV1Genre != null) {
                            bVar.setGenre(strResolveV1Genre);
                        }
                    } else {
                        bVar.setGenre((CharSequence) this.f81997d.get(0));
                    }
                    break;
                case 14:
                    List listA = a((String) this.f81997d.get(0));
                    int size = listA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.setRecordingDay((Integer) listA.get(2));
                            }
                        }
                        bVar.setRecordingMonth((Integer) listA.get(1));
                    }
                    bVar.setRecordingYear((Integer) listA.get(0));
                    break;
                case 15:
                    List listA2 = a((String) this.f81997d.get(0));
                    int size2 = listA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.setReleaseDay((Integer) listA2.get(2));
                            }
                        }
                        bVar.setReleaseMonth((Integer) listA2.get(1));
                    }
                    bVar.setReleaseYear((Integer) listA2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // q8.i
    public String toString() {
        return this.f81984a + ": description=" + this.f81995b + ": values=" + this.f81997d;
    }

    @Deprecated
    public m(String str, @Nullable String str2, String str3) {
        this(str, str2, ImmutableList.of(str3));
    }
}
