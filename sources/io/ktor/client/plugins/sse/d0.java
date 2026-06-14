package io.ktor.client.plugins.sse;

import io.ktor.http.ContentType;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d0 extends OutgoingContent.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f69047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f69048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f69049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f69050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CoroutineContext f69051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final io.ktor.client.request.a f69052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Headers f69053i;

    public /* synthetic */ d0(long j10, boolean z10, boolean z11, int i10, CoroutineContext coroutineContext, io.ktor.client.request.a aVar, OutgoingContent outgoingContent, kotlin.jvm.internal.l lVar) {
        this(j10, z10, z11, i10, coroutineContext, aVar, outgoingContent);
    }

    @NotNull
    public final CoroutineContext getCallContext() {
        return this.f69051g;
    }

    @Override // io.ktor.http.content.OutgoingContent.b, io.ktor.http.content.OutgoingContent
    @NotNull
    public Headers getHeaders() {
        return this.f69053i;
    }

    @NotNull
    public final io.ktor.client.request.a getInitialRequest() {
        return this.f69052h;
    }

    public final int getMaxReconnectionAttempts() {
        return this.f69050f;
    }

    /* JADX INFO: renamed from: getReconnectionTime-UwyO8pc, reason: not valid java name */
    public final long m8108getReconnectionTimeUwyO8pc() {
        return this.f69047c;
    }

    public final boolean getShowCommentEvents() {
        return this.f69048d;
    }

    public final boolean getShowRetryEvents() {
        return this.f69049e;
    }

    @NotNull
    public String toString() {
        return "SSEClientContent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private d0(long j10, boolean z10, boolean z11, int i10, CoroutineContext callContext, io.ktor.client.request.a initialRequest, OutgoingContent requestBody) {
        super(requestBody);
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        Intrinsics.checkNotNullParameter(initialRequest, "initialRequest");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        this.f69047c = j10;
        this.f69048d = z10;
        this.f69049e = z11;
        this.f69050f = i10;
        this.f69051g = callContext;
        this.f69052h = initialRequest;
        na.x xVar = new na.x(0, 1, null);
        xVar.appendAll(requestBody.getHeaders());
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        HeaderValueWithParametersKt.append(xVar, httpHeaders.getAccept(), ContentType.e.f69317a.getEventStream());
        xVar.append(httpHeaders.getCacheControl(), "no-store");
        this.f69053i = xVar.build();
    }

    @Override // io.ktor.http.content.OutgoingContent.b
    @NotNull
    public d0 copy(@NotNull OutgoingContent delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new d0(this.f69047c, this.f69048d, this.f69049e, this.f69050f, this.f69051g, this.f69052h, delegate, null);
    }
}
