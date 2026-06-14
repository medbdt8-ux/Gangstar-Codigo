package io.ktor.http.content;

import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class p extends OutgoingContent.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentType f69643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HttpStatusCode f69644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f69645e;

    public /* synthetic */ p(String str, ContentType contentType, HttpStatusCode httpStatusCode, int i10, kotlin.jvm.internal.l lVar) {
        this(str, contentType, (i10 & 4) != 0 ? null : httpStatusCode);
    }

    @Override // io.ktor.http.content.OutgoingContent.a
    @NotNull
    public byte[] bytes() {
        return this.f69645e;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public Long getContentLength() {
        return Long.valueOf(this.f69645e.length);
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public ContentType getContentType() {
        return this.f69643c;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @Nullable
    public HttpStatusCode getStatus() {
        return this.f69644d;
    }

    @NotNull
    public final String getText() {
        return this.f69642b;
    }

    @NotNull
    public String toString() {
        return "TextContent[" + getContentType() + "] \"" + kotlin.text.j.take(this.f69642b, 30) + '\"';
    }

    public p(@NotNull String text, @NotNull ContentType contentType, @Nullable HttpStatusCode httpStatusCode) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.f69642b = text;
        this.f69643c = contentType;
        this.f69644d = httpStatusCode;
        Charset charset = ContentTypesKt.charset(getContentType());
        this.f69645e = StringsKt.toByteArray(text, charset == null ? kotlin.text.c.f78271b : charset);
    }
}
