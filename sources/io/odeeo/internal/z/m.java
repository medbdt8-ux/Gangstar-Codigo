package io.odeeo.internal.z;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class m extends h {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f76432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76433c;

    public class a implements Parcelable.Creator<m> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    public m(String str, @Nullable String str2, String str3) {
        super(str);
        this.f76432b = str2;
        this.f76433c = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return this.f76419a.equals(mVar.f76419a) && g0.areEqual(this.f76432b, mVar.f76432b) && g0.areEqual(this.f76433c, mVar.f76433c);
    }

    public int hashCode() {
        int iHashCode = (this.f76419a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f76432b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f76433c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // io.odeeo.internal.z.h
    public String toString() {
        return this.f76419a + ": url=" + this.f76433c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f76419a);
        parcel.writeString(this.f76432b);
        parcel.writeString(this.f76433c);
    }

    public m(Parcel parcel) {
        super((String) g0.castNonNull(parcel.readString()));
        this.f76432b = parcel.readString();
        this.f76433c = (String) g0.castNonNull(parcel.readString());
    }
}
