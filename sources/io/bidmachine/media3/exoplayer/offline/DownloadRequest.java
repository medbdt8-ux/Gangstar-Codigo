package io.bidmachine.media3.exoplayer.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f60193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60194c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f60195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f60196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f60197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f60198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ByteRange f60199i;

    public static class UnsupportedRequestException extends IOException {
    }

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public DownloadRequest[] newArray(int i10) {
            return new DownloadRequest[i10];
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f60202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f60203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f60204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List f60205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f60206e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f60207f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f60208g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ByteRange f60209h = null;

        public b(String str, Uri uri) {
            this.f60202a = str;
            this.f60203b = uri;
        }

        public DownloadRequest build() {
            String str = this.f60202a;
            Uri uri = this.f60203b;
            String str2 = this.f60204c;
            List listOf = this.f60205d;
            if (listOf == null) {
                listOf = ImmutableList.of();
            }
            return new DownloadRequest(str, uri, str2, listOf, this.f60206e, this.f60207f, this.f60208g, this.f60209h, null);
        }

        public b setByteRange(long j10, long j11) {
            this.f60209h = new ByteRange(j10, j11);
            return this;
        }

        public b setCustomCacheKey(@Nullable String str) {
            this.f60207f = str;
            return this;
        }

        public b setData(@Nullable byte[] bArr) {
            this.f60208g = bArr;
            return this;
        }

        public b setKeySetId(@Nullable byte[] bArr) {
            this.f60206e = bArr;
            return this;
        }

        public b setMimeType(@Nullable String str) {
            this.f60204c = MimeTypes.normalizeMimeType(str);
            return this;
        }

        public b setStreamKeys(@Nullable List<StreamKey> list) {
            this.f60205d = list;
            return this;
        }
    }

    /* synthetic */ DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2, ByteRange byteRange, a aVar) {
        this(str, uri, str2, list, bArr, str3, bArr2, byteRange);
    }

    public DownloadRequest copyWithId(String str) {
        return new DownloadRequest(str, this.f60193b, this.f60194c, this.f60195e, this.f60196f, this.f60197g, this.f60198h, this.f60199i);
    }

    public DownloadRequest copyWithKeySetId(@Nullable byte[] bArr) {
        return new DownloadRequest(this.f60192a, this.f60193b, this.f60194c, this.f60195e, bArr, this.f60197g, this.f60198h, this.f60199i);
    }

    public DownloadRequest copyWithMergedRequest(DownloadRequest downloadRequest) {
        List listEmptyList;
        Assertions.checkArgument(this.f60192a.equals(downloadRequest.f60192a));
        if (this.f60195e.isEmpty() || downloadRequest.f60195e.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            listEmptyList = new ArrayList(this.f60195e);
            for (int i10 = 0; i10 < downloadRequest.f60195e.size(); i10++) {
                StreamKey streamKey = (StreamKey) downloadRequest.f60195e.get(i10);
                if (!listEmptyList.contains(streamKey)) {
                    listEmptyList.add(streamKey);
                }
            }
        }
        return new DownloadRequest(this.f60192a, downloadRequest.f60193b, downloadRequest.f60194c, listEmptyList, downloadRequest.f60196f, downloadRequest.f60197g, downloadRequest.f60198h, downloadRequest.f60199i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.f60192a.equals(downloadRequest.f60192a) && this.f60193b.equals(downloadRequest.f60193b) && Objects.equals(this.f60194c, downloadRequest.f60194c) && this.f60195e.equals(downloadRequest.f60195e) && Arrays.equals(this.f60196f, downloadRequest.f60196f) && Objects.equals(this.f60197g, downloadRequest.f60197g) && Arrays.equals(this.f60198h, downloadRequest.f60198h) && Objects.equals(this.f60199i, downloadRequest.f60199i);
    }

    public int hashCode() {
        int iHashCode = ((this.f60192a.hashCode() * 961) + this.f60193b.hashCode()) * 31;
        String str = this.f60194c;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f60195e.hashCode()) * 31) + Arrays.hashCode(this.f60196f)) * 31;
        String str2 = this.f60197g;
        int iHashCode3 = (((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f60198h)) * 31;
        ByteRange byteRange = this.f60199i;
        return iHashCode3 + (byteRange != null ? byteRange.hashCode() : 0);
    }

    public MediaItem toMediaItem() {
        return new MediaItem.b().setMediaId(this.f60192a).setUri(this.f60193b).setCustomCacheKey(this.f60197g).setMimeType(this.f60194c).setStreamKeys(this.f60195e).build();
    }

    public String toString() {
        return this.f60194c + CertificateUtil.DELIMITER + this.f60192a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f60192a);
        parcel.writeString(this.f60193b.toString());
        parcel.writeString(this.f60194c);
        parcel.writeInt(this.f60195e.size());
        for (int i11 = 0; i11 < this.f60195e.size(); i11++) {
            parcel.writeParcelable((Parcelable) this.f60195e.get(i11), 0);
        }
        parcel.writeByteArray(this.f60196f);
        parcel.writeString(this.f60197g);
        parcel.writeByteArray(this.f60198h);
        parcel.writeParcelable(this.f60199i, 0);
    }

    private DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2, ByteRange byteRange) {
        int iInferContentTypeForUriAndMimeType = Util.inferContentTypeForUriAndMimeType(uri, str2);
        if (iInferContentTypeForUriAndMimeType == 0 || iInferContentTypeForUriAndMimeType == 2 || iInferContentTypeForUriAndMimeType == 1) {
            Assertions.checkArgument(str3 == null, "customCacheKey must be null for type: " + iInferContentTypeForUriAndMimeType);
            this.f60199i = null;
        } else {
            this.f60199i = byteRange;
        }
        this.f60192a = str;
        this.f60193b = uri;
        this.f60194c = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f60195e = Collections.unmodifiableList(arrayList);
        this.f60196f = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f60197g = str3;
        this.f60198h = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : Util.f58031f;
    }

    public static final class ByteRange implements Parcelable {
        public static final Parcelable.Creator<ByteRange> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f60200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f60201b;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public ByteRange createFromParcel(Parcel parcel) {
                return new ByteRange(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public ByteRange[] newArray(int i10) {
                return new ByteRange[i10];
            }
        }

        ByteRange(long j10, long j11) {
            Assertions.checkArgument(j10 >= 0);
            Assertions.checkArgument(j11 >= 0 || j11 == -1);
            this.f60200a = j10;
            this.f60201b = j11;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof ByteRange)) {
                return false;
            }
            ByteRange byteRange = (ByteRange) obj;
            return this.f60200a == byteRange.f60200a && this.f60201b == byteRange.f60201b;
        }

        public int hashCode() {
            return (((int) this.f60200a) * 961) + ((int) this.f60201b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeLong(this.f60200a);
            parcel.writeLong(this.f60201b);
        }

        ByteRange(Parcel parcel) {
            this(parcel.readLong(), parcel.readLong());
        }
    }

    DownloadRequest(Parcel parcel) {
        this.f60192a = (String) Util.castNonNull(parcel.readString());
        this.f60193b = Uri.parse((String) Util.castNonNull(parcel.readString()));
        this.f60194c = parcel.readString();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f60195e = Collections.unmodifiableList(arrayList);
        this.f60196f = parcel.createByteArray();
        this.f60197g = parcel.readString();
        this.f60198h = (byte[]) Util.castNonNull(parcel.createByteArray());
        this.f60199i = (ByteRange) parcel.readParcelable(ByteRange.class.getClassLoader());
    }
}
