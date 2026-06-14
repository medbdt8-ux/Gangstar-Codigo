package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.ironsource.C3411b4;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class DataSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f24931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f24934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f24935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f24936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f24937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f24938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f24939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f24940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f24941k;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f24942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f24943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f24944c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f24945d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f24946e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f24947f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f24948g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f24949h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f24950i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f24951j;

        public DataSpec build() {
            Assertions.checkStateNotNull(this.f24942a, "The uri must be set.");
            return new DataSpec(this.f24942a, this.f24943b, this.f24944c, this.f24945d, this.f24946e, this.f24947f, this.f24948g, this.f24949h, this.f24950i, this.f24951j);
        }

        public b setCustomData(@Nullable Object obj) {
            this.f24951j = obj;
            return this;
        }

        public b setFlags(int i10) {
            this.f24950i = i10;
            return this;
        }

        public b setHttpBody(@Nullable byte[] bArr) {
            this.f24945d = bArr;
            return this;
        }

        public b setHttpMethod(int i10) {
            this.f24944c = i10;
            return this;
        }

        public b setHttpRequestHeaders(Map<String, String> map) {
            this.f24946e = map;
            return this;
        }

        public b setKey(@Nullable String str) {
            this.f24949h = str;
            return this;
        }

        public b setLength(long j10) {
            this.f24948g = j10;
            return this;
        }

        public b setPosition(long j10) {
            this.f24947f = j10;
            return this;
        }

        public b setUri(String str) {
            this.f24942a = Uri.parse(str);
            return this;
        }

        public b setUriPositionOffset(long j10) {
            this.f24943b = j10;
            return this;
        }

        public b() {
            this.f24944c = 1;
            this.f24946e = Collections.emptyMap();
            this.f24948g = -1L;
        }

        public b setUri(Uri uri) {
            this.f24942a = uri;
            return this;
        }

        private b(DataSpec dataSpec) {
            this.f24942a = dataSpec.f24931a;
            this.f24943b = dataSpec.f24932b;
            this.f24944c = dataSpec.f24933c;
            this.f24945d = dataSpec.f24934d;
            this.f24946e = dataSpec.f24935e;
            this.f24947f = dataSpec.f24937g;
            this.f24948g = dataSpec.f24938h;
            this.f24949h = dataSpec.f24939i;
            this.f24950i = dataSpec.f24940j;
            this.f24951j = dataSpec.f24941k;
        }
    }

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.datasource");
    }

    public static String getStringForHttpMethod(int i10) {
        if (i10 == 1) {
            return "GET";
        }
        if (i10 == 2) {
            return "POST";
        }
        if (i10 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b buildUpon() {
        return new b();
    }

    public final String getHttpMethodString() {
        return getStringForHttpMethod(this.f24933c);
    }

    public boolean isFlagSet(int i10) {
        return (this.f24940j & i10) == i10;
    }

    public DataSpec subrange(long j10) {
        long j11 = this.f24938h;
        return subrange(j10, j11 != -1 ? j11 - j10 : -1L);
    }

    public String toString() {
        return "DataSpec[" + getHttpMethodString() + " " + this.f24931a + ", " + this.f24937g + ", " + this.f24938h + ", " + this.f24939i + ", " + this.f24940j + C3411b4.j.f36702e;
    }

    public DataSpec withAdditionalHeaders(Map<String, String> map) {
        HashMap map2 = new HashMap(this.f24935e);
        map2.putAll(map);
        return new DataSpec(this.f24931a, this.f24932b, this.f24933c, this.f24934d, map2, this.f24937g, this.f24938h, this.f24939i, this.f24940j, this.f24941k);
    }

    public DataSpec withRequestHeaders(Map<String, String> map) {
        return new DataSpec(this.f24931a, this.f24932b, this.f24933c, this.f24934d, map, this.f24937g, this.f24938h, this.f24939i, this.f24940j, this.f24941k);
    }

    public DataSpec withUri(Uri uri) {
        return new DataSpec(uri, this.f24932b, this.f24933c, this.f24934d, this.f24935e, this.f24937g, this.f24938h, this.f24939i, this.f24940j, this.f24941k);
    }

    public DataSpec(Uri uri) {
        this(uri, 0L, -1L);
    }

    public DataSpec subrange(long j10, long j11) {
        return (j10 == 0 && this.f24938h == j11) ? this : new DataSpec(this.f24931a, this.f24932b, this.f24933c, this.f24934d, this.f24935e, this.f24937g + j10, j11, this.f24939i, this.f24940j, this.f24941k);
    }

    public DataSpec(Uri uri, long j10, long j11) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j10, j11, null, 0, null);
    }

    @Deprecated
    public DataSpec(Uri uri, int i10) {
        this(uri, 0L, -1L, null, i10);
    }

    @Deprecated
    public DataSpec(Uri uri, long j10, long j11, @Nullable String str) {
        this(uri, j10, j10, j11, str, 0);
    }

    @Deprecated
    public DataSpec(Uri uri, long j10, long j11, @Nullable String str, int i10) {
        this(uri, j10, j10, j11, str, i10);
    }

    @Deprecated
    public DataSpec(Uri uri, long j10, long j11, @Nullable String str, int i10, Map<String, String> map) {
        this(uri, 1, null, j10, j10, j11, str, i10, map);
    }

    @Deprecated
    public DataSpec(Uri uri, long j10, long j11, long j12, @Nullable String str, int i10) {
        this(uri, null, j10, j11, j12, str, i10);
    }

    @Deprecated
    public DataSpec(Uri uri, @Nullable byte[] bArr, long j10, long j11, long j12, @Nullable String str, int i10) {
        this(uri, bArr != null ? 2 : 1, bArr, j10, j11, j12, str, i10);
    }

    @Deprecated
    public DataSpec(Uri uri, int i10, @Nullable byte[] bArr, long j10, long j11, long j12, @Nullable String str, int i11) {
        this(uri, i10, bArr, j10, j11, j12, str, i11, Collections.emptyMap());
    }

    @Deprecated
    public DataSpec(Uri uri, int i10, @Nullable byte[] bArr, long j10, long j11, long j12, @Nullable String str, int i11, Map<String, String> map) {
        this(uri, j10 - j11, i10, bArr, map, j11, j12, str, i11, null);
    }

    private DataSpec(Uri uri, long j10, int i10, byte[] bArr, Map map, long j11, long j12, String str, int i11, Object obj) {
        byte[] bArr2 = bArr;
        long j13 = j10 + j11;
        Assertions.checkArgument(j13 >= 0);
        Assertions.checkArgument(j11 >= 0);
        Assertions.checkArgument(j12 > 0 || j12 == -1);
        this.f24931a = uri;
        this.f24932b = j10;
        this.f24933c = i10;
        this.f24934d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f24935e = Collections.unmodifiableMap(new HashMap(map));
        this.f24937g = j11;
        this.f24936f = j13;
        this.f24938h = j12;
        this.f24939i = str;
        this.f24940j = i11;
        this.f24941k = obj;
    }
}
