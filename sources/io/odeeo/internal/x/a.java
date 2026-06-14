package io.odeeo.internal.x;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.u.a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements a.b {
    public static final Parcelable.Creator<a> CREATOR = new C1046a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f76272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f76275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f76276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f76277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f76278h;

    /* JADX INFO: renamed from: io.odeeo.internal.x.a$a, reason: collision with other inner class name */
    public class C1046a implements Parcelable.Creator<a> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f76271a = i10;
        this.f76272b = str;
        this.f76273c = str2;
        this.f76274d = i11;
        this.f76275e = i12;
        this.f76276f = i13;
        this.f76277g = i14;
        this.f76278h = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f76271a == aVar.f76271a && this.f76272b.equals(aVar.f76272b) && this.f76273c.equals(aVar.f76273c) && this.f76274d == aVar.f76274d && this.f76275e == aVar.f76275e && this.f76276f == aVar.f76276f && this.f76277g == aVar.f76277g && Arrays.equals(this.f76278h, aVar.f76278h);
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
        return ((((((((((((((this.f76271a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f76272b.hashCode()) * 31) + this.f76273c.hashCode()) * 31) + this.f76274d) * 31) + this.f76275e) * 31) + this.f76276f) * 31) + this.f76277g) * 31) + Arrays.hashCode(this.f76278h);
    }

    @Override // io.odeeo.internal.u.a.b
    public void populateMediaMetadata(a0.b bVar) {
        bVar.maybeSetArtworkData(this.f76278h, this.f76271a);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f76272b + ", description=" + this.f76273c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f76271a);
        parcel.writeString(this.f76272b);
        parcel.writeString(this.f76273c);
        parcel.writeInt(this.f76274d);
        parcel.writeInt(this.f76275e);
        parcel.writeInt(this.f76276f);
        parcel.writeInt(this.f76277g);
        parcel.writeByteArray(this.f76278h);
    }

    public a(Parcel parcel) {
        this.f76271a = parcel.readInt();
        this.f76272b = (String) g0.castNonNull(parcel.readString());
        this.f76273c = (String) g0.castNonNull(parcel.readString());
        this.f76274d = parcel.readInt();
        this.f76275e = parcel.readInt();
        this.f76276f = parcel.readInt();
        this.f76277g = parcel.readInt();
        this.f76278h = (byte[]) g0.castNonNull(parcel.createByteArray());
    }
}
