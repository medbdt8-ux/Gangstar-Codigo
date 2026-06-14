package io.ktor.client.request;

import io.ktor.client.HttpClient;
import io.ktor.client.request.BuildersJvmKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLUtilsJvmKt;
import java.net.URISyntaxException;
import java.net.URL;
import jc.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class BuildersJvmKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final m A(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m B(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m C(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m D(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m E(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m F(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    @Nullable
    public static final Object delete(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpResponse> cVar) throws URISyntaxException {
        a aVar = new a();
        HttpMethod.a aVar2 = HttpMethod.f69424b;
        aVar.setMethod(aVar2.getDelete());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        aVar.setMethod(aVar2.getDelete());
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object delete$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.b
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.q((io.ktor.client.request.a) obj2);
                }
            };
        }
        return delete(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object get(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpResponse> cVar) throws URISyntaxException {
        a aVar = new a();
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        aVar.setMethod(HttpMethod.f69424b.getGet());
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object get$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.o
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.r((io.ktor.client.request.a) obj2);
                }
            };
        }
        return get(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object head(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpResponse> cVar) throws URISyntaxException {
        a aVar = new a();
        HttpMethod.a aVar2 = HttpMethod.f69424b;
        aVar.setMethod(aVar2.getHead());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        aVar.setMethod(aVar2.getHead());
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object head$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.k
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.s((io.ktor.client.request.a) obj2);
                }
            };
        }
        return head(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object options(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpResponse> cVar) throws URISyntaxException {
        a aVar = new a();
        HttpMethod.a aVar2 = HttpMethod.f69424b;
        aVar.setMethod(aVar2.getOptions());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        aVar.setMethod(aVar2.getOptions());
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object options$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.i
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.t((io.ktor.client.request.a) obj2);
                }
            };
        }
        return options(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object patch(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpResponse> cVar) throws URISyntaxException {
        a aVar = new a();
        HttpMethod.a aVar2 = HttpMethod.f69424b;
        aVar.setMethod(aVar2.getPatch());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        aVar.setMethod(aVar2.getPatch());
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object patch$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.j
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.u((io.ktor.client.request.a) obj2);
                }
            };
        }
        return patch(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object post(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpResponse> cVar) throws URISyntaxException {
        a aVar = new a();
        HttpMethod.a aVar2 = HttpMethod.f69424b;
        aVar.setMethod(aVar2.getPost());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        aVar.setMethod(aVar2.getPost());
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object post$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.m
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.v((io.ktor.client.request.a) obj2);
                }
            };
        }
        return post(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object prepareDelete(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpStatement> cVar) throws URISyntaxException {
        a aVar = new a();
        aVar.setMethod(HttpMethod.f69424b.getDelete());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    public static /* synthetic */ Object prepareDelete$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.e
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.w((io.ktor.client.request.a) obj2);
                }
            };
        }
        return prepareDelete(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object prepareGet(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpStatement> cVar) throws URISyntaxException {
        a aVar = new a();
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        aVar.setMethod(HttpMethod.f69424b.getGet());
        return new HttpStatement(aVar, httpClient);
    }

    public static /* synthetic */ Object prepareGet$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.g
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.x((io.ktor.client.request.a) obj2);
                }
            };
        }
        return prepareGet(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object prepareHead(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpStatement> cVar) throws URISyntaxException {
        a aVar = new a();
        aVar.setMethod(HttpMethod.f69424b.getHead());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    public static /* synthetic */ Object prepareHead$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.n
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.y((io.ktor.client.request.a) obj2);
                }
            };
        }
        return prepareHead(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object prepareOptions(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpStatement> cVar) throws URISyntaxException {
        a aVar = new a();
        aVar.setMethod(HttpMethod.f69424b.getOptions());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    public static /* synthetic */ Object prepareOptions$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.p
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.z((io.ktor.client.request.a) obj2);
                }
            };
        }
        return prepareOptions(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object preparePatch(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpStatement> cVar) throws URISyntaxException {
        a aVar = new a();
        aVar.setMethod(HttpMethod.f69424b.getPatch());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    public static /* synthetic */ Object preparePatch$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.a
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.A((io.ktor.client.request.a) obj2);
                }
            };
        }
        return preparePatch(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object preparePost(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpStatement> cVar) throws URISyntaxException {
        a aVar = new a();
        aVar.setMethod(HttpMethod.f69424b.getPost());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    public static /* synthetic */ Object preparePost$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.c
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.B((io.ktor.client.request.a) obj2);
                }
            };
        }
        return preparePost(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object preparePut(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpStatement> cVar) throws URISyntaxException {
        a aVar = new a();
        aVar.setMethod(HttpMethod.f69424b.getPut());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    public static /* synthetic */ Object preparePut$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.d
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.C((io.ktor.client.request.a) obj2);
                }
            };
        }
        return preparePut(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object prepareRequest(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpStatement> cVar) throws URISyntaxException {
        a aVar = new a();
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    public static /* synthetic */ Object prepareRequest$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.l
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.D((io.ktor.client.request.a) obj2);
                }
            };
        }
        return prepareRequest(httpClient, url, lVar, cVar);
    }

    @Nullable
    public static final Object put(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpResponse> cVar) throws URISyntaxException {
        a aVar = new a();
        HttpMethod.a aVar2 = HttpMethod.f69424b;
        aVar.setMethod(aVar2.getPut());
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        aVar.setMethod(aVar2.getPut());
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object put$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.f
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.E((io.ktor.client.request.a) obj2);
                }
            };
        }
        return put(httpClient, url, lVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m q(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m r(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    @Nullable
    public static final Object request(@NotNull HttpClient httpClient, @NotNull URL url, @NotNull l lVar, @NotNull c<? super HttpResponse> cVar) throws URISyntaxException {
        a aVar = new a();
        URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object request$default(HttpClient httpClient, URL url, l lVar, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = new l() { // from class: la.h
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return BuildersJvmKt.F((io.ktor.client.request.a) obj2);
                }
            };
        }
        return request(httpClient, url, lVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m s(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m t(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m u(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m v(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m w(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m x(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m y(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m z(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m.f77947a;
    }
}
