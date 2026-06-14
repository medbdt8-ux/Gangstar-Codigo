package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CacheControl {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f80159n = new b(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final CacheControl f80160o = new a().noCache().build();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final CacheControl f80161p = new a().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f80162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f80163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f80164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f80165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f80166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f80167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f80168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f80169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f80170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f80171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f80172k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f80173l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f80174m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f80175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f80176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f80177c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f80178d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f80179e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f80180f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f80181g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f80182h;

        private final int a(long j10) {
            if (j10 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j10;
        }

        @NotNull
        public final CacheControl build() {
            return new CacheControl(this.f80175a, this.f80176b, this.f80177c, -1, false, false, false, this.f80178d, this.f80179e, this.f80180f, this.f80181g, this.f80182h, null, null);
        }

        @NotNull
        public final a immutable() {
            this.f80182h = true;
            return this;
        }

        @NotNull
        public final a maxAge(int i10, @NotNull TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            if (i10 < 0) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("maxAge < 0: ", Integer.valueOf(i10)).toString());
            }
            this.f80177c = a(timeUnit.toSeconds(i10));
            return this;
        }

        @NotNull
        public final a maxStale(int i10, @NotNull TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            if (i10 < 0) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("maxStale < 0: ", Integer.valueOf(i10)).toString());
            }
            this.f80178d = a(timeUnit.toSeconds(i10));
            return this;
        }

        @NotNull
        public final a minFresh(int i10, @NotNull TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            if (i10 < 0) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("minFresh < 0: ", Integer.valueOf(i10)).toString());
            }
            this.f80179e = a(timeUnit.toSeconds(i10));
            return this;
        }

        @NotNull
        public final a noCache() {
            this.f80175a = true;
            return this;
        }

        @NotNull
        public final a noStore() {
            this.f80176b = true;
            return this;
        }

        @NotNull
        public final a noTransform() {
            this.f80181g = true;
            return this;
        }

        @NotNull
        public final a onlyIfCached() {
            this.f80180f = true;
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        private final int a(String str, String str2, int i10) {
            int length = str.length();
            while (i10 < length) {
                int i11 = i10 + 1;
                if (kotlin.text.j.contains$default((CharSequence) str2, str.charAt(i10), false, 2, (Object) null)) {
                    return i10;
                }
                i10 = i11;
            }
            return str.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final okhttp3.CacheControl parse(@org.jetbrains.annotations.NotNull okhttp3.Headers r31) {
            /*
                Method dump skipped, instruction units count: 409
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.CacheControl.b.parse(okhttp3.Headers):okhttp3.CacheControl");
        }

        private b() {
        }
    }

    public /* synthetic */ CacheControl(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str, kotlin.jvm.internal.l lVar) {
        this(z10, z11, i10, i11, z12, z13, z14, i12, i13, z15, z16, z17, str);
    }

    @NotNull
    public static final CacheControl parse(@NotNull Headers headers) {
        return f80159n.parse(headers);
    }

    /* JADX INFO: renamed from: -deprecated_immutable, reason: not valid java name */
    public final boolean m8915deprecated_immutable() {
        return this.f80173l;
    }

    /* JADX INFO: renamed from: -deprecated_maxAgeSeconds, reason: not valid java name */
    public final int m8916deprecated_maxAgeSeconds() {
        return this.f80164c;
    }

    /* JADX INFO: renamed from: -deprecated_maxStaleSeconds, reason: not valid java name */
    public final int m8917deprecated_maxStaleSeconds() {
        return this.f80169h;
    }

    /* JADX INFO: renamed from: -deprecated_minFreshSeconds, reason: not valid java name */
    public final int m8918deprecated_minFreshSeconds() {
        return this.f80170i;
    }

    /* JADX INFO: renamed from: -deprecated_mustRevalidate, reason: not valid java name */
    public final boolean m8919deprecated_mustRevalidate() {
        return this.f80168g;
    }

    /* JADX INFO: renamed from: -deprecated_noCache, reason: not valid java name */
    public final boolean m8920deprecated_noCache() {
        return this.f80162a;
    }

    /* JADX INFO: renamed from: -deprecated_noStore, reason: not valid java name */
    public final boolean m8921deprecated_noStore() {
        return this.f80163b;
    }

    /* JADX INFO: renamed from: -deprecated_noTransform, reason: not valid java name */
    public final boolean m8922deprecated_noTransform() {
        return this.f80172k;
    }

    /* JADX INFO: renamed from: -deprecated_onlyIfCached, reason: not valid java name */
    public final boolean m8923deprecated_onlyIfCached() {
        return this.f80171j;
    }

    /* JADX INFO: renamed from: -deprecated_sMaxAgeSeconds, reason: not valid java name */
    public final int m8924deprecated_sMaxAgeSeconds() {
        return this.f80165d;
    }

    public final boolean immutable() {
        return this.f80173l;
    }

    public final boolean isPrivate() {
        return this.f80166e;
    }

    public final boolean isPublic() {
        return this.f80167f;
    }

    public final int maxAgeSeconds() {
        return this.f80164c;
    }

    public final int maxStaleSeconds() {
        return this.f80169h;
    }

    public final int minFreshSeconds() {
        return this.f80170i;
    }

    public final boolean mustRevalidate() {
        return this.f80168g;
    }

    public final boolean noCache() {
        return this.f80162a;
    }

    public final boolean noStore() {
        return this.f80163b;
    }

    public final boolean noTransform() {
        return this.f80172k;
    }

    public final boolean onlyIfCached() {
        return this.f80171j;
    }

    public final int sMaxAgeSeconds() {
        return this.f80165d;
    }

    @NotNull
    public String toString() {
        String str = this.f80174m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (noCache()) {
            sb2.append("no-cache, ");
        }
        if (noStore()) {
            sb2.append("no-store, ");
        }
        if (maxAgeSeconds() != -1) {
            sb2.append("max-age=");
            sb2.append(maxAgeSeconds());
            sb2.append(", ");
        }
        if (sMaxAgeSeconds() != -1) {
            sb2.append("s-maxage=");
            sb2.append(sMaxAgeSeconds());
            sb2.append(", ");
        }
        if (isPrivate()) {
            sb2.append("private, ");
        }
        if (isPublic()) {
            sb2.append("public, ");
        }
        if (mustRevalidate()) {
            sb2.append("must-revalidate, ");
        }
        if (maxStaleSeconds() != -1) {
            sb2.append("max-stale=");
            sb2.append(maxStaleSeconds());
            sb2.append(", ");
        }
        if (minFreshSeconds() != -1) {
            sb2.append("min-fresh=");
            sb2.append(minFreshSeconds());
            sb2.append(", ");
        }
        if (onlyIfCached()) {
            sb2.append("only-if-cached, ");
        }
        if (noTransform()) {
            sb2.append("no-transform, ");
        }
        if (immutable()) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        this.f80174m = string;
        return string;
    }

    private CacheControl(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.f80162a = z10;
        this.f80163b = z11;
        this.f80164c = i10;
        this.f80165d = i11;
        this.f80166e = z12;
        this.f80167f = z13;
        this.f80168g = z14;
        this.f80169h = i12;
        this.f80170i = i13;
        this.f80171j = z15;
        this.f80172k = z16;
        this.f80173l = z17;
        this.f80174m = str;
    }
}
