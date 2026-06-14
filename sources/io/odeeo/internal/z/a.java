package io.odeeo.internal.z;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.s0.g0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends h {
    public static final Parcelable.Creator<a> CREATOR = new C1053a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f76391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f76392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f76394e;

    /* JADX INFO: renamed from: io.odeeo.internal.z.a$a, reason: collision with other inner class name */
    public class C1053a implements Parcelable.Creator<a> {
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

    public a(String str, @Nullable String str2, int i10, byte[] bArr) {
        super("APIC");
        this.f76391b = str;
        this.f76392c = str2;
        this.f76393d = i10;
        this.f76394e = bArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f76393d == aVar.f76393d && g0.areEqual(this.f76391b, aVar.f76391b) && g0.areEqual(this.f76392c, aVar.f76392c) && Arrays.equals(this.f76394e, aVar.f76394e);
    }

    public int hashCode() {
        int i10 = (this.f76393d + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.f76391b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f76392c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f76394e);
    }

    @Override // io.odeeo.internal.z.h, io.odeeo.internal.u.a.b
    public void populateMediaMetadata(a0.b bVar) {
        bVar.maybeSetArtworkData(this.f76394e, this.f76393d);
    }

    @Override // io.odeeo.internal.z.h
    public String toString() {
        return this.f76419a + ": mimeType=" + this.f76391b + ", description=" + this.f76392c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f76391b);
        parcel.writeString(this.f76392c);
        parcel.writeInt(this.f76393d);
        parcel.writeByteArray(this.f76394e);
    }

    public a(Parcel parcel) {
        super("APIC");
        this.f76391b = (String) g0.castNonNull(parcel.readString());
        this.f76392c = parcel.readString();
        this.f76393d = parcel.readInt();
        this.f76394e = (byte[]) g0.castNonNull(parcel.createByteArray());
    }
}
