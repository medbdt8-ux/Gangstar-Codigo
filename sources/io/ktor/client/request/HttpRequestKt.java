package io.ktor.client.request;

import io.ktor.client.plugins.sse.SSEKt;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.a;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethodKt;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLParserKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.content.OutgoingContentKt;
import io.ktor.http.d;
import io.ktor.util.AttributeKey;
import io.ktor.util.AttributesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.m;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import la.r;
import la.u;
import la.y;
import na.d0;
import na.x;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpRequestKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f69146a;

    public static final class a implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f69147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f69148b;

        public a(boolean z10, p pVar) {
            this.f69147a = z10;
            this.f69148b = pVar;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((String) obj, (String) obj2);
            return m.f77947a;
        }

        public final void invoke(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            if (this.f69147a && Intrinsics.areEqual(key, HttpHeaders.f69372a.getContentLength())) {
                return;
            }
            this.f69148b.invoke(key, value);
        }
    }

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(y.class);
        try {
            kTypeTypeOf = Reflection.typeOf(y.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f69146a = new AttributeKey("ResponseAdapterAttributeKey", new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m d(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return m.f77947a;
    }

    public static final void forEachHeader(@NotNull u uVar, @NotNull p block) {
        Intrinsics.checkNotNullParameter(uVar, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        io.ktor.client.engine.UtilsKt.mergeHeaders(uVar.getHeaders(), uVar.getBody(), new a(!HttpMethodKt.getSupportsRequestBody(uVar.getMethod()) && OutgoingContentKt.isEmpty(uVar.getBody()), block));
    }

    @NotNull
    public static final AttributeKey<y> getResponseAdapterAttributeKey() {
        return f69146a;
    }

    public static /* synthetic */ void getResponseAdapterAttributeKey$annotations() {
    }

    @NotNull
    public static final x headers(@NotNull d0 d0Var, @NotNull l block) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        x headers = d0Var.getHeaders();
        block.invoke(headers);
        return headers;
    }

    @NotNull
    public static final io.ktor.client.request.a invoke(@NotNull a.C0933a c0933a, @NotNull l block) {
        Intrinsics.checkNotNullParameter(c0933a, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        url(aVar, block);
        return aVar;
    }

    public static /* synthetic */ io.ktor.client.request.a invoke$default(a.C0933a c0933a, String str, String str2, Integer num, String str3, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            lVar = new l() { // from class: la.v
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return HttpRequestKt.c((io.ktor.http.d) obj2);
                }
            };
        }
        return invoke(c0933a, str, str2, num, str3, lVar);
    }

    public static final boolean isSseReconnectionRequest(@NotNull u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "<this>");
        return Intrinsics.areEqual(uVar.getAttributes().getOrNull(SSEKt.getSSEReconnectionRequestAttr()), Boolean.TRUE);
    }

    public static final boolean isSseRequest(@NotNull u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "<this>");
        return uVar.getBody() instanceof io.ktor.client.plugins.sse.d0;
    }

    public static final boolean isUpgradeRequest(@NotNull u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "<this>");
        return uVar.getBody() instanceof r;
    }

    @NotNull
    public static final io.ktor.client.request.a takeFrom(@NotNull io.ktor.client.request.a aVar, @NotNull HttpRequest request) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(request, "request");
        aVar.setMethod(request.getMethod());
        aVar.setBody(request.getContent());
        aVar.setBodyType((ua.a) aVar.getAttributes().getOrNull(RequestBodyKt.getBodyTypeAttributeKey()));
        URLUtilsKt.takeFrom(aVar.getUrl(), request.getUrl());
        aVar.getHeaders().appendAll(request.getHeaders());
        AttributesKt.putAll(aVar.getAttributes(), request.getAttributes());
        return aVar;
    }

    public static final void url(@NotNull io.ktor.client.request.a aVar, @NotNull l block) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(aVar.getUrl());
    }

    public static /* synthetic */ void url$default(io.ktor.client.request.a aVar, String str, String str2, Integer num, String str3, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            lVar = new l() { // from class: la.w
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return HttpRequestKt.d((io.ktor.http.d) obj2);
                }
            };
        }
        url(aVar, str, str2, num, str3, lVar);
    }

    @NotNull
    public static final io.ktor.client.request.a invoke(@NotNull a.C0933a c0933a, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull l block) {
        Intrinsics.checkNotNullParameter(c0933a, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        url(aVar, str, str2, num, str3, block);
        return aVar;
    }

    public static final void url(@NotNull io.ktor.client.request.a aVar, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull l block) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        URLBuilderKt.set(aVar.getUrl(), str, str2, num, str3, block);
    }

    public static final void url(@NotNull io.ktor.client.request.a aVar, @NotNull String urlString) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        URLParserKt.takeFrom(aVar.getUrl(), urlString);
    }

    @NotNull
    public static final io.ktor.client.request.a takeFrom(@NotNull io.ktor.client.request.a aVar, @NotNull u request) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(request, "request");
        aVar.setMethod(request.getMethod());
        aVar.setBody(request.getBody());
        aVar.setBodyType((ua.a) aVar.getAttributes().getOrNull(RequestBodyKt.getBodyTypeAttributeKey()));
        URLUtilsKt.takeFrom(aVar.getUrl(), request.getUrl());
        aVar.getHeaders().appendAll(request.getHeaders());
        AttributesKt.putAll(aVar.getAttributes(), request.getAttributes());
        return aVar;
    }
}
