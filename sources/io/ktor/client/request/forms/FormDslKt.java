package io.ktor.client.request.forms;

import io.ktor.http.ContentType;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.o;
import io.ktor.utils.io.core.ByteReadPacketKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Source;
import na.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FormDslKt {

    public static final class a implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oc.l f69179a;

        public a(oc.l lVar) {
            this.f69179a = lVar;
        }

        @Override // oc.a
        public final Source invoke() {
            oc.l lVar = this.f69179a;
            Buffer buffer = new Buffer();
            lVar.invoke(buffer);
            return buffer;
        }
    }

    public static final void append(@NotNull FormBuilder formBuilder, @NotNull String key, @NotNull Headers headers, @Nullable Long l10, @NotNull oc.l bodyBuilder) {
        Intrinsics.checkNotNullParameter(formBuilder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(bodyBuilder, "bodyBuilder");
        formBuilder.append(new FormPart(key, new m(l10, new a(bodyBuilder)), headers));
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String key, Headers headers, Long l10, oc.l bodyBuilder, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            headers = Headers.f69367a.getEmpty();
        }
        if ((i10 & 4) != 0) {
            l10 = null;
        }
        Intrinsics.checkNotNullParameter(formBuilder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(bodyBuilder, "bodyBuilder");
        formBuilder.append(new FormPart(key, new m(l10, new a(bodyBuilder)), headers));
    }

    @NotNull
    public static final List<io.ktor.http.content.o> formData(@NotNull FormPart<?>... values) {
        io.ktor.http.content.o aVar;
        Intrinsics.checkNotNullParameter(values, "values");
        ArrayList arrayList = new ArrayList();
        for (FormPart<?> formPart : values) {
            String strComponent1 = formPart.component1();
            final Object objComponent2 = formPart.component2();
            Headers headersComponent3 = formPart.component3();
            x xVar = new x(0, 1, null);
            HttpHeaders httpHeaders = HttpHeaders.f69372a;
            xVar.append(httpHeaders.getContentDisposition(), "form-data; name=" + HeaderValueWithParametersKt.escapeIfNeeded(strComponent1));
            xVar.appendAll(headersComponent3);
            if (objComponent2 instanceof String) {
                aVar = new o.d((String) objComponent2, new oc.a() { // from class: io.ktor.client.request.forms.e
                    @Override // oc.a
                    public final Object invoke() {
                        return FormDslKt.i();
                    }
                }, xVar.build());
            } else if (objComponent2 instanceof Number) {
                aVar = new o.d(objComponent2.toString(), new oc.a() { // from class: io.ktor.client.request.forms.f
                    @Override // oc.a
                    public final Object invoke() {
                        return FormDslKt.j();
                    }
                }, xVar.build());
            } else if (objComponent2 instanceof Boolean) {
                aVar = new o.d(String.valueOf(((Boolean) objComponent2).booleanValue()), new oc.a() { // from class: io.ktor.client.request.forms.g
                    @Override // oc.a
                    public final Object invoke() {
                        return FormDslKt.k();
                    }
                }, xVar.build());
            } else if (objComponent2 instanceof byte[]) {
                xVar.append(httpHeaders.getContentLength(), String.valueOf(((byte[]) objComponent2).length));
                aVar = new o.b(new oc.a() { // from class: io.ktor.client.request.forms.h
                    @Override // oc.a
                    public final Object invoke() {
                        return FormDslKt.l(objComponent2);
                    }
                }, new oc.a() { // from class: io.ktor.client.request.forms.i
                    @Override // oc.a
                    public final Object invoke() {
                        return FormDslKt.m();
                    }
                }, xVar.build());
            } else if (objComponent2 instanceof Source) {
                if (objComponent2 instanceof Buffer) {
                    xVar.append(httpHeaders.getContentLength(), String.valueOf(ByteReadPacketKt.getRemaining((Source) objComponent2)));
                }
                aVar = new o.b(new oc.a() { // from class: io.ktor.client.request.forms.j
                    @Override // oc.a
                    public final Object invoke() {
                        return FormDslKt.n(objComponent2);
                    }
                }, new oc.a() { // from class: io.ktor.client.request.forms.k
                    @Override // oc.a
                    public final Object invoke() {
                        return FormDslKt.o(objComponent2);
                    }
                }, xVar.build());
            } else if (objComponent2 instanceof m) {
                m mVar = (m) objComponent2;
                Long size = mVar.getSize();
                if (size != null) {
                    xVar.append(httpHeaders.getContentLength(), size.toString());
                }
                aVar = new o.b(mVar.getBlock(), new oc.a() { // from class: io.ktor.client.request.forms.l
                    @Override // oc.a
                    public final Object invoke() {
                        return FormDslKt.p();
                    }
                }, xVar.build());
            } else {
                if (!(objComponent2 instanceof io.ktor.client.request.forms.a)) {
                    throw new IllegalStateException(("Unknown form content type: " + objComponent2).toString());
                }
                io.ktor.client.request.forms.a aVar2 = (io.ktor.client.request.forms.a) objComponent2;
                Long size2 = aVar2.getSize();
                if (size2 != null) {
                    xVar.append(httpHeaders.getContentLength(), size2.toString());
                }
                aVar = new o.a(aVar2.getBlock(), xVar.build());
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m i() {
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m j() {
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m k() {
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Source l(Object obj) {
        return ByteReadPacketKt.ByteReadPacket$default((byte[]) obj, 0, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m m() {
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Source n(Object obj) {
        return ((Source) obj).peek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m o(Object obj) {
        ((Source) obj).close();
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m p() {
        return kotlin.m.f77947a;
    }

    public static final void append(@NotNull FormBuilder formBuilder, @NotNull String key, @NotNull String filename, @Nullable ContentType contentType, @Nullable Long l10, @NotNull oc.l bodyBuilder) {
        Intrinsics.checkNotNullParameter(formBuilder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(bodyBuilder, "bodyBuilder");
        x xVar = new x(0, 1, null);
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        xVar.set(httpHeaders.getContentDisposition(), "filename=" + HeaderValueWithParametersKt.escapeIfNeeded(filename));
        if (contentType != null) {
            xVar.set(httpHeaders.getContentType(), contentType.toString());
        }
        formBuilder.append(new FormPart(key, new m(l10, new a(bodyBuilder)), xVar.build()));
    }

    @NotNull
    public static final List<io.ktor.http.content.o> formData(@NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        FormBuilder formBuilder = new FormBuilder();
        block.invoke(formBuilder);
        FormPart[] formPartArr = (FormPart[]) formBuilder.build$ktor_client_core().toArray(new FormPart[0]);
        return formData((FormPart<?>[]) Arrays.copyOf(formPartArr, formPartArr.length));
    }
}
