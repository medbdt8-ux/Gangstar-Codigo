package io.ktor.http;

import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpMethod {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f69424b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HttpMethod f69425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HttpMethod f69426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HttpMethod f69427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HttpMethod f69428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final HttpMethod f69429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final HttpMethod f69430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final HttpMethod f69431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final List f69432j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69433a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final List<HttpMethod> getDefaultMethods() {
            return HttpMethod.f69432j;
        }

        @NotNull
        public final HttpMethod getDelete() {
            return HttpMethod.f69429g;
        }

        @NotNull
        public final HttpMethod getGet() {
            return HttpMethod.f69425c;
        }

        @NotNull
        public final HttpMethod getHead() {
            return HttpMethod.f69430h;
        }

        @NotNull
        public final HttpMethod getOptions() {
            return HttpMethod.f69431i;
        }

        @NotNull
        public final HttpMethod getPatch() {
            return HttpMethod.f69428f;
        }

        @NotNull
        public final HttpMethod getPost() {
            return HttpMethod.f69426d;
        }

        @NotNull
        public final HttpMethod getPut() {
            return HttpMethod.f69427e;
        }

        @NotNull
        public final HttpMethod parse(@NotNull String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            return Intrinsics.areEqual(method, getGet().getValue()) ? getGet() : Intrinsics.areEqual(method, getPost().getValue()) ? getPost() : Intrinsics.areEqual(method, getPut().getValue()) ? getPut() : Intrinsics.areEqual(method, getPatch().getValue()) ? getPatch() : Intrinsics.areEqual(method, getDelete().getValue()) ? getDelete() : Intrinsics.areEqual(method, getHead().getValue()) ? getHead() : Intrinsics.areEqual(method, getOptions().getValue()) ? getOptions() : new HttpMethod(method);
        }

        private a() {
        }
    }

    static {
        HttpMethod httpMethod = new HttpMethod("GET");
        f69425c = httpMethod;
        HttpMethod httpMethod2 = new HttpMethod("POST");
        f69426d = httpMethod2;
        HttpMethod httpMethod3 = new HttpMethod("PUT");
        f69427e = httpMethod3;
        HttpMethod httpMethod4 = new HttpMethod("PATCH");
        f69428f = httpMethod4;
        HttpMethod httpMethod5 = new HttpMethod("DELETE");
        f69429g = httpMethod5;
        HttpMethod httpMethod6 = new HttpMethod("HEAD");
        f69430h = httpMethod6;
        HttpMethod httpMethod7 = new HttpMethod("OPTIONS");
        f69431i = httpMethod7;
        f69432j = b0.listOf((Object[]) new HttpMethod[]{httpMethod, httpMethod2, httpMethod3, httpMethod4, httpMethod5, httpMethod6, httpMethod7});
    }

    public HttpMethod(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f69433a = value;
    }

    public static /* synthetic */ HttpMethod copy$default(HttpMethod httpMethod, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = httpMethod.f69433a;
        }
        return httpMethod.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f69433a;
    }

    @NotNull
    public final HttpMethod copy(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new HttpMethod(value);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HttpMethod) && Intrinsics.areEqual(this.f69433a, ((HttpMethod) obj).f69433a);
    }

    @NotNull
    public final String getValue() {
        return this.f69433a;
    }

    public int hashCode() {
        return this.f69433a.hashCode();
    }

    @NotNull
    public String toString() {
        return this.f69433a;
    }
}
