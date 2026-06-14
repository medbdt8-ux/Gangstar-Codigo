package io.odeeo.internal.z;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.s0.g0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class d extends h {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f76402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f76403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f76404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f76405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h[] f76406f;

    public class a implements Parcelable.Creator<d> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public d(String str, boolean z10, boolean z11, String[] strArr, h[] hVarArr) {
        super("CTOC");
        this.f76402b = str;
        this.f76403c = z10;
        this.f76404d = z11;
        this.f76405e = strArr;
        this.f76406f = hVarArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f76403c == dVar.f76403c && this.f76404d == dVar.f76404d && g0.areEqual(this.f76402b, dVar.f76402b) && Arrays.equals(this.f76405e, dVar.f76405e) && Arrays.equals(this.f76406f, dVar.f76406f);
    }

    public h getSubFrame(int i10) {
        return this.f76406f[i10];
    }

    public int getSubFrameCount() {
        return this.f76406f.length;
    }

    public int hashCode() {
        int i10 = ((((this.f76403c ? 1 : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + (this.f76404d ? 1 : 0)) * 31;
        String str = this.f76402b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f76402b);
        parcel.writeByte(this.f76403c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76404d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f76405e);
        parcel.writeInt(this.f76406f.length);
        for (h hVar : this.f76406f) {
            parcel.writeParcelable(hVar, 0);
        }
    }

    public d(Parcel parcel) {
        super("CTOC");
        this.f76402b = (String) g0.castNonNull(parcel.readString());
        this.f76403c = parcel.readByte() != 0;
        this.f76404d = parcel.readByte() != 0;
        this.f76405e = (String[]) g0.castNonNull(parcel.createStringArray());
        int i10 = parcel.readInt();
        this.f76406f = new h[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f76406f[i11] = (h) parcel.readParcelable(h.class.getClassLoader());
        }
    }
}
