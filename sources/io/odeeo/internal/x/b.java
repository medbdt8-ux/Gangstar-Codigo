package io.odeeo.internal.x;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.C3411b4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.u.a;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements a.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f76280b;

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

    public b(String str, String str2) {
        this.f76279a = str;
        this.f76280b = str2;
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
        return this.f76279a.equals(bVar.f76279a) && this.f76280b.equals(bVar.f76280b);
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
        return ((this.f76279a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f76280b.hashCode();
    }

    @Override // io.odeeo.internal.u.a.b
    public void populateMediaMetadata(a0.b bVar) {
        String str = this.f76279a;
        str.hashCode();
        switch (str) {
            case "ALBUM":
                bVar.setAlbumTitle(this.f76280b);
                break;
            case "TITLE":
                bVar.setTitle(this.f76280b);
                break;
            case "DESCRIPTION":
                bVar.setDescription(this.f76280b);
                break;
            case "ALBUMARTIST":
                bVar.setAlbumArtist(this.f76280b);
                break;
            case "ARTIST":
                bVar.setArtist(this.f76280b);
                break;
        }
    }

    public String toString() {
        return "VC: " + this.f76279a + C3411b4.j.f36696b + this.f76280b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f76279a);
        parcel.writeString(this.f76280b);
    }

    public b(Parcel parcel) {
        this.f76279a = (String) g0.castNonNull(parcel.readString());
        this.f76280b = (String) g0.castNonNull(parcel.readString());
    }
}
