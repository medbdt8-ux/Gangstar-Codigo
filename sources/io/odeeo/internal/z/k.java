package io.odeeo.internal.z;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.s0.g0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class k extends h {
    public static final Parcelable.Creator<k> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f76428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f76429c;

    public class a implements Parcelable.Creator<k> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public k[] newArray(int i10) {
            return new k[i10];
        }
    }

    public k(String str, byte[] bArr) {
        super("PRIV");
        this.f76428b = str;
        this.f76429c = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return g0.areEqual(this.f76428b, kVar.f76428b) && Arrays.equals(this.f76429c, kVar.f76429c);
    }

    public int hashCode() {
        String str = this.f76428b;
        return (((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.f76429c);
    }

    @Override // io.odeeo.internal.z.h
    public String toString() {
        return this.f76419a + ": owner=" + this.f76428b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f76428b);
        parcel.writeByteArray(this.f76429c);
    }

    public k(Parcel parcel) {
        super("PRIV");
        this.f76428b = (String) g0.castNonNull(parcel.readString());
        this.f76429c = (byte[]) g0.castNonNull(parcel.createByteArray());
    }
}
