package io.odeeo.internal.z;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends h {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f76407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76409d;

    public class a implements Parcelable.Creator<e> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f76407b = str;
        this.f76408c = str2;
        this.f76409d = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return g0.areEqual(this.f76408c, eVar.f76408c) && g0.areEqual(this.f76407b, eVar.f76407b) && g0.areEqual(this.f76409d, eVar.f76409d);
    }

    public int hashCode() {
        String str = this.f76407b;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.f76408c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f76409d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // io.odeeo.internal.z.h
    public String toString() {
        return this.f76419a + ": language=" + this.f76407b + ", description=" + this.f76408c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f76419a);
        parcel.writeString(this.f76407b);
        parcel.writeString(this.f76409d);
    }

    public e(Parcel parcel) {
        super("COMM");
        this.f76407b = (String) g0.castNonNull(parcel.readString());
        this.f76408c = (String) g0.castNonNull(parcel.readString());
        this.f76409d = (String) g0.castNonNull(parcel.readString());
    }
}
