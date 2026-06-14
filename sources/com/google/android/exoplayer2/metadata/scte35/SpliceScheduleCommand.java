package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f23242a;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public SpliceScheduleCommand[] newArray(int i10) {
            return new SpliceScheduleCommand[i10];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f23244b;

        /* synthetic */ b(int i10, long j10, a aVar) {
            this(i10, j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Parcel parcel) {
            parcel.writeInt(this.f23243a);
            parcel.writeLong(this.f23244b);
        }

        private b(int i10, long j10) {
            this.f23243a = i10;
            this.f23244b = j10;
        }
    }

    /* synthetic */ SpliceScheduleCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    static SpliceScheduleCommand c(q qVar) {
        int unsignedByte = qVar.readUnsignedByte();
        ArrayList arrayList = new ArrayList(unsignedByte);
        for (int i10 = 0; i10 < unsignedByte; i10++) {
            arrayList.add(c.e(qVar));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // com.google.android.exoplayer2.metadata.scte35.SpliceCommand, com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // com.google.android.exoplayer2.metadata.scte35.SpliceCommand, com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    @Override // com.google.android.exoplayer2.metadata.scte35.SpliceCommand, com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* bridge */ /* synthetic */ void populateMediaMetadata(n2.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int size = this.f23242a.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            ((c) this.f23242a.get(i11)).f(parcel);
        }
    }

    private SpliceScheduleCommand(List list) {
        this.f23242a = Collections.unmodifiableList(list);
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(c.d(parcel));
        }
        this.f23242a = Collections.unmodifiableList(arrayList);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f23245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f23246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f23247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f23248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f23249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List f23250f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f23251g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f23252h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f23253i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f23254j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f23255k;

        private c(long j10, boolean z10, boolean z11, boolean z12, List list, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f23245a = j10;
            this.f23246b = z10;
            this.f23247c = z11;
            this.f23248d = z12;
            this.f23250f = Collections.unmodifiableList(list);
            this.f23249e = j11;
            this.f23251g = z13;
            this.f23252h = j12;
            this.f23253i = i10;
            this.f23254j = i11;
            this.f23255k = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c d(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c e(q qVar) {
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
            long unsignedInt2 = qVar.readUnsignedInt();
            boolean z14 = (qVar.readUnsignedByte() & 128) != 0;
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
                int unsignedByte2 = qVar.readUnsignedByte();
                boolean z15 = (unsignedByte2 & 128) != 0;
                boolean z16 = (unsignedByte2 & 64) != 0;
                boolean z17 = (unsignedByte2 & 32) != 0;
                long unsignedInt3 = z16 ? qVar.readUnsignedInt() : -9223372036854775807L;
                if (!z16) {
                    int unsignedByte3 = qVar.readUnsignedByte();
                    ArrayList arrayList3 = new ArrayList(unsignedByte3);
                    for (int i12 = 0; i12 < unsignedByte3; i12++) {
                        arrayList3.add(new b(qVar.readUnsignedByte(), qVar.readUnsignedInt(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z17) {
                    long unsignedByte4 = qVar.readUnsignedByte();
                    boolean z18 = (128 & unsignedByte4) != 0;
                    unsignedInt = ((((unsignedByte4 & 1) << 32) | qVar.readUnsignedInt()) * 1000) / 90;
                    z13 = z18;
                } else {
                    z13 = false;
                    unsignedInt = -9223372036854775807L;
                }
                int unsignedShort = qVar.readUnsignedShort();
                int unsignedByte5 = qVar.readUnsignedByte();
                z12 = z16;
                unsignedByte = qVar.readUnsignedByte();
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

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Parcel parcel) {
            parcel.writeLong(this.f23245a);
            parcel.writeByte(this.f23246b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f23247c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f23248d ? (byte) 1 : (byte) 0);
            int size = this.f23250f.size();
            parcel.writeInt(size);
            for (int i10 = 0; i10 < size; i10++) {
                ((b) this.f23250f.get(i10)).d(parcel);
            }
            parcel.writeLong(this.f23249e);
            parcel.writeByte(this.f23251g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f23252h);
            parcel.writeInt(this.f23253i);
            parcel.writeInt(this.f23254j);
            parcel.writeInt(this.f23255k);
        }

        private c(Parcel parcel) {
            this.f23245a = parcel.readLong();
            this.f23246b = parcel.readByte() == 1;
            this.f23247c = parcel.readByte() == 1;
            this.f23248d = parcel.readByte() == 1;
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(b.c(parcel));
            }
            this.f23250f = Collections.unmodifiableList(arrayList);
            this.f23249e = parcel.readLong();
            this.f23251g = parcel.readByte() == 1;
            this.f23252h = parcel.readLong();
            this.f23253i = parcel.readInt();
            this.f23254j = parcel.readInt();
            this.f23255k = parcel.readInt();
        }
    }
}
