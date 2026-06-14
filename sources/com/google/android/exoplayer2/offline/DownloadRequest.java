package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f23391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23392c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f23393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f23394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f23395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f23396h;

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
        private final String f23397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f23398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f23399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List f23400d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f23401e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f23402f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f23403g;

        public b(String str, Uri uri) {
            this.f23397a = str;
            this.f23398b = uri;
        }

        public DownloadRequest build() {
            String str = this.f23397a;
            Uri uri = this.f23398b;
            String str2 = this.f23399c;
            List listOf = this.f23400d;
            if (listOf == null) {
                listOf = ImmutableList.of();
            }
            return new DownloadRequest(str, uri, str2, listOf, this.f23401e, this.f23402f, this.f23403g, null);
        }

        public b setCustomCacheKey(@Nullable String str) {
            this.f23402f = str;
            return this;
        }

        public b setData(@Nullable byte[] bArr) {
            this.f23403g = bArr;
            return this;
        }

        public b setKeySetId(@Nullable byte[] bArr) {
            this.f23401e = bArr;
            return this;
        }

        public b setMimeType(@Nullable String str) {
            this.f23399c = str;
            return this;
        }

        public b setStreamKeys(@Nullable List<StreamKey> list) {
            this.f23400d = list;
            return this;
        }
    }

    /* synthetic */ DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2, a aVar) {
        this(str, uri, str2, list, bArr, str3, bArr2);
    }

    public DownloadRequest copyWithId(String str) {
        return new DownloadRequest(str, this.f23391b, this.f23392c, this.f23393e, this.f23394f, this.f23395g, this.f23396h);
    }

    public DownloadRequest copyWithKeySetId(@Nullable byte[] bArr) {
        return new DownloadRequest(this.f23390a, this.f23391b, this.f23392c, this.f23393e, bArr, this.f23395g, this.f23396h);
    }

    public DownloadRequest copyWithMergedRequest(DownloadRequest downloadRequest) {
        List listEmptyList;
        Assertions.checkArgument(this.f23390a.equals(downloadRequest.f23390a));
        if (this.f23393e.isEmpty() || downloadRequest.f23393e.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            listEmptyList = new ArrayList(this.f23393e);
            for (int i10 = 0; i10 < downloadRequest.f23393e.size(); i10++) {
                StreamKey streamKey = (StreamKey) downloadRequest.f23393e.get(i10);
                if (!listEmptyList.contains(streamKey)) {
                    listEmptyList.add(streamKey);
                }
            }
        }
        return new DownloadRequest(this.f23390a, downloadRequest.f23391b, downloadRequest.f23392c, listEmptyList, downloadRequest.f23394f, downloadRequest.f23395g, downloadRequest.f23396h);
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
        return this.f23390a.equals(downloadRequest.f23390a) && this.f23391b.equals(downloadRequest.f23391b) && Util.areEqual(this.f23392c, downloadRequest.f23392c) && this.f23393e.equals(downloadRequest.f23393e) && Arrays.equals(this.f23394f, downloadRequest.f23394f) && Util.areEqual(this.f23395g, downloadRequest.f23395g) && Arrays.equals(this.f23396h, downloadRequest.f23396h);
    }

    public final int hashCode() {
        int iHashCode = ((this.f23390a.hashCode() * 961) + this.f23391b.hashCode()) * 31;
        String str = this.f23392c;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f23393e.hashCode()) * 31) + Arrays.hashCode(this.f23394f)) * 31;
        String str2 = this.f23395g;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f23396h);
    }

    public MediaItem toMediaItem() {
        return new MediaItem.c().setMediaId(this.f23390a).setUri(this.f23391b).setCustomCacheKey(this.f23395g).setMimeType(this.f23392c).setStreamKeys(this.f23393e).build();
    }

    public String toString() {
        return this.f23392c + CertificateUtil.DELIMITER + this.f23390a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23390a);
        parcel.writeString(this.f23391b.toString());
        parcel.writeString(this.f23392c);
        parcel.writeInt(this.f23393e.size());
        for (int i11 = 0; i11 < this.f23393e.size(); i11++) {
            parcel.writeParcelable((Parcelable) this.f23393e.get(i11), 0);
        }
        parcel.writeByteArray(this.f23394f);
        parcel.writeString(this.f23395g);
        parcel.writeByteArray(this.f23396h);
    }

    private DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2) {
        int iInferContentTypeForUriAndMimeType = Util.inferContentTypeForUriAndMimeType(uri, str2);
        if (iInferContentTypeForUriAndMimeType == 0 || iInferContentTypeForUriAndMimeType == 2 || iInferContentTypeForUriAndMimeType == 1) {
            Assertions.checkArgument(str3 == null, "customCacheKey must be null for type: " + iInferContentTypeForUriAndMimeType);
        }
        this.f23390a = str;
        this.f23391b = uri;
        this.f23392c = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f23393e = Collections.unmodifiableList(arrayList);
        this.f23394f = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f23395g = str3;
        this.f23396h = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : Util.f25292f;
    }

    DownloadRequest(Parcel parcel) {
        this.f23390a = (String) Util.castNonNull(parcel.readString());
        this.f23391b = Uri.parse((String) Util.castNonNull(parcel.readString()));
        this.f23392c = parcel.readString();
        int i10 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f23393e = Collections.unmodifiableList(arrayList);
        this.f23394f = parcel.createByteArray();
        this.f23395g = parcel.readString();
        this.f23396h = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}
