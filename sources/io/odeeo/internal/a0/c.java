package io.odeeo.internal.a0;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import io.odeeo.internal.a0.c;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.u.a;
import io.odeeo.internal.v0.p;
import io.odeeo.internal.w0.y;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements a.b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<b> f70283a;

    public class a implements Parcelable.Creator<c> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public c createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, b.class.getClassLoader());
            return new c(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public static final class b implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f70285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f70286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f70287c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Comparator<b> f70284d = new Comparator() { // from class: xa.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                c.b bVar = (c.b) obj;
                c.b bVar2 = (c.b) obj2;
                return y.start().compare(bVar.f70285a, bVar2.f70285a).compare(bVar.f70286b, bVar2.f70286b).compare(bVar.f70287c, bVar2.f70287c).result();
            }
        };
        public static final Parcelable.Creator<b> CREATOR = new a();

        public class a implements Parcelable.Creator<b> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public b createFromParcel(Parcel parcel) {
                return new b(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(long j10, long j11, int i10) {
            io.odeeo.internal.s0.a.checkArgument(j10 < j11);
            this.f70285a = j10;
            this.f70286b = j11;
            this.f70287c = i10;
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
            return this.f70285a == bVar.f70285a && this.f70286b == bVar.f70286b && this.f70287c == bVar.f70287c;
        }

        public int hashCode() {
            return p.hashCode(Long.valueOf(this.f70285a), Long.valueOf(this.f70286b), Integer.valueOf(this.f70287c));
        }

        public String toString() {
            return g0.formatInvariant("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f70285a), Long.valueOf(this.f70286b), Integer.valueOf(this.f70287c));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f70285a);
            parcel.writeLong(this.f70286b);
            parcel.writeInt(this.f70287c);
        }
    }

    public c(List<b> list) {
        this.f70283a = list;
        io.odeeo.internal.s0.a.checkArgument(!a(list));
    }

    public static boolean a(List<b> list) {
        if (list.isEmpty()) {
            return false;
        }
        long j10 = list.get(0).f70286b;
        for (int i10 = 1; i10 < list.size(); i10++) {
            if (list.get(i10).f70285a < j10) {
                return true;
            }
            j10 = list.get(i10).f70286b;
        }
        return false;
    }

    @Override // android.os.Parcelable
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
        return this.f70283a.equals(((c) obj).f70283a);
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
        return this.f70283a.hashCode();
    }

    @Override // io.odeeo.internal.u.a.b
    public /* bridge */ /* synthetic */ void populateMediaMetadata(a0.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f70283a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.f70283a);
    }
}
