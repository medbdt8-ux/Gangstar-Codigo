package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f23227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23228c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f23229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f23230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f23231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f23232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f23233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f23234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f23235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f23236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f23237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f23238n;

    public static final class ComponentSplice {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f23240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f23241c;

        /* synthetic */ ComponentSplice(int i10, long j10, long j11, a aVar) {
            this(i10, j10, j11);
        }

        public static ComponentSplice createFromParcel(Parcel parcel) {
            return new ComponentSplice(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void writeToParcel(Parcel parcel) {
            parcel.writeInt(this.f23239a);
            parcel.writeLong(this.f23240b);
            parcel.writeLong(this.f23241c);
        }

        private ComponentSplice(int i10, long j10, long j11) {
            this.f23239a = i10;
            this.f23240b = j10;
            this.f23241c = j11;
        }
    }

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public SpliceInsertCommand[] newArray(int i10) {
            return new SpliceInsertCommand[i10];
        }
    }

    /* synthetic */ SpliceInsertCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    static SpliceInsertCommand c(q qVar, long j10, TimestampAdjuster timestampAdjuster) {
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
        long unsignedInt2 = qVar.readUnsignedInt();
        boolean z15 = (qVar.readUnsignedByte() & 128) != 0;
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
            int unsignedByte3 = qVar.readUnsignedByte();
            boolean z16 = (unsignedByte3 & 128) != 0;
            boolean z17 = (unsignedByte3 & 64) != 0;
            boolean z18 = (unsignedByte3 & 32) != 0;
            boolean z19 = (unsignedByte3 & 16) != 0;
            long jD = (!z17 || z19) ? -9223372036854775807L : TimeSignalCommand.d(qVar, j10);
            if (!z17) {
                int unsignedByte4 = qVar.readUnsignedByte();
                ArrayList arrayList = new ArrayList(unsignedByte4);
                for (int i10 = 0; i10 < unsignedByte4; i10++) {
                    int unsignedByte5 = qVar.readUnsignedByte();
                    long jD2 = !z19 ? TimeSignalCommand.d(qVar, j10) : -9223372036854775807L;
                    arrayList.add(new ComponentSplice(unsignedByte5, jD2, timestampAdjuster.adjustTsTimestamp(jD2), null));
                }
                listEmptyList = arrayList;
            }
            if (z18) {
                long unsignedByte6 = qVar.readUnsignedByte();
                boolean z20 = (128 & unsignedByte6) != 0;
                unsignedInt = ((((unsignedByte6 & 1) << 32) | qVar.readUnsignedInt()) * 1000) / 90;
                z14 = z20;
            } else {
                z14 = false;
                unsignedInt = -9223372036854775807L;
            }
            unsignedShort = qVar.readUnsignedShort();
            z13 = z17;
            unsignedByte = qVar.readUnsignedByte();
            unsignedByte2 = qVar.readUnsignedByte();
            list = listEmptyList;
            long j13 = jD;
            z12 = z14;
            j12 = unsignedInt;
            z11 = z19;
            z10 = z16;
            j11 = j13;
        }
        return new SpliceInsertCommand(unsignedInt2, z15, z10, z13, z11, j11, timestampAdjuster.adjustTsTimestamp(j11), list, z12, j12, unsignedShort, unsignedByte, unsignedByte2);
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
        parcel.writeLong(this.f23226a);
        parcel.writeByte(this.f23227b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f23228c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f23229e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f23230f ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f23231g);
        parcel.writeLong(this.f23232h);
        int size = this.f23233i.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            ((ComponentSplice) this.f23233i.get(i11)).writeToParcel(parcel);
        }
        parcel.writeByte(this.f23234j ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f23235k);
        parcel.writeInt(this.f23236l);
        parcel.writeInt(this.f23237m);
        parcel.writeInt(this.f23238n);
    }

    private SpliceInsertCommand(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List list, boolean z14, long j13, int i10, int i11, int i12) {
        this.f23226a = j10;
        this.f23227b = z10;
        this.f23228c = z11;
        this.f23229e = z12;
        this.f23230f = z13;
        this.f23231g = j11;
        this.f23232h = j12;
        this.f23233i = Collections.unmodifiableList(list);
        this.f23234j = z14;
        this.f23235k = j13;
        this.f23236l = i10;
        this.f23237m = i11;
        this.f23238n = i12;
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.f23226a = parcel.readLong();
        this.f23227b = parcel.readByte() == 1;
        this.f23228c = parcel.readByte() == 1;
        this.f23229e = parcel.readByte() == 1;
        this.f23230f = parcel.readByte() == 1;
        this.f23231g = parcel.readLong();
        this.f23232h = parcel.readLong();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(ComponentSplice.createFromParcel(parcel));
        }
        this.f23233i = Collections.unmodifiableList(arrayList);
        this.f23234j = parcel.readByte() == 1;
        this.f23235k = parcel.readLong();
        this.f23236l = parcel.readInt();
        this.f23237m = parcel.readInt();
        this.f23238n = parcel.readInt();
    }
}
