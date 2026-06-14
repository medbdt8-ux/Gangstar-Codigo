package com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends o {
    public static final Parcelable.Creator<f> CREATOR = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o[] f17695g;

    public f(String str, int i10, int i11, long j10, long j11, o[] oVarArr) {
        super("CHAP");
        this.f17690b = str;
        this.f17691c = i10;
        this.f17692d = i11;
        this.f17693e = j10;
        this.f17694f = j11;
        this.f17695g = oVarArr;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.o, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f17691c == fVar.f17691c && this.f17692d == fVar.f17692d && this.f17693e == fVar.f17693e && this.f17694f == fVar.f17694f && z.a(this.f17690b, fVar.f17690b) && Arrays.equals(this.f17695g, fVar.f17695g);
    }

    public final int hashCode() {
        int i10 = (((((((this.f17691c + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f17692d) * 31) + ((int) this.f17693e)) * 31) + ((int) this.f17694f)) * 31;
        String str = this.f17690b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17690b);
        parcel.writeInt(this.f17691c);
        parcel.writeInt(this.f17692d);
        parcel.writeLong(this.f17693e);
        parcel.writeLong(this.f17694f);
        parcel.writeInt(this.f17695g.length);
        for (o oVar : this.f17695g) {
            parcel.writeParcelable(oVar, 0);
        }
    }

    public f(Parcel parcel) {
        super("CHAP");
        this.f17690b = parcel.readString();
        this.f17691c = parcel.readInt();
        this.f17692d = parcel.readInt();
        this.f17693e = parcel.readLong();
        this.f17694f = parcel.readLong();
        int i10 = parcel.readInt();
        this.f17695g = new o[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f17695g[i11] = (o) parcel.readParcelable(o.class.getClassLoader());
        }
    }
}
