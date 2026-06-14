package io.odeeo.internal.b0;

import android.os.Parcel;
import android.os.Parcelable;
import io.odeeo.internal.s0.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class f extends io.odeeo.internal.b0.b {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f70390a;

    public class a implements Parcelable.Creator<f> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public f createFromParcel(Parcel parcel) {
            return new f(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f70391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f70392b;

        public /* synthetic */ b(int i10, long j10, a aVar) {
            this(i10, j10);
        }

        public static b b(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        public final void c(Parcel parcel) {
            parcel.writeInt(this.f70391a);
            parcel.writeLong(this.f70392b);
        }

        public b(int i10, long j10) {
            this.f70391a = i10;
            this.f70392b = j10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f70393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f70394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f70395c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f70396d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f70397e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<b> f70398f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f70399g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f70400h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f70401i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f70402j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f70403k;

        public c(long j10, boolean z10, boolean z11, boolean z12, List<b> list, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f70393a = j10;
            this.f70394b = z10;
            this.f70395c = z11;
            this.f70396d = z12;
            this.f70398f = Collections.unmodifiableList(list);
            this.f70397e = j11;
            this.f70399g = z13;
            this.f70400h = j12;
            this.f70401i = i10;
            this.f70402j = i11;
            this.f70403k = i12;
        }

        public static c b(x xVar) {
            ArrayList arrayList;
            boolean z10;
            long j10;
            boolean z11;
            long j11;
            int i10;
            int i11;
            int unsignedByte;
            boolean z12;
            boolean z13;
            long unsignedInt;
            long unsignedInt2 = xVar.readUnsignedInt();
            boolean z14 = (xVar.readUnsignedByte() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z14) {
                arrayList = arrayList2;
                z10 = false;
                j10 = -9223372036854775807L;
                z11 = false;
                j11 = -9223372036854775807L;
                i10 = 0;
                i11 = 0;
                unsignedByte = 0;
                z12 = false;
            } else {
                int unsignedByte2 = xVar.readUnsignedByte();
                boolean z15 = (unsignedByte2 & 128) != 0;
                boolean z16 = (unsignedByte2 & 64) != 0;
                boolean z17 = (unsignedByte2 & 32) != 0;
                long unsignedInt3 = z16 ? xVar.readUnsignedInt() : -9223372036854775807L;
                if (!z16) {
                    int unsignedByte3 = xVar.readUnsignedByte();
                    ArrayList arrayList3 = new ArrayList(unsignedByte3);
                    for (int i12 = 0; i12 < unsignedByte3; i12++) {
                        arrayList3.add(new b(xVar.readUnsignedByte(), xVar.readUnsignedInt(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z17) {
                    long unsignedByte4 = xVar.readUnsignedByte();
                    boolean z18 = (128 & unsignedByte4) != 0;
                    unsignedInt = ((((unsignedByte4 & 1) << 32) | xVar.readUnsignedInt()) * 1000) / 90;
                    z13 = z18;
                } else {
                    z13 = false;
                    unsignedInt = -9223372036854775807L;
                }
                int unsignedShort = xVar.readUnsignedShort();
                int unsignedByte5 = xVar.readUnsignedByte();
                z12 = z16;
                unsignedByte = xVar.readUnsignedByte();
                j11 = unsignedInt;
                arrayList = arrayList2;
                long j12 = unsignedInt3;
                i10 = unsignedShort;
                i11 = unsignedByte5;
                j10 = j12;
                boolean z19 = z15;
                z11 = z13;
                z10 = z19;
            }
            return new c(unsignedInt2, z14, z10, z12, arrayList, j10, z11, j11, i10, i11, unsignedByte);
        }

        public final void c(Parcel parcel) {
            parcel.writeLong(this.f70393a);
            parcel.writeByte(this.f70394b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f70395c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f70396d ? (byte) 1 : (byte) 0);
            int size = this.f70398f.size();
            parcel.writeInt(size);
            for (int i10 = 0; i10 < size; i10++) {
                this.f70398f.get(i10).c(parcel);
            }
            parcel.writeLong(this.f70397e);
            parcel.writeByte(this.f70399g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f70400h);
            parcel.writeInt(this.f70401i);
            parcel.writeInt(this.f70402j);
            parcel.writeInt(this.f70403k);
        }

        public c(Parcel parcel) {
            this.f70393a = parcel.readLong();
            this.f70394b = parcel.readByte() == 1;
            this.f70395c = parcel.readByte() == 1;
            this.f70396d = parcel.readByte() == 1;
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(b.b(parcel));
            }
            this.f70398f = Collections.unmodifiableList(arrayList);
            this.f70397e = parcel.readLong();
            this.f70399g = parcel.readByte() == 1;
            this.f70400h = parcel.readLong();
            this.f70401i = parcel.readInt();
            this.f70402j = parcel.readInt();
            this.f70403k = parcel.readInt();
        }

        public static c b(Parcel parcel) {
            return new c(parcel);
        }
    }

    public /* synthetic */ f(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static f a(x xVar) {
        int unsignedByte = xVar.readUnsignedByte();
        ArrayList arrayList = new ArrayList(unsignedByte);
        for (int i10 = 0; i10 < unsignedByte; i10++) {
            arrayList.add(c.b(xVar));
        }
        return new f(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int size = this.f70390a.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f70390a.get(i11).c(parcel);
        }
    }

    public f(List<c> list) {
        this.f70390a = Collections.unmodifiableList(list);
    }

    public f(Parcel parcel) {
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(c.b(parcel));
        }
        this.f70390a = Collections.unmodifiableList(arrayList);
    }
}
