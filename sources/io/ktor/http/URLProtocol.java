package io.ktor.http;

import androidx.webkit.ProxyConfig;
import io.ktor.util.CharsetKt;
import io.ktor.util.TextKt;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class URLProtocol implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f69490a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final URLProtocol f69491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final URLProtocol f69492c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final URLProtocol f69493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final URLProtocol f69494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final URLProtocol f69495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map f69496h;
    private final int defaultPort;

    @NotNull
    private final String name;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final URLProtocol createOrDefault(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            String lowerCasePreservingASCIIRules = TextKt.toLowerCasePreservingASCIIRules(name);
            URLProtocol uRLProtocol = URLProtocol.f69490a.getByName().get(lowerCasePreservingASCIIRules);
            return uRLProtocol == null ? new URLProtocol(lowerCasePreservingASCIIRules, 0) : uRLProtocol;
        }

        @NotNull
        public final Map<String, URLProtocol> getByName() {
            return URLProtocol.f69496h;
        }

        @NotNull
        public final URLProtocol getHTTP() {
            return URLProtocol.f69491b;
        }

        @NotNull
        public final URLProtocol getHTTPS() {
            return URLProtocol.f69492c;
        }

        @NotNull
        public final URLProtocol getSOCKS() {
            return URLProtocol.f69495g;
        }

        @NotNull
        public final URLProtocol getWS() {
            return URLProtocol.f69493e;
        }

        @NotNull
        public final URLProtocol getWSS() {
            return URLProtocol.f69494f;
        }

        private a() {
        }
    }

    static {
        URLProtocol uRLProtocol = new URLProtocol(ProxyConfig.MATCH_HTTP, 80);
        f69491b = uRLProtocol;
        URLProtocol uRLProtocol2 = new URLProtocol("https", 443);
        f69492c = uRLProtocol2;
        URLProtocol uRLProtocol3 = new URLProtocol("ws", 80);
        f69493e = uRLProtocol3;
        URLProtocol uRLProtocol4 = new URLProtocol("wss", 443);
        f69494f = uRLProtocol4;
        URLProtocol uRLProtocol5 = new URLProtocol("socks", 1080);
        f69495g = uRLProtocol5;
        List listListOf = b0.listOf((Object[]) new URLProtocol[]{uRLProtocol, uRLProtocol2, uRLProtocol3, uRLProtocol4, uRLProtocol5});
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap.put(((URLProtocol) obj).name, obj);
        }
        f69496h = linkedHashMap;
    }

    public URLProtocol(@NotNull String name, int i10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.defaultPort = i10;
        for (int i11 = 0; i11 < name.length(); i11++) {
            if (!CharsetKt.isLowerCase(name.charAt(i11))) {
                throw new IllegalArgumentException("All characters should be lower case");
            }
        }
    }

    public static /* synthetic */ URLProtocol copy$default(URLProtocol uRLProtocol, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = uRLProtocol.name;
        }
        if ((i11 & 2) != 0) {
            i10 = uRLProtocol.defaultPort;
        }
        return uRLProtocol.copy(str, i10);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.defaultPort;
    }

    @NotNull
    public final URLProtocol copy(@NotNull String name, int i10) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new URLProtocol(name, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof URLProtocol)) {
            return false;
        }
        URLProtocol uRLProtocol = (URLProtocol) obj;
        return Intrinsics.areEqual(this.name, uRLProtocol.name) && this.defaultPort == uRLProtocol.defaultPort;
    }

    public final int getDefaultPort() {
        return this.defaultPort;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + Integer.hashCode(this.defaultPort);
    }

    @NotNull
    public String toString() {
        return "URLProtocol(name=" + this.name + ", defaultPort=" + this.defaultPort + ')';
    }
}
