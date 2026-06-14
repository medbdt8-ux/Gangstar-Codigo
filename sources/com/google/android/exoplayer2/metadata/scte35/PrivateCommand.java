package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;

/* JADX INFO: loaded from: classes5.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f23225c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public PrivateCommand[] newArray(int i10) {
            return new PrivateCommand[i10];
        }
    }

    /* synthetic */ PrivateCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    static PrivateCommand c(q qVar, int i10, long j10) {
        long unsignedInt = qVar.readUnsignedInt();
        int i11 = i10 - 4;
        byte[] bArr = new byte[i11];
        qVar.readBytes(bArr, 0, i11);
        return new PrivateCommand(unsignedInt, bArr, j10);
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
        parcel.writeLong(this.f23223a);
        parcel.writeLong(this.f23224b);
        parcel.writeByteArray(this.f23225c);
    }

    private PrivateCommand(long j10, byte[] bArr, long j11) {
        this.f23223a = j11;
        this.f23224b = j10;
        this.f23225c = bArr;
    }

    private PrivateCommand(Parcel parcel) {
        this.f23223a = parcel.readLong();
        this.f23224b = parcel.readLong();
        this.f23225c = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}
