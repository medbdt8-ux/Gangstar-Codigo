package io.odeeo.internal.z;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.s0.g0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class l extends h {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f76430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76431c;

    public class a implements Parcelable.Creator<l> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public l createFromParcel(Parcel parcel) {
            return new l(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public l[] newArray(int i10) {
            return new l[i10];
        }
    }

    public l(String str, @Nullable String str2, String str3) {
        super(str);
        this.f76430b = str2;
        this.f76431c = str3;
    }

    public static List<Integer> a(String str) {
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
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return g0.areEqual(this.f76419a, lVar.f76419a) && g0.areEqual(this.f76430b, lVar.f76430b) && g0.areEqual(this.f76431c, lVar.f76431c);
    }

    public int hashCode() {
        int iHashCode = (this.f76419a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f76430b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f76431c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.odeeo.internal.z.h, io.odeeo.internal.u.a.b
    public void populateMediaMetadata(a0.b bVar) {
        String str = this.f76419a;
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
            case 2569891:
                if (str.equals("TDAT")) {
                    b10 = 12;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b10 = 13;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b10 = 14;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b10 = 15;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b10 = 16;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b10 = 17;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b10 = 18;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b10 = 19;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b10 = 20;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b10 = 21;
                }
                break;
        }
        try {
            switch (b10) {
                case 0:
                case 10:
                    bVar.setAlbumTitle(this.f76431c);
                    break;
                case 1:
                case 11:
                    bVar.setComposer(this.f76431c);
                    break;
                case 2:
                case 12:
                    bVar.setRecordingMonth(Integer.valueOf(Integer.parseInt(this.f76431c.substring(2, 4)))).setRecordingDay(Integer.valueOf(Integer.parseInt(this.f76431c.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    bVar.setArtist(this.f76431c);
                    break;
                case 4:
                case 18:
                    bVar.setAlbumArtist(this.f76431c);
                    break;
                case 5:
                case 19:
                    bVar.setConductor(this.f76431c);
                    break;
                case 6:
                case 20:
                    String[] strArrSplit = g0.split(this.f76431c, "/");
                    bVar.setTrackNumber(Integer.valueOf(Integer.parseInt(strArrSplit[0]))).setTotalTrackCount(strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null);
                    break;
                case 7:
                case 16:
                    bVar.setTitle(this.f76431c);
                    break;
                case 8:
                case 15:
                    bVar.setWriter(this.f76431c);
                    break;
                case 9:
                case 21:
                    bVar.setRecordingYear(Integer.valueOf(Integer.parseInt(this.f76431c)));
                    break;
                case 13:
                    List<Integer> listA = a(this.f76431c);
                    int size = listA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.setRecordingDay(listA.get(2));
                            }
                        }
                        bVar.setRecordingMonth(listA.get(1));
                    }
                    bVar.setRecordingYear(listA.get(0));
                    break;
                case 14:
                    List<Integer> listA2 = a(this.f76431c);
                    int size2 = listA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.setReleaseDay(listA2.get(2));
                            }
                        }
                        bVar.setReleaseMonth(listA2.get(1));
                    }
                    bVar.setReleaseYear(listA2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // io.odeeo.internal.z.h
    public String toString() {
        return this.f76419a + ": description=" + this.f76430b + ": value=" + this.f76431c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f76419a);
        parcel.writeString(this.f76430b);
        parcel.writeString(this.f76431c);
    }

    public l(Parcel parcel) {
        super((String) g0.castNonNull(parcel.readString()));
        this.f76430b = parcel.readString();
        this.f76431c = (String) g0.castNonNull(parcel.readString());
    }
}
