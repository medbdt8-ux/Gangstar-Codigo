package io.odeeo.internal.z;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.s0.g0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class f extends h {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f76410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f76413e;

    public class a implements Parcelable.Creator<f> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f76410b = str;
        this.f76411c = str2;
        this.f76412d = str3;
        this.f76413e = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return g0.areEqual(this.f76410b, fVar.f76410b) && g0.areEqual(this.f76411c, fVar.f76411c) && g0.areEqual(this.f76412d, fVar.f76412d) && Arrays.equals(this.f76413e, fVar.f76413e);
    }

    public int hashCode() {
        String str = this.f76410b;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.f76411c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f76412d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f76413e);
    }

    @Override // io.odeeo.internal.z.h
    public String toString() {
        return this.f76419a + ": mimeType=" + this.f76410b + ", filename=" + this.f76411c + ", description=" + this.f76412d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f76410b);
        parcel.writeString(this.f76411c);
        parcel.writeString(this.f76412d);
        parcel.writeByteArray(this.f76413e);
    }

    public f(Parcel parcel) {
        super("GEOB");
        this.f76410b = (String) g0.castNonNull(parcel.readString());
        this.f76411c = (String) g0.castNonNull(parcel.readString());
        this.f76412d = (String) g0.castNonNull(parcel.readString());
        this.f76413e = (byte[]) g0.castNonNull(parcel.createByteArray());
    }
}
