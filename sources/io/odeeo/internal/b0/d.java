package io.odeeo.internal.b0;

import android.os.Parcel;
import android.os.Parcelable;
import io.odeeo.internal.s0.e0;
import io.odeeo.internal.s0.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class d extends io.odeeo.internal.b0.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f70374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f70375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f70376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f70377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f70378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f70379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f70380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<b> f70381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f70382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f70383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f70384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f70385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f70386m;

    public class a implements Parcelable.Creator<d> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f70387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f70388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f70389c;

        public /* synthetic */ b(int i10, long j10, long j11, a aVar) {
            this(i10, j10, j11);
        }

        public static b createFromParcel(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void writeToParcel(Parcel parcel) {
            parcel.writeInt(this.f70387a);
            parcel.writeLong(this.f70388b);
            parcel.writeLong(this.f70389c);
        }

        public b(int i10, long j10, long j11) {
            this.f70387a = i10;
            this.f70388b = j10;
            this.f70389c = j11;
        }
    }

    public /* synthetic */ d(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static d a(x xVar, long j10, e0 e0Var) {
        List list;
        boolean z10;
        boolean z11;
        long j11;
        boolean z12;
        long j12;
        int unsignedShort;
        int unsignedByte;
        int unsignedByte2;
        boolean z13;
        boolean z14;
        long unsignedInt;
        long unsignedInt2 = xVar.readUnsignedInt();
        boolean z15 = (xVar.readUnsignedByte() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z15) {
            list = listEmptyList;
            z10 = false;
            z11 = false;
            j11 = -9223372036854775807L;
            z12 = false;
            j12 = -9223372036854775807L;
            unsignedShort = 0;
            unsignedByte = 0;
            unsignedByte2 = 0;
            z13 = false;
        } else {
            int unsignedByte3 = xVar.readUnsignedByte();
            boolean z16 = (unsignedByte3 & 128) != 0;
            boolean z17 = (unsignedByte3 & 64) != 0;
            boolean z18 = (unsignedByte3 & 32) != 0;
            boolean z19 = (unsignedByte3 & 16) != 0;
            long jA = (!z17 || z19) ? -9223372036854775807L : g.a(xVar, j10);
            if (!z17) {
                int unsignedByte4 = xVar.readUnsignedByte();
                ArrayList arrayList = new ArrayList(unsignedByte4);
                for (int i10 = 0; i10 < unsignedByte4; i10++) {
                    int unsignedByte5 = xVar.readUnsignedByte();
                    long jA2 = !z19 ? g.a(xVar, j10) : -9223372036854775807L;
                    arrayList.add(new b(unsignedByte5, jA2, e0Var.adjustTsTimestamp(jA2), null));
                }
                listEmptyList = arrayList;
            }
            if (z18) {
                long unsignedByte6 = xVar.readUnsignedByte();
                boolean z20 = (128 & unsignedByte6) != 0;
                unsignedInt = ((((unsignedByte6 & 1) << 32) | xVar.readUnsignedInt()) * 1000) / 90;
                z14 = z20;
            } else {
                z14 = false;
                unsignedInt = -9223372036854775807L;
            }
            unsignedShort = xVar.readUnsignedShort();
            z13 = z17;
            unsignedByte = xVar.readUnsignedByte();
            unsignedByte2 = xVar.readUnsignedByte();
            list = listEmptyList;
            long j13 = jA;
            z12 = z14;
            j12 = unsignedInt;
            z11 = z19;
            z10 = z16;
            j11 = j13;
        }
        return new d(unsignedInt2, z15, z10, z13, z11, j11, e0Var.adjustTsTimestamp(j11), list, z12, j12, unsignedShort, unsignedByte, unsignedByte2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f70374a);
        parcel.writeByte(this.f70375b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f70376c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f70377d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f70378e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f70379f);
        parcel.writeLong(this.f70380g);
        int size = this.f70381h.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f70381h.get(i11).writeToParcel(parcel);
        }
        parcel.writeByte(this.f70382i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f70383j);
        parcel.writeInt(this.f70384k);
        parcel.writeInt(this.f70385l);
        parcel.writeInt(this.f70386m);
    }

    public d(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List<b> list, boolean z14, long j13, int i10, int i11, int i12) {
        this.f70374a = j10;
        this.f70375b = z10;
        this.f70376c = z11;
        this.f70377d = z12;
        this.f70378e = z13;
        this.f70379f = j11;
        this.f70380g = j12;
        this.f70381h = Collections.unmodifiableList(list);
        this.f70382i = z14;
        this.f70383j = j13;
        this.f70384k = i10;
        this.f70385l = i11;
        this.f70386m = i12;
    }

    public d(Parcel parcel) {
        this.f70374a = parcel.readLong();
        this.f70375b = parcel.readByte() == 1;
        this.f70376c = parcel.readByte() == 1;
        this.f70377d = parcel.readByte() == 1;
        this.f70378e = parcel.readByte() == 1;
        this.f70379f = parcel.readLong();
        this.f70380g = parcel.readLong();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(b.createFromParcel(parcel));
        }
        this.f70381h = Collections.unmodifiableList(arrayList);
        this.f70382i = parcel.readByte() == 1;
        this.f70383j = parcel.readLong();
        this.f70384k = parcel.readInt();
        this.f70385l = parcel.readInt();
        this.f70386m = parcel.readInt();
    }
}
