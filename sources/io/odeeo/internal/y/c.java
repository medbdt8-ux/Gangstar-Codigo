package io.odeeo.internal.y;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.u.a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements a.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f76337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f76338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f76339c;

    public class a implements Parcelable.Creator<c> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(byte[] bArr, @Nullable String str, @Nullable String str2) {
        this.f76337a = bArr;
        this.f76338b = str;
        this.f76339c = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f76337a, ((c) obj).f76337a);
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
        return Arrays.hashCode(this.f76337a);
    }

    @Override // io.odeeo.internal.u.a.b
    public void populateMediaMetadata(a0.b bVar) {
        String str = this.f76338b;
        if (str != null) {
            bVar.setTitle(str);
        }
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f76338b, this.f76339c, Integer.valueOf(this.f76337a.length));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByteArray(this.f76337a);
        parcel.writeString(this.f76338b);
        parcel.writeString(this.f76339c);
    }

    public c(Parcel parcel) {
        this.f76337a = (byte[]) io.odeeo.internal.s0.a.checkNotNull(parcel.createByteArray());
        this.f76338b = parcel.readString();
        this.f76339c = parcel.readString();
    }
}
