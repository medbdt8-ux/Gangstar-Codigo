package io.ktor.http.content;

import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.o;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.a f69633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Headers f69634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.f f69635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlin.f f69636d;

    public static final class a extends o {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final oc.a f69637e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull oc.a provider, @NotNull Headers partHeaders) {
            super(new oc.a() { // from class: io.ktor.http.content.n
                @Override // oc.a
                public final Object invoke() {
                    return o.a.f();
                }
            }, partHeaders, null);
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(partHeaders, "partHeaders");
            this.f69637e = provider;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m f() {
            return kotlin.m.f77947a;
        }

        @NotNull
        public final oc.a getProvider() {
            return this.f69637e;
        }
    }

    public static final class b extends o {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final oc.a f69638e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull oc.a provider, @NotNull oc.a dispose, @NotNull Headers partHeaders) {
            super(dispose, partHeaders, null);
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(dispose, "dispose");
            Intrinsics.checkNotNullParameter(partHeaders, "partHeaders");
            this.f69638e = provider;
        }

        @NotNull
        public final oc.a getProvider() {
            return this.f69638e;
        }
    }

    public static final class c extends o {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final oc.a f69639e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f69640f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull oc.a provider, @NotNull oc.a dispose, @NotNull Headers partHeaders) {
            super(dispose, partHeaders, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(dispose, "dispose");
            Intrinsics.checkNotNullParameter(partHeaders, "partHeaders");
            this.f69639e = provider;
            ContentDisposition contentDisposition = getContentDisposition();
            this.f69640f = contentDisposition != null ? contentDisposition.parameter("filename") : null;
        }

        @Nullable
        public final String getOriginalFileName() {
            return this.f69640f;
        }

        @NotNull
        public final oc.a getProvider() {
            return this.f69639e;
        }
    }

    public static final class d extends o {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f69641e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull String value, @NotNull oc.a dispose, @NotNull Headers partHeaders) {
            super(dispose, partHeaders, null);
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(dispose, "dispose");
            Intrinsics.checkNotNullParameter(partHeaders, "partHeaders");
            this.f69641e = value;
        }

        @NotNull
        public final String getValue() {
            return this.f69641e;
        }
    }

    public /* synthetic */ o(oc.a aVar, Headers headers, kotlin.jvm.internal.l lVar) {
        this(aVar, headers);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentDisposition c(o oVar) {
        String str = oVar.f69634b.get(HttpHeaders.f69372a.getContentDisposition());
        if (str != null) {
            return ContentDisposition.f69264d.parse(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentType d(o oVar) {
        String str = oVar.f69634b.get(HttpHeaders.f69372a.getContentType());
        if (str != null) {
            return ContentType.f69273f.parse(str);
        }
        return null;
    }

    @Nullable
    public final ContentDisposition getContentDisposition() {
        return (ContentDisposition) this.f69635c.getValue();
    }

    @Nullable
    public final ContentType getContentType() {
        return (ContentType) this.f69636d.getValue();
    }

    @NotNull
    public final oc.a getDispose() {
        return this.f69633a;
    }

    @NotNull
    public final Headers getHeaders() {
        return this.f69634b;
    }

    @Nullable
    public final String getName() {
        ContentDisposition contentDisposition = getContentDisposition();
        if (contentDisposition != null) {
            return contentDisposition.getName();
        }
        return null;
    }

    private o(oc.a aVar, Headers headers) {
        this.f69633a = aVar;
        this.f69634b = headers;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f77506c;
        this.f69635c = kotlin.g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: io.ktor.http.content.l
            @Override // oc.a
            public final Object invoke() {
                return o.c(this.f69631a);
            }
        });
        this.f69636d = kotlin.g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: io.ktor.http.content.m
            @Override // oc.a
            public final Object invoke() {
                return o.d(this.f69632a);
            }
        });
    }
}
