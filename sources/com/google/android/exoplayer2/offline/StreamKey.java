package com.google.android.exoplayer2.offline;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23428c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23429e;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public StreamKey[] newArray(int i10) {
            return new StreamKey[i10];
        }
    }

    public StreamKey(int i10, int i11) {
        this(0, i10, i11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamKey.class != obj.getClass()) {
            return false;
        }
        StreamKey streamKey = (StreamKey) obj;
        return this.f23426a == streamKey.f23426a && this.f23427b == streamKey.f23427b && this.f23428c == streamKey.f23428c;
    }

    public int hashCode() {
        return (((this.f23426a * 31) + this.f23427b) * 31) + this.f23428c;
    }

    public String toString() {
        return this.f23426a + "." + this.f23427b + "." + this.f23428c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f23426a);
        parcel.writeInt(this.f23427b);
        parcel.writeInt(this.f23428c);
    }

    public StreamKey(int i10, int i11, int i12) {
        this.f23426a = i10;
        this.f23427b = i11;
        this.f23428c = i12;
        this.f23429e = i12;
    }

    @Override // java.lang.Comparable
    public int compareTo(StreamKey streamKey) {
        int i10 = this.f23426a - streamKey.f23426a;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f23427b - streamKey.f23427b;
        return i11 == 0 ? this.f23428c - streamKey.f23428c : i11;
    }

    StreamKey(Parcel parcel) {
        this.f23426a = parcel.readInt();
        this.f23427b = parcel.readInt();
        int i10 = parcel.readInt();
        this.f23428c = i10;
        this.f23429e = i10;
    }
}
