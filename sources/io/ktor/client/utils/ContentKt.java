package io.ktor.client.utils;

import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.Job;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ContentKt {

    public static final class a extends OutgoingContent.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Headers f69237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OutgoingContent f69238c;

        a(l lVar, OutgoingContent outgoingContent) {
            this.f69238c = outgoingContent;
            this.f69237b = (Headers) lVar.invoke(outgoingContent.getHeaders());
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Long getContentLength() {
            return this.f69238c.getContentLength();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public ContentType getContentType() {
            return this.f69238c.getContentType();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Headers getHeaders() {
            return this.f69237b;
        }

        @Override // io.ktor.http.content.OutgoingContent
        public HttpStatusCode getStatus() {
            return this.f69238c.getStatus();
        }
    }

    public static final class b extends OutgoingContent.ReadChannelContent {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Headers f69239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OutgoingContent f69240c;

        b(l lVar, OutgoingContent outgoingContent) {
            this.f69240c = outgoingContent;
            this.f69239b = (Headers) lVar.invoke(outgoingContent.getHeaders());
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Long getContentLength() {
            return this.f69240c.getContentLength();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public ContentType getContentType() {
            return this.f69240c.getContentType();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Headers getHeaders() {
            return this.f69239b;
        }

        @Override // io.ktor.http.content.OutgoingContent
        public HttpStatusCode getStatus() {
            return this.f69240c.getStatus();
        }

        @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
        public ByteReadChannel readFrom() {
            return ((OutgoingContent.ReadChannelContent) this.f69240c).readFrom();
        }

        @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
        public ByteReadChannel readFrom(LongRange range) {
            Intrinsics.checkNotNullParameter(range, "range");
            return ((OutgoingContent.ReadChannelContent) this.f69240c).readFrom(range);
        }
    }

    public static final class c extends OutgoingContent.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Headers f69241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OutgoingContent f69242c;

        c(l lVar, OutgoingContent outgoingContent) {
            this.f69242c = outgoingContent;
            this.f69241b = (Headers) lVar.invoke(outgoingContent.getHeaders());
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Long getContentLength() {
            return this.f69242c.getContentLength();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public ContentType getContentType() {
            return this.f69242c.getContentType();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Headers getHeaders() {
            return this.f69241b;
        }

        @Override // io.ktor.http.content.OutgoingContent
        public HttpStatusCode getStatus() {
            return this.f69242c.getStatus();
        }

        @Override // io.ktor.http.content.OutgoingContent.e
        public Object writeTo(ByteWriteChannel byteWriteChannel, jc.c<? super m> cVar) {
            Object objWriteTo = ((OutgoingContent.e) this.f69242c).writeTo(byteWriteChannel, cVar);
            return objWriteTo == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWriteTo : m.f77947a;
        }
    }

    public static final class d extends OutgoingContent.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Headers f69243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OutgoingContent f69244c;

        d(l lVar, OutgoingContent outgoingContent) {
            this.f69244c = outgoingContent;
            this.f69243b = (Headers) lVar.invoke(outgoingContent.getHeaders());
        }

        @Override // io.ktor.http.content.OutgoingContent.a
        public byte[] bytes() {
            return ((OutgoingContent.a) this.f69244c).bytes();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Long getContentLength() {
            return this.f69244c.getContentLength();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public ContentType getContentType() {
            return this.f69244c.getContentType();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Headers getHeaders() {
            return this.f69243b;
        }

        @Override // io.ktor.http.content.OutgoingContent
        public HttpStatusCode getStatus() {
            return this.f69244c.getStatus();
        }
    }

    public static final class e extends OutgoingContent.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Headers f69245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OutgoingContent f69246c;

        e(l lVar, OutgoingContent outgoingContent) {
            this.f69246c = outgoingContent;
            this.f69245b = (Headers) lVar.invoke(outgoingContent.getHeaders());
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Long getContentLength() {
            return this.f69246c.getContentLength();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public ContentType getContentType() {
            return this.f69246c.getContentType();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Headers getHeaders() {
            return this.f69245b;
        }

        @Override // io.ktor.http.content.OutgoingContent.d
        public Object upgrade(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, jc.c<? super Job> cVar) {
            return ((OutgoingContent.d) this.f69246c).upgrade(byteReadChannel, byteWriteChannel, coroutineContext, coroutineContext2, cVar);
        }
    }

    @NotNull
    public static final OutgoingContent wrapHeaders(@NotNull OutgoingContent outgoingContent, @NotNull l block) {
        Intrinsics.checkNotNullParameter(outgoingContent, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (outgoingContent instanceof OutgoingContent.c) {
            return new a(block, outgoingContent);
        }
        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
            return new b(block, outgoingContent);
        }
        if (outgoingContent instanceof OutgoingContent.e) {
            return new c(block, outgoingContent);
        }
        if (outgoingContent instanceof OutgoingContent.a) {
            return new d(block, outgoingContent);
        }
        if (outgoingContent instanceof OutgoingContent.d) {
            return new e(block, outgoingContent);
        }
        if (outgoingContent instanceof OutgoingContent.b) {
            return wrapHeaders(((OutgoingContent.b) outgoingContent).delegate(), block);
        }
        throw new NoWhenBranchMatchedException();
    }
}
