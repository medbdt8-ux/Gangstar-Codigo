package io.odeeo.internal.z;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.s0.g0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends h {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f76396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f76399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f76400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h[] f76401g;

    public class a implements Parcelable.Creator<c> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(String str, int i10, int i11, long j10, long j11, h[] hVarArr) {
        super("CHAP");
        this.f76396b = str;
        this.f76397c = i10;
        this.f76398d = i11;
        this.f76399e = j10;
        this.f76400f = j11;
        this.f76401g = hVarArr;
    }

    @Override // io.odeeo.internal.z.h, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f76397c == cVar.f76397c && this.f76398d == cVar.f76398d && this.f76399e == cVar.f76399e && this.f76400f == cVar.f76400f && g0.areEqual(this.f76396b, cVar.f76396b) && Arrays.equals(this.f76401g, cVar.f76401g);
    }

    public h getSubFrame(int i10) {
        return this.f76401g[i10];
    }

    public int getSubFrameCount() {
        return this.f76401g.length;
    }

    public int hashCode() {
        int i10 = (((((((this.f76397c + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f76398d) * 31) + ((int) this.f76399e)) * 31) + ((int) this.f76400f)) * 31;
        String str = this.f76396b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f76396b);
        parcel.writeInt(this.f76397c);
        parcel.writeInt(this.f76398d);
        parcel.writeLong(this.f76399e);
        parcel.writeLong(this.f76400f);
        parcel.writeInt(this.f76401g.length);
        for (h hVar : this.f76401g) {
            parcel.writeParcelable(hVar, 0);
        }
    }

    public c(Parcel parcel) {
        super("CHAP");
        this.f76396b = (String) g0.castNonNull(parcel.readString());
        this.f76397c = parcel.readInt();
        this.f76398d = parcel.readInt();
        this.f76399e = parcel.readLong();
        this.f76400f = parcel.readLong();
        int i10 = parcel.readInt();
        this.f76401g = new h[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f76401g[i11] = (h) parcel.readParcelable(h.class.getClassLoader());
        }
    }
}
