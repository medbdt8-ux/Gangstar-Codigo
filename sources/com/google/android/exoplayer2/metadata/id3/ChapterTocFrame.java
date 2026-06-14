package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23181c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f23182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f23183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Id3Frame[] f23184g;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ChapterTocFrame[] newArray(int i10) {
            return new ChapterTocFrame[i10];
        }
    }

    public ChapterTocFrame(String str, boolean z10, boolean z11, String[] strArr, Id3Frame[] id3FrameArr) {
        super("CTOC");
        this.f23180b = str;
        this.f23181c = z10;
        this.f23182e = z11;
        this.f23183f = strArr;
        this.f23184g = id3FrameArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f23181c == chapterTocFrame.f23181c && this.f23182e == chapterTocFrame.f23182e && Util.areEqual(this.f23180b, chapterTocFrame.f23180b) && Arrays.equals(this.f23183f, chapterTocFrame.f23183f) && Arrays.equals(this.f23184g, chapterTocFrame.f23184g);
    }

    public Id3Frame getSubFrame(int i10) {
        return this.f23184g[i10];
    }

    public int getSubFrameCount() {
        return this.f23184g.length;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    @Nullable
    public /* bridge */ /* synthetic */ Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    public int hashCode() {
        int i10 = (((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (this.f23181c ? 1 : 0)) * 31) + (this.f23182e ? 1 : 0)) * 31;
        String str = this.f23180b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    public /* bridge */ /* synthetic */ void populateMediaMetadata(n2.b bVar) {
        super.populateMediaMetadata(bVar);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23180b);
        parcel.writeByte(this.f23181c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f23182e ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f23183f);
        parcel.writeInt(this.f23184g.length);
        for (Id3Frame id3Frame : this.f23184g) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        this.f23180b = (String) Util.castNonNull(parcel.readString());
        this.f23181c = parcel.readByte() != 0;
        this.f23182e = parcel.readByte() != 0;
        this.f23183f = (String[]) Util.castNonNull(parcel.createStringArray());
        int i10 = parcel.readInt();
        this.f23184g = new Id3Frame[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f23184g[i11] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
