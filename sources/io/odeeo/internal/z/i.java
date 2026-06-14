package io.odeeo.internal.z;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class i extends h {
    public static final Parcelable.Creator<i> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f76420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76422d;

    public class a implements Parcelable.Creator<i> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public i createFromParcel(Parcel parcel) {
            return new i(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public i[] newArray(int i10) {
            return new i[i10];
        }
    }

    public i(String str, String str2, String str3) {
        super("----");
        this.f76420b = str;
        this.f76421c = str2;
        this.f76422d = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return g0.areEqual(this.f76421c, iVar.f76421c) && g0.areEqual(this.f76420b, iVar.f76420b) && g0.areEqual(this.f76422d, iVar.f76422d);
    }

    public int hashCode() {
        String str = this.f76420b;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.f76421c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f76422d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // io.odeeo.internal.z.h
    public String toString() {
        return this.f76419a + ": domain=" + this.f76420b + ", description=" + this.f76421c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f76419a);
        parcel.writeString(this.f76420b);
        parcel.writeString(this.f76422d);
    }

    public i(Parcel parcel) {
        super("----");
        this.f76420b = (String) g0.castNonNull(parcel.readString());
        this.f76421c = (String) g0.castNonNull(parcel.readString());
        this.f76422d = (String) g0.castNonNull(parcel.readString());
    }
}
