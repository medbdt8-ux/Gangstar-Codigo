package io.odeeo.internal.y;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.u.a;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements a.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f76332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f76333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f76334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f76335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f76336f;

    public class a implements Parcelable.Creator<b> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b(int i10, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, int i11) {
        io.odeeo.internal.s0.a.checkArgument(i11 == -1 || i11 > 0);
        this.f76331a = i10;
        this.f76332b = str;
        this.f76333c = str2;
        this.f76334d = str3;
        this.f76335e = z10;
        this.f76336f = i11;
    }

    @Nullable
    public static b parse(Map<String, List<String>> map) {
        boolean z10;
        int i10;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i11;
        int i12;
        int i13;
        List<String> list = map.get("icy-br");
        boolean z11 = true;
        int i14 = -1;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i13 = Integer.parseInt(str4) * 1000;
            } catch (NumberFormatException unused) {
                i13 = -1;
            }
            if (i13 > 0) {
                z10 = true;
                i10 = i13;
            } else {
                try {
                    p.w("IcyHeaders", "Invalid bitrate: " + str4);
                    z10 = false;
                    i10 = -1;
                } catch (NumberFormatException unused2) {
                    p.w("IcyHeaders", "Invalid bitrate header: " + str4);
                    z10 = false;
                    i10 = i13;
                }
            }
        } else {
            z10 = false;
            i10 = -1;
        }
        List<String> list2 = map.get("icy-genre");
        if (list2 != null) {
            str = list2.get(0);
            z10 = true;
        } else {
            str = null;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str2 = list3.get(0);
            z10 = true;
        } else {
            str2 = null;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str3 = list4.get(0);
            z10 = true;
        } else {
            str3 = null;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                i12 = Integer.parseInt(str5);
            } catch (NumberFormatException unused3) {
            }
            if (i12 > 0) {
                i11 = i12;
            } else {
                try {
                    p.w("IcyHeaders", "Invalid metadata interval: " + str5);
                } catch (NumberFormatException unused4) {
                    i14 = i12;
                    p.w("IcyHeaders", "Invalid metadata interval: " + str5);
                }
                z11 = z10;
                i11 = i14;
            }
        } else {
            z11 = z10;
            i11 = i14;
        }
        if (z11) {
            return new b(i10, str, str2, str3, zEquals, i11);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f76331a == bVar.f76331a && g0.areEqual(this.f76332b, bVar.f76332b) && g0.areEqual(this.f76333c, bVar.f76333c) && g0.areEqual(this.f76334d, bVar.f76334d) && this.f76335e == bVar.f76335e && this.f76336f == bVar.f76336f;
    }

    @Override // io.odeeo.internal.u.a.b
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // io.odeeo.internal.u.a.b
    @Nullable
    public /* bridge */ /* synthetic */ t getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    public int hashCode() {
        int i10 = (this.f76331a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f76332b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f76333c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f76334d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f76335e ? 1 : 0)) * 31) + this.f76336f;
    }

    @Override // io.odeeo.internal.u.a.b
    public void populateMediaMetadata(a0.b bVar) {
        String str = this.f76333c;
        if (str != null) {
            bVar.setStation(str);
        }
        String str2 = this.f76332b;
        if (str2 != null) {
            bVar.setGenre(str2);
        }
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f76333c + "\", genre=\"" + this.f76332b + "\", bitrate=" + this.f76331a + ", metadataInterval=" + this.f76336f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f76331a);
        parcel.writeString(this.f76332b);
        parcel.writeString(this.f76333c);
        parcel.writeString(this.f76334d);
        g0.writeBoolean(parcel, this.f76335e);
        parcel.writeInt(this.f76336f);
    }

    public b(Parcel parcel) {
        this.f76331a = parcel.readInt();
        this.f76332b = parcel.readString();
        this.f76333c = parcel.readString();
        this.f76334d = parcel.readString();
        this.f76335e = g0.readBoolean(parcel);
        this.f76336f = parcel.readInt();
    }
}
