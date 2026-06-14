package io.odeeo.internal.a0;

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
    public static final Parcelable.Creator<a> CREATOR = new C0941a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f70275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f70276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f70277d;

    /* JADX INFO: renamed from: io.odeeo.internal.a0.a$a, reason: collision with other inner class name */
    public class C0941a implements Parcelable.Creator<a> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public /* synthetic */ a(Parcel parcel, C0941a c0941a) {
        this(parcel);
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
        return this.f70274a.equals(aVar.f70274a) && Arrays.equals(this.f70275b, aVar.f70275b) && this.f70276c == aVar.f70276c && this.f70277d == aVar.f70277d;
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
        return ((((((this.f70274a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.f70275b)) * 31) + this.f70276c) * 31) + this.f70277d;
    }

    @Override // io.odeeo.internal.u.a.b
    public /* bridge */ /* synthetic */ void populateMediaMetadata(a0.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "mdta: key=" + this.f70274a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f70274a);
        parcel.writeByteArray(this.f70275b);
        parcel.writeInt(this.f70276c);
        parcel.writeInt(this.f70277d);
    }

    public a(String str, byte[] bArr, int i10, int i11) {
        this.f70274a = str;
        this.f70275b = bArr;
        this.f70276c = i10;
        this.f70277d = i11;
    }

    public a(Parcel parcel) {
        this.f70274a = (String) g0.castNonNull(parcel.readString());
        this.f70275b = (byte[]) g0.castNonNull(parcel.createByteArray());
        this.f70276c = parcel.readInt();
        this.f70277d = parcel.readInt();
    }
}
