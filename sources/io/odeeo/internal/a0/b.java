package io.odeeo.internal.a0;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.u.a;
import io.odeeo.internal.y0.e;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements a.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f70278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f70279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f70280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f70281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f70282e;

    public class a implements Parcelable.Creator<b> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public /* synthetic */ b(Parcel parcel, a aVar) {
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
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f70278a == bVar.f70278a && this.f70279b == bVar.f70279b && this.f70280c == bVar.f70280c && this.f70281d == bVar.f70281d && this.f70282e == bVar.f70282e;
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
        return ((((((((e.hashCode(this.f70278a) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + e.hashCode(this.f70279b)) * 31) + e.hashCode(this.f70280c)) * 31) + e.hashCode(this.f70281d)) * 31) + e.hashCode(this.f70282e);
    }

    @Override // io.odeeo.internal.u.a.b
    public /* bridge */ /* synthetic */ void populateMediaMetadata(a0.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f70278a + ", photoSize=" + this.f70279b + ", photoPresentationTimestampUs=" + this.f70280c + ", videoStartPosition=" + this.f70281d + ", videoSize=" + this.f70282e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f70278a);
        parcel.writeLong(this.f70279b);
        parcel.writeLong(this.f70280c);
        parcel.writeLong(this.f70281d);
        parcel.writeLong(this.f70282e);
    }

    public b(long j10, long j11, long j12, long j13, long j14) {
        this.f70278a = j10;
        this.f70279b = j11;
        this.f70280c = j12;
        this.f70281d = j13;
        this.f70282e = j14;
    }

    public b(Parcel parcel) {
        this.f70278a = parcel.readLong();
        this.f70279b = parcel.readLong();
        this.f70280c = parcel.readLong();
        this.f70281d = parcel.readLong();
        this.f70282e = parcel.readLong();
    }
}
