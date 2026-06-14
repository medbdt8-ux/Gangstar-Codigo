package io.ktor.client.request.forms;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.Parameters;
import java.util.List;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FormBuildersKt {

    public static final class a implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f69172a = new a();

        public final void invoke(io.ktor.client.request.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((io.ktor.client.request.a) obj);
            return kotlin.m.f77947a;
        }
    }

    public static final class b implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f69173a = new b();

        public final void invoke(io.ktor.client.request.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((io.ktor.client.request.a) obj);
            return kotlin.m.f77947a;
        }
    }

    public static final class c implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f69174a = new c();

        public final void invoke(io.ktor.client.request.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((io.ktor.client.request.a) obj);
            return kotlin.m.f77947a;
        }
    }

    public static final class d implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f69175a = new d();

        public final void invoke(io.ktor.client.request.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((io.ktor.client.request.a) obj);
            return kotlin.m.f77947a;
        }
    }

    public static final class e implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f69176a = new e();

        public final void invoke(io.ktor.client.request.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((io.ktor.client.request.a) obj);
            return kotlin.m.f77947a;
        }
    }

    public static final class f implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f69177a = new f();

        public final void invoke(io.ktor.client.request.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((io.ktor.client.request.a) obj);
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m c(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    @Nullable
    public static final Object prepareForm(@NotNull HttpClient httpClient, @NotNull Parameters parameters, boolean z10, @NotNull oc.l lVar, @NotNull jc.c<? super HttpStatement> cVar) {
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        if (z10) {
            aVar.setMethod(HttpMethod.f69424b.getGet());
            aVar.getUrl().getParameters().appendAll(parameters);
        } else {
            aVar.setMethod(HttpMethod.f69424b.getPost());
            aVar.setBody(new io.ktor.client.request.forms.d(parameters));
            aVar.setBodyType(null);
        }
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    public static /* synthetic */ Object prepareForm$default(HttpClient httpClient, Parameters parameters, boolean z10, oc.l lVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            parameters = Parameters.f69480b.getEmpty();
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            lVar = a.f69172a;
        }
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        if (z10) {
            aVar.setMethod(HttpMethod.f69424b.getGet());
            aVar.getUrl().getParameters().appendAll(parameters);
        } else {
            aVar.setMethod(HttpMethod.f69424b.getPost());
            aVar.setBody(new io.ktor.client.request.forms.d(parameters));
            aVar.setBodyType(null);
        }
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    @Nullable
    public static final Object prepareFormWithBinaryData(@NotNull HttpClient httpClient, @NotNull List<? extends io.ktor.http.content.o> list, @NotNull oc.l lVar, @NotNull jc.c<? super HttpStatement> cVar) {
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        aVar.setMethod(HttpMethod.f69424b.getPost());
        aVar.setBody(new MultiPartFormDataContent(list, null, null, 6, null));
        aVar.setBodyType(null);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    public static /* synthetic */ Object prepareFormWithBinaryData$default(HttpClient httpClient, List list, oc.l lVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = b.f69173a;
        }
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        aVar.setMethod(HttpMethod.f69424b.getPost());
        aVar.setBody(new MultiPartFormDataContent(list, null, null, 6, null));
        aVar.setBodyType(null);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    @Nullable
    public static final Object submitForm(@NotNull HttpClient httpClient, @NotNull Parameters parameters, boolean z10, @NotNull oc.l lVar, @NotNull jc.c<? super HttpResponse> cVar) {
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        if (z10) {
            aVar.setMethod(HttpMethod.f69424b.getGet());
            aVar.getUrl().getParameters().appendAll(parameters);
        } else {
            aVar.setMethod(HttpMethod.f69424b.getPost());
            aVar.setBody(new io.ktor.client.request.forms.d(parameters));
            aVar.setBodyType(null);
        }
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object submitForm$default(HttpClient httpClient, Parameters parameters, boolean z10, oc.l lVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            parameters = Parameters.f69480b.getEmpty();
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            lVar = d.f69175a;
        }
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        if (z10) {
            aVar.setMethod(HttpMethod.f69424b.getGet());
            aVar.getUrl().getParameters().appendAll(parameters);
        } else {
            aVar.setMethod(HttpMethod.f69424b.getPost());
            aVar.setBody(new io.ktor.client.request.forms.d(parameters));
            aVar.setBodyType(null);
        }
        lVar.invoke(aVar);
        HttpStatement httpStatement = new HttpStatement(aVar, httpClient);
        InlineMarker.mark(0);
        Object objExecute = httpStatement.execute(cVar);
        InlineMarker.mark(1);
        return objExecute;
    }

    @Nullable
    public static final Object submitFormWithBinaryData(@NotNull HttpClient httpClient, @NotNull List<? extends io.ktor.http.content.o> list, @NotNull oc.l lVar, @NotNull jc.c<? super HttpResponse> cVar) {
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        aVar.setMethod(HttpMethod.f69424b.getPost());
        aVar.setBody(new MultiPartFormDataContent(list, null, null, 6, null));
        aVar.setBodyType(null);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object submitFormWithBinaryData$default(HttpClient httpClient, List list, oc.l lVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar = e.f69176a;
        }
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        aVar.setMethod(HttpMethod.f69424b.getPost());
        aVar.setBody(new MultiPartFormDataContent(list, null, null, 6, null));
        aVar.setBodyType(null);
        lVar.invoke(aVar);
        HttpStatement httpStatement = new HttpStatement(aVar, httpClient);
        InlineMarker.mark(0);
        Object objExecute = httpStatement.execute(cVar);
        InlineMarker.mark(1);
        return objExecute;
    }

    @Nullable
    public static final Object prepareFormWithBinaryData(@NotNull HttpClient httpClient, @NotNull String str, @NotNull List<? extends io.ktor.http.content.o> list, @NotNull oc.l lVar, @NotNull jc.c<? super HttpStatement> cVar) {
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        aVar.setMethod(HttpMethod.f69424b.getPost());
        aVar.setBody(new MultiPartFormDataContent(list, null, null, 6, null));
        aVar.setBodyType(null);
        HttpRequestKt.url(aVar, str);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    @Nullable
    public static final Object submitFormWithBinaryData(@NotNull HttpClient httpClient, @NotNull String str, @NotNull List<? extends io.ktor.http.content.o> list, @NotNull oc.l lVar, @NotNull jc.c<? super HttpResponse> cVar) {
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        aVar.setMethod(HttpMethod.f69424b.getPost());
        aVar.setBody(new MultiPartFormDataContent(list, null, null, 6, null));
        aVar.setBodyType(null);
        HttpRequestKt.url(aVar, str);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object prepareFormWithBinaryData$default(HttpClient httpClient, String str, List list, oc.l lVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            lVar = c.f69174a;
        }
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        aVar.setMethod(HttpMethod.f69424b.getPost());
        aVar.setBody(new MultiPartFormDataContent(list, null, null, 6, null));
        aVar.setBodyType(null);
        HttpRequestKt.url(aVar, str);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    public static /* synthetic */ Object submitFormWithBinaryData$default(HttpClient httpClient, String str, List list, oc.l lVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            lVar = f.f69177a;
        }
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        aVar.setMethod(HttpMethod.f69424b.getPost());
        aVar.setBody(new MultiPartFormDataContent(list, null, null, 6, null));
        aVar.setBodyType(null);
        HttpRequestKt.url(aVar, str);
        lVar.invoke(aVar);
        HttpStatement httpStatement = new HttpStatement(aVar, httpClient);
        InlineMarker.mark(0);
        Object objExecute = httpStatement.execute(cVar);
        InlineMarker.mark(1);
        return objExecute;
    }

    @Nullable
    public static final Object prepareForm(@NotNull HttpClient httpClient, @NotNull String str, @NotNull Parameters parameters, boolean z10, @NotNull oc.l lVar, @NotNull jc.c<? super HttpStatement> cVar) {
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        if (z10) {
            aVar.setMethod(HttpMethod.f69424b.getGet());
            aVar.getUrl().getParameters().appendAll(parameters);
        } else {
            aVar.setMethod(HttpMethod.f69424b.getPost());
            aVar.setBody(new io.ktor.client.request.forms.d(parameters));
            aVar.setBodyType(null);
        }
        HttpRequestKt.url(aVar, str);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient);
    }

    @Nullable
    public static final Object submitForm(@NotNull HttpClient httpClient, @NotNull String str, @NotNull Parameters parameters, boolean z10, @NotNull oc.l lVar, @NotNull jc.c<? super HttpResponse> cVar) {
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        if (z10) {
            aVar.setMethod(HttpMethod.f69424b.getGet());
            aVar.getUrl().getParameters().appendAll(parameters);
        } else {
            aVar.setMethod(HttpMethod.f69424b.getPost());
            aVar.setBody(new io.ktor.client.request.forms.d(parameters));
            aVar.setBodyType(null);
        }
        HttpRequestKt.url(aVar, str);
        lVar.invoke(aVar);
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static /* synthetic */ Object prepareForm$default(HttpClient httpClient, String str, Parameters parameters, boolean z10, oc.l lVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            parameters = Parameters.f69480b.getEmpty();
        }
        Parameters parameters2 = parameters;
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            lVar = new oc.l() { // from class: io.ktor.client.request.forms.b
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return FormBuildersKt.c((io.ktor.client.request.a) obj2);
                }
            };
        }
        return prepareForm(httpClient, str, parameters2, z11, lVar, cVar);
    }

    public static /* synthetic */ Object submitForm$default(HttpClient httpClient, String str, Parameters parameters, boolean z10, oc.l lVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            parameters = Parameters.f69480b.getEmpty();
        }
        Parameters parameters2 = parameters;
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            lVar = new oc.l() { // from class: io.ktor.client.request.forms.c
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return FormBuildersKt.d((io.ktor.client.request.a) obj2);
                }
            };
        }
        return submitForm(httpClient, str, parameters2, z11, lVar, cVar);
    }
}
