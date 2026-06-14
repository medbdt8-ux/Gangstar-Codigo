package io.ktor.http;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpProtocolVersion {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f69435d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HttpProtocolVersion f69436e = new HttpProtocolVersion("HTTP", 2, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HttpProtocolVersion f69437f = new HttpProtocolVersion("HTTP", 1, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final HttpProtocolVersion f69438g = new HttpProtocolVersion("HTTP", 1, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final HttpProtocolVersion f69439h = new HttpProtocolVersion("SPDY", 3, 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final HttpProtocolVersion f69440i = new HttpProtocolVersion("QUIC", 1, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f69442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f69443c;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final HttpProtocolVersion fromValue(@NotNull String name, int i10, int i11) {
            Intrinsics.checkNotNullParameter(name, "name");
            return (Intrinsics.areEqual(name, "HTTP") && i10 == 1 && i11 == 0) ? getHTTP_1_0() : (Intrinsics.areEqual(name, "HTTP") && i10 == 1 && i11 == 1) ? getHTTP_1_1() : (Intrinsics.areEqual(name, "HTTP") && i10 == 2 && i11 == 0) ? getHTTP_2_0() : new HttpProtocolVersion(name, i10, i11);
        }

        @NotNull
        public final HttpProtocolVersion getHTTP_1_0() {
            return HttpProtocolVersion.f69438g;
        }

        @NotNull
        public final HttpProtocolVersion getHTTP_1_1() {
            return HttpProtocolVersion.f69437f;
        }

        @NotNull
        public final HttpProtocolVersion getHTTP_2_0() {
            return HttpProtocolVersion.f69436e;
        }

        @NotNull
        public final HttpProtocolVersion getQUIC() {
            return HttpProtocolVersion.f69440i;
        }

        @NotNull
        public final HttpProtocolVersion getSPDY_3() {
            return HttpProtocolVersion.f69439h;
        }

        @NotNull
        public final HttpProtocolVersion parse(@NotNull CharSequence value) {
            Intrinsics.checkNotNullParameter(value, "value");
            List listSplit$default = j.split$default(value, new String[]{"/", "."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 3) {
                return fromValue((String) listSplit$default.get(0), Integer.parseInt((String) listSplit$default.get(1)), Integer.parseInt((String) listSplit$default.get(2)));
            }
            throw new IllegalStateException(("Failed to parse HttpProtocolVersion. Expected format: protocol/major.minor, but actual: " + ((Object) value)).toString());
        }

        private a() {
        }
    }

    public HttpProtocolVersion(@NotNull String name, int i10, int i11) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f69441a = name;
        this.f69442b = i10;
        this.f69443c = i11;
    }

    public static /* synthetic */ HttpProtocolVersion copy$default(HttpProtocolVersion httpProtocolVersion, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = httpProtocolVersion.f69441a;
        }
        if ((i12 & 2) != 0) {
            i10 = httpProtocolVersion.f69442b;
        }
        if ((i12 & 4) != 0) {
            i11 = httpProtocolVersion.f69443c;
        }
        return httpProtocolVersion.copy(str, i10, i11);
    }

    @NotNull
    public final String component1() {
        return this.f69441a;
    }

    public final int component2() {
        return this.f69442b;
    }

    public final int component3() {
        return this.f69443c;
    }

    @NotNull
    public final HttpProtocolVersion copy(@NotNull String name, int i10, int i11) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new HttpProtocolVersion(name, i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpProtocolVersion)) {
            return false;
        }
        HttpProtocolVersion httpProtocolVersion = (HttpProtocolVersion) obj;
        return Intrinsics.areEqual(this.f69441a, httpProtocolVersion.f69441a) && this.f69442b == httpProtocolVersion.f69442b && this.f69443c == httpProtocolVersion.f69443c;
    }

    public final int getMajor() {
        return this.f69442b;
    }

    public final int getMinor() {
        return this.f69443c;
    }

    @NotNull
    public final String getName() {
        return this.f69441a;
    }

    public int hashCode() {
        return (((this.f69441a.hashCode() * 31) + Integer.hashCode(this.f69442b)) * 31) + Integer.hashCode(this.f69443c);
    }

    @NotNull
    public String toString() {
        return this.f69441a + '/' + this.f69442b + '.' + this.f69443c;
    }
}
