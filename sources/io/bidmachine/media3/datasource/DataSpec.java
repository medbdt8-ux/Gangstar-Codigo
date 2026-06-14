package io.bidmachine.media3.datasource;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.ironsource.C3411b4;
import io.bidmachine.media3.common.MediaLibraryInfo;
import io.bidmachine.media3.common.util.Assertions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class DataSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f58256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f58257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f58259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f58260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f58261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f58262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f58263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f58264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f58265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f58266k;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f58267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f58268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f58269c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f58270d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f58271e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f58272f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f58273g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f58274h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f58275i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f58276j;

        public DataSpec build() {
            Assertions.checkStateNotNull(this.f58267a, "The uri must be set.");
            return new DataSpec(this.f58267a, this.f58268b, this.f58269c, this.f58270d, this.f58271e, this.f58272f, this.f58273g, this.f58274h, this.f58275i, this.f58276j);
        }

        public b setCustomData(@Nullable Object obj) {
            this.f58276j = obj;
            return this;
        }

        public b setFlags(int i10) {
            this.f58275i = i10;
            return this;
        }

        public b setHttpBody(@Nullable byte[] bArr) {
            this.f58270d = bArr;
            return this;
        }

        public b setHttpMethod(int i10) {
            this.f58269c = i10;
            return this;
        }

        public b setHttpRequestHeaders(Map<String, String> map) {
            this.f58271e = map;
            return this;
        }

        public b setKey(@Nullable String str) {
            this.f58274h = str;
            return this;
        }

        public b setLength(long j10) {
            this.f58273g = j10;
            return this;
        }

        public b setPosition(long j10) {
            this.f58272f = j10;
            return this;
        }

        public b setUri(String str) {
            this.f58267a = Uri.parse(str);
            return this;
        }

        public b setUriPositionOffset(long j10) {
            this.f58268b = j10;
            return this;
        }

        public b() {
            this.f58269c = 1;
            this.f58271e = Collections.emptyMap();
            this.f58273g = -1L;
        }

        public b setUri(Uri uri) {
            this.f58267a = uri;
            return this;
        }

        private b(DataSpec dataSpec) {
            this.f58267a = dataSpec.f58256a;
            this.f58268b = dataSpec.f58257b;
            this.f58269c = dataSpec.f58258c;
            this.f58270d = dataSpec.f58259d;
            this.f58271e = dataSpec.f58260e;
            this.f58272f = dataSpec.f58262g;
            this.f58273g = dataSpec.f58263h;
            this.f58274h = dataSpec.f58264i;
            this.f58275i = dataSpec.f58265j;
            this.f58276j = dataSpec.f58266k;
        }
    }

    static {
        MediaLibraryInfo.registerModule("media3.datasource");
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
        return getStringForHttpMethod(this.f58258c);
    }

    public boolean isFlagSet(int i10) {
        return (this.f58265j & i10) == i10;
    }

    public DataSpec subrange(long j10) {
        long j11 = this.f58263h;
        return subrange(j10, j11 != -1 ? j11 - j10 : -1L);
    }

    public String toString() {
        return "DataSpec[" + getHttpMethodString() + " " + this.f58256a + ", " + this.f58262g + ", " + this.f58263h + ", " + this.f58264i + ", " + this.f58265j + C3411b4.j.f36702e;
    }

    public DataSpec withAdditionalHeaders(Map<String, String> map) {
        HashMap map2 = new HashMap(this.f58260e);
        map2.putAll(map);
        return new DataSpec(this.f58256a, this.f58257b, this.f58258c, this.f58259d, map2, this.f58262g, this.f58263h, this.f58264i, this.f58265j, this.f58266k);
    }

    public DataSpec withRequestHeaders(Map<String, String> map) {
        return new DataSpec(this.f58256a, this.f58257b, this.f58258c, this.f58259d, map, this.f58262g, this.f58263h, this.f58264i, this.f58265j, this.f58266k);
    }

    public DataSpec withUri(Uri uri) {
        return new DataSpec(uri, this.f58257b, this.f58258c, this.f58259d, this.f58260e, this.f58262g, this.f58263h, this.f58264i, this.f58265j, this.f58266k);
    }

    public DataSpec(Uri uri) {
        this(uri, 0L, -1L);
    }

    public DataSpec subrange(long j10, long j11) {
        return (j10 == 0 && this.f58263h == j11) ? this : new DataSpec(this.f58256a, this.f58257b, this.f58258c, this.f58259d, this.f58260e, this.f58262g + j10, j11, this.f58264i, this.f58265j, this.f58266k);
    }

    public DataSpec(Uri uri, long j10, long j11) {
        this(uri, j10, j11, null);
    }

    @Deprecated
    public DataSpec(Uri uri, long j10, long j11, @Nullable String str) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j10, j11, str, 0, null);
    }

    private DataSpec(Uri uri, long j10, int i10, byte[] bArr, Map map, long j11, long j12, String str, int i11, Object obj) {
        byte[] bArr2 = bArr;
        long j13 = j10 + j11;
        Assertions.checkArgument(j13 >= 0);
        Assertions.checkArgument(j11 >= 0);
        Assertions.checkArgument(j12 > 0 || j12 == -1);
        this.f58256a = (Uri) Assertions.checkNotNull(uri);
        this.f58257b = j10;
        this.f58258c = i10;
        this.f58259d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f58260e = Collections.unmodifiableMap(new HashMap(map));
        this.f58262g = j11;
        this.f58261f = j13;
        this.f58263h = j12;
        this.f58264i = str;
        this.f58265j = i11;
        this.f58266k = obj;
    }
}
