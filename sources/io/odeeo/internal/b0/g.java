package io.odeeo.internal.b0;

import android.os.Parcel;
import android.os.Parcelable;
import io.odeeo.internal.s0.e0;
import io.odeeo.internal.s0.x;

/* JADX INFO: loaded from: classes10.dex */
public final class g extends b {
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f70404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f70405b;

    public class a implements Parcelable.Creator<g> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public g createFromParcel(Parcel parcel) {
            return new g(parcel.readLong(), parcel.readLong(), null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    public /* synthetic */ g(long j10, long j11, a aVar) {
        this(j10, j11);
    }

    public static g a(x xVar, long j10, e0 e0Var) {
        long jA = a(xVar, j10);
        return new g(jA, e0Var.adjustTsTimestamp(jA));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f70404a);
        parcel.writeLong(this.f70405b);
    }

    public g(long j10, long j11) {
        this.f70404a = j10;
        this.f70405b = j11;
    }

    public static long a(x xVar, long j10) {
        long unsignedByte = xVar.readUnsignedByte();
        if ((128 & unsignedByte) != 0) {
            return 8589934591L & ((((unsignedByte & 1) << 32) | xVar.readUnsignedInt()) + j10);
        }
        return -9223372036854775807L;
    }
}
