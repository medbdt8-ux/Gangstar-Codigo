package io.odeeo.internal.b0;

import android.os.Parcel;
import android.os.Parcelable;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.x;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new C0944a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f70368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f70369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f70370c;

    /* JADX INFO: renamed from: io.odeeo.internal.b0.a$a, reason: collision with other inner class name */
    public class C0944a implements Parcelable.Creator<a> {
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

    public /* synthetic */ a(Parcel parcel, C0944a c0944a) {
        this(parcel);
    }

    public static a a(x xVar, int i10, long j10) {
        long unsignedInt = xVar.readUnsignedInt();
        int i11 = i10 - 4;
        byte[] bArr = new byte[i11];
        xVar.readBytes(bArr, 0, i11);
        return new a(unsignedInt, bArr, j10);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f70368a);
        parcel.writeLong(this.f70369b);
        parcel.writeByteArray(this.f70370c);
    }

    public a(long j10, byte[] bArr, long j11) {
        this.f70368a = j11;
        this.f70369b = j10;
        this.f70370c = bArr;
    }

    public a(Parcel parcel) {
        this.f70368a = parcel.readLong();
        this.f70369b = parcel.readLong();
        this.f70370c = (byte[]) g0.castNonNull(parcel.createByteArray());
    }
}
