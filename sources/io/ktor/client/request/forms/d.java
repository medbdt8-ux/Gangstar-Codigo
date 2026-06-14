package io.ktor.client.request.forms;

import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HttpUrlEncodedKt;
import io.ktor.http.Parameters;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.core.StringsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d extends OutgoingContent.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Parameters f69193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f69194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f69195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentType f69196e;

    public d(@NotNull Parameters formData) {
        Intrinsics.checkNotNullParameter(formData, "formData");
        this.f69193b = formData;
        this.f69194c = StringsKt.toByteArray$default(HttpUrlEncodedKt.formUrlEncode(formData), null, 1, null);
        this.f69195d = r3.length;
        this.f69196e = ContentTypesKt.withCharset(ContentType.a.f69277a.getFormUrlEncoded(), kotlin.text.c.f78271b);
    }

    @Override // io.ktor.http.content.OutgoingContent.a
    @NotNull
    public byte[] bytes() {
        return this.f69194c;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public Long getContentLength() {
        return Long.valueOf(this.f69195d);
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public ContentType getContentType() {
        return this.f69196e;
    }

    @NotNull
    public final Parameters getFormData() {
        return this.f69193b;
    }
}
