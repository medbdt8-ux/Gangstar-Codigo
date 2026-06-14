package io.odeeo.internal.r0;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.ironsource.C3411b4;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f74640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f74641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final byte[] f74643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f74644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public final long f74645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f74646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f74647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final String f74648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f74649j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final Object f74650k;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Uri f74651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f74652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f74653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public byte[] f74654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map<String, String> f74655e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f74656f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f74657g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public String f74658h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f74659i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public Object f74660j;

        public m build() {
            io.odeeo.internal.s0.a.checkStateNotNull(this.f74651a, "The uri must be set.");
            return new m(this.f74651a, this.f74652b, this.f74653c, this.f74654d, this.f74655e, this.f74656f, this.f74657g, this.f74658h, this.f74659i, this.f74660j);
        }

        public b setCustomData(@Nullable Object obj) {
            this.f74660j = obj;
            return this;
        }

        public b setFlags(int i10) {
            this.f74659i = i10;
            return this;
        }

        public b setHttpBody(@Nullable byte[] bArr) {
            this.f74654d = bArr;
            return this;
        }

        public b setHttpMethod(int i10) {
            this.f74653c = i10;
            return this;
        }

        public b setHttpRequestHeaders(Map<String, String> map) {
            this.f74655e = map;
            return this;
        }

        public b setKey(@Nullable String str) {
            this.f74658h = str;
            return this;
        }

        public b setLength(long j10) {
            this.f74657g = j10;
            return this;
        }

        public b setPosition(long j10) {
            this.f74656f = j10;
            return this;
        }

        public b setUri(String str) {
            this.f74651a = Uri.parse(str);
            return this;
        }

        public b setUriPositionOffset(long j10) {
            this.f74652b = j10;
            return this;
        }

        public b() {
            this.f74653c = 1;
            this.f74655e = Collections.emptyMap();
            this.f74657g = -1L;
        }

        public b setUri(Uri uri) {
            this.f74651a = uri;
            return this;
        }

        public b(m mVar) {
            this.f74651a = mVar.f74640a;
            this.f74652b = mVar.f74641b;
            this.f74653c = mVar.f74642c;
            this.f74654d = mVar.f74643d;
            this.f74655e = mVar.f74644e;
            this.f74656f = mVar.f74646g;
            this.f74657g = mVar.f74647h;
            this.f74658h = mVar.f74648i;
            this.f74659i = mVar.f74649j;
            this.f74660j = mVar.f74650k;
        }
    }

    static {
        io.odeeo.internal.d.r.registerModule("goog.exo.datasource");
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
        return getStringForHttpMethod(this.f74642c);
    }

    public boolean isFlagSet(int i10) {
        return (this.f74649j & i10) == i10;
    }

    public m subrange(long j10) {
        long j11 = this.f74647h;
        return subrange(j10, j11 != -1 ? j11 - j10 : -1L);
    }

    public String toString() {
        return "DataSpec[" + getHttpMethodString() + " " + this.f74640a + ", " + this.f74646g + ", " + this.f74647h + ", " + this.f74648i + ", " + this.f74649j + C3411b4.j.f36702e;
    }

    public m withAdditionalHeaders(Map<String, String> map) {
        HashMap map2 = new HashMap(this.f74644e);
        map2.putAll(map);
        return new m(this.f74640a, this.f74641b, this.f74642c, this.f74643d, map2, this.f74646g, this.f74647h, this.f74648i, this.f74649j, this.f74650k);
    }

    public m withRequestHeaders(Map<String, String> map) {
        return new m(this.f74640a, this.f74641b, this.f74642c, this.f74643d, map, this.f74646g, this.f74647h, this.f74648i, this.f74649j, this.f74650k);
    }

    public m withUri(Uri uri) {
        return new m(uri, this.f74641b, this.f74642c, this.f74643d, this.f74644e, this.f74646g, this.f74647h, this.f74648i, this.f74649j, this.f74650k);
    }

    public m(Uri uri) {
        this(uri, 0L, -1L);
    }

    public m subrange(long j10, long j11) {
        return (j10 == 0 && this.f74647h == j11) ? this : new m(this.f74640a, this.f74641b, this.f74642c, this.f74643d, this.f74644e, this.f74646g + j10, j11, this.f74648i, this.f74649j, this.f74650k);
    }

    public m(Uri uri, long j10, long j11) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j10, j11, null, 0, null);
    }

    @Deprecated
    public m(Uri uri, int i10) {
        this(uri, 0L, -1L, null, i10);
    }

    @Deprecated
    public m(Uri uri, long j10, long j11, @Nullable String str) {
        this(uri, j10, j10, j11, str, 0);
    }

    @Deprecated
    public m(Uri uri, long j10, long j11, @Nullable String str, int i10) {
        this(uri, j10, j10, j11, str, i10);
    }

    @Deprecated
    public m(Uri uri, long j10, long j11, @Nullable String str, int i10, Map<String, String> map) {
        this(uri, 1, null, j10, j10, j11, str, i10, map);
    }

    @Deprecated
    public m(Uri uri, long j10, long j11, long j12, @Nullable String str, int i10) {
        this(uri, null, j10, j11, j12, str, i10);
    }

    @Deprecated
    public m(Uri uri, @Nullable byte[] bArr, long j10, long j11, long j12, @Nullable String str, int i10) {
        this(uri, bArr != null ? 2 : 1, bArr, j10, j11, j12, str, i10);
    }

    @Deprecated
    public m(Uri uri, int i10, @Nullable byte[] bArr, long j10, long j11, long j12, @Nullable String str, int i11) {
        this(uri, i10, bArr, j10, j11, j12, str, i11, Collections.emptyMap());
    }

    @Deprecated
    public m(Uri uri, int i10, @Nullable byte[] bArr, long j10, long j11, long j12, @Nullable String str, int i11, Map<String, String> map) {
        this(uri, j10 - j11, i10, bArr, map, j11, j12, str, i11, null);
    }

    public m(Uri uri, long j10, int i10, @Nullable byte[] bArr, Map<String, String> map, long j11, long j12, @Nullable String str, int i11, @Nullable Object obj) {
        byte[] bArr2 = bArr;
        long j13 = j10 + j11;
        io.odeeo.internal.s0.a.checkArgument(j13 >= 0);
        io.odeeo.internal.s0.a.checkArgument(j11 >= 0);
        io.odeeo.internal.s0.a.checkArgument(j12 > 0 || j12 == -1);
        this.f74640a = uri;
        this.f74641b = j10;
        this.f74642c = i10;
        this.f74643d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f74644e = Collections.unmodifiableMap(new HashMap(map));
        this.f74646g = j11;
        this.f74645f = j13;
        this.f74647h = j12;
        this.f74648i = str;
        this.f74649j = i11;
        this.f74650k = obj;
    }
}
