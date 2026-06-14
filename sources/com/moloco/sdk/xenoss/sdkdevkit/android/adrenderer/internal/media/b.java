package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import androidx.compose.runtime.internal.StabilityInferred;
import com.ironsource.Ee;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.g0;
import io.ktor.client.plugins.i0;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import java.io.File;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import na.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class b implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f50088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f50089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.error.b f50090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HttpClient f50091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50092e;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.ChunkedMediaDownloaderImpl", f = "ChunkedMediaDownloader.kt", i = {0, 0, 0, 1, 1, 1}, l = {294, 294}, m = "downloadFullFile", n = {"this", "dstFile", Ee.f34789n, "this", "dstFile", Ee.f34789n}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f50093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f50094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f50095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f50096d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f50098f;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f50096d = obj;
            this.f50098f |= Integer.MIN_VALUE;
            return b.this.a((File) null, (HttpResponse) null, this);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$b, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.ChunkedMediaDownloaderImpl$downloadMedia$2", f = "ChunkedMediaDownloader.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {95, 106, 138, 149}, m = "invokeSuspend", n = {"previousEtag", "maxRange", "remainingBytes", "previousBytes", "chunk", "previousEtag", "maxRange", "remainingBytes", "previousBytes", "chunk", "previousEtag", "maxRange", "hasMoreData", "remainingBytes", "previousBytes", "chunk", "previousEtag", "maxRange", "remainingBytes", "previousBytes", "chunk"}, s = {"L$0", "I$0", "I$1", "J$0", "I$2", "L$0", "I$0", "I$1", "J$0", "I$2", "L$0", "I$0", "I$1", "I$2", "J$0", "I$3", "L$0", "I$0", "I$1", "J$0", "I$2"})
    public static final class C0643b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f50101c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f50102d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f50103e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Object f50104f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f50105g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f50107i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ File f50108j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a f50109k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ String f50110l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0643b(String str, File file, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar, String str2, jc.c<? super C0643b> cVar) {
            super(2, cVar);
            this.f50107i = str;
            this.f50108j = file;
            this.f50109k = aVar;
            this.f50110l = str2;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super t.a> cVar) {
            return ((C0643b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return b.this.new C0643b(this.f50107i, this.f50108j, this.f50109k, this.f50110l, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x0430 A[Catch: Exception -> 0x0034, TRY_LEAVE, TryCatch #1 {Exception -> 0x0034, blocks: (B:9:0x0028, B:48:0x0172, B:51:0x018d, B:53:0x0195, B:55:0x0199, B:56:0x01a3, B:58:0x01a6, B:62:0x0204, B:65:0x0215, B:67:0x0270, B:69:0x02c7, B:72:0x02d4, B:78:0x0318, B:82:0x034d, B:86:0x036e, B:88:0x0372, B:91:0x0390, B:92:0x03a6, B:77:0x02fc, B:95:0x03c7, B:96:0x03cc, B:97:0x03cd, B:102:0x0430, B:16:0x004e, B:19:0x006b, B:22:0x0084, B:26:0x0095, B:27:0x00bb, B:29:0x00c5, B:31:0x00d7, B:33:0x00df, B:39:0x0104, B:41:0x0108, B:42:0x0111, B:44:0x0142, B:46:0x0162, B:37:0x00e7), top: B:110:0x0012, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0172 A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:9:0x0028, B:48:0x0172, B:51:0x018d, B:53:0x0195, B:55:0x0199, B:56:0x01a3, B:58:0x01a6, B:62:0x0204, B:65:0x0215, B:67:0x0270, B:69:0x02c7, B:72:0x02d4, B:78:0x0318, B:82:0x034d, B:86:0x036e, B:88:0x0372, B:91:0x0390, B:92:0x03a6, B:77:0x02fc, B:95:0x03c7, B:96:0x03cc, B:97:0x03cd, B:102:0x0430, B:16:0x004e, B:19:0x006b, B:22:0x0084, B:26:0x0095, B:27:0x00bb, B:29:0x00c5, B:31:0x00d7, B:33:0x00df, B:39:0x0104, B:41:0x0108, B:42:0x0111, B:44:0x0142, B:46:0x0162, B:37:0x00e7), top: B:110:0x0012, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0195 A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:9:0x0028, B:48:0x0172, B:51:0x018d, B:53:0x0195, B:55:0x0199, B:56:0x01a3, B:58:0x01a6, B:62:0x0204, B:65:0x0215, B:67:0x0270, B:69:0x02c7, B:72:0x02d4, B:78:0x0318, B:82:0x034d, B:86:0x036e, B:88:0x0372, B:91:0x0390, B:92:0x03a6, B:77:0x02fc, B:95:0x03c7, B:96:0x03cc, B:97:0x03cd, B:102:0x0430, B:16:0x004e, B:19:0x006b, B:22:0x0084, B:26:0x0095, B:27:0x00bb, B:29:0x00c5, B:31:0x00d7, B:33:0x00df, B:39:0x0104, B:41:0x0108, B:42:0x0111, B:44:0x0142, B:46:0x0162, B:37:0x00e7), top: B:110:0x0012, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x01a6 A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:9:0x0028, B:48:0x0172, B:51:0x018d, B:53:0x0195, B:55:0x0199, B:56:0x01a3, B:58:0x01a6, B:62:0x0204, B:65:0x0215, B:67:0x0270, B:69:0x02c7, B:72:0x02d4, B:78:0x0318, B:82:0x034d, B:86:0x036e, B:88:0x0372, B:91:0x0390, B:92:0x03a6, B:77:0x02fc, B:95:0x03c7, B:96:0x03cc, B:97:0x03cd, B:102:0x0430, B:16:0x004e, B:19:0x006b, B:22:0x0084, B:26:0x0095, B:27:0x00bb, B:29:0x00c5, B:31:0x00d7, B:33:0x00df, B:39:0x0104, B:41:0x0108, B:42:0x0111, B:44:0x0142, B:46:0x0162, B:37:0x00e7), top: B:110:0x0012, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0214 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0215 A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:9:0x0028, B:48:0x0172, B:51:0x018d, B:53:0x0195, B:55:0x0199, B:56:0x01a3, B:58:0x01a6, B:62:0x0204, B:65:0x0215, B:67:0x0270, B:69:0x02c7, B:72:0x02d4, B:78:0x0318, B:82:0x034d, B:86:0x036e, B:88:0x0372, B:91:0x0390, B:92:0x03a6, B:77:0x02fc, B:95:0x03c7, B:96:0x03cc, B:97:0x03cd, B:102:0x0430, B:16:0x004e, B:19:0x006b, B:22:0x0084, B:26:0x0095, B:27:0x00bb, B:29:0x00c5, B:31:0x00d7, B:33:0x00df, B:39:0x0104, B:41:0x0108, B:42:0x0111, B:44:0x0142, B:46:0x0162, B:37:0x00e7), top: B:110:0x0012, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0372 A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:9:0x0028, B:48:0x0172, B:51:0x018d, B:53:0x0195, B:55:0x0199, B:56:0x01a3, B:58:0x01a6, B:62:0x0204, B:65:0x0215, B:67:0x0270, B:69:0x02c7, B:72:0x02d4, B:78:0x0318, B:82:0x034d, B:86:0x036e, B:88:0x0372, B:91:0x0390, B:92:0x03a6, B:77:0x02fc, B:95:0x03c7, B:96:0x03cc, B:97:0x03cd, B:102:0x0430, B:16:0x004e, B:19:0x006b, B:22:0x0084, B:26:0x0095, B:27:0x00bb, B:29:0x00c5, B:31:0x00d7, B:33:0x00df, B:39:0x0104, B:41:0x0108, B:42:0x0111, B:44:0x0142, B:46:0x0162, B:37:0x00e7), top: B:110:0x0012, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0389  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0390 A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:9:0x0028, B:48:0x0172, B:51:0x018d, B:53:0x0195, B:55:0x0199, B:56:0x01a3, B:58:0x01a6, B:62:0x0204, B:65:0x0215, B:67:0x0270, B:69:0x02c7, B:72:0x02d4, B:78:0x0318, B:82:0x034d, B:86:0x036e, B:88:0x0372, B:91:0x0390, B:92:0x03a6, B:77:0x02fc, B:95:0x03c7, B:96:0x03cc, B:97:0x03cd, B:102:0x0430, B:16:0x004e, B:19:0x006b, B:22:0x0084, B:26:0x0095, B:27:0x00bb, B:29:0x00c5, B:31:0x00d7, B:33:0x00df, B:39:0x0104, B:41:0x0108, B:42:0x0111, B:44:0x0142, B:46:0x0162, B:37:0x00e7), top: B:110:0x0012, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:92:0x03a6 A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:9:0x0028, B:48:0x0172, B:51:0x018d, B:53:0x0195, B:55:0x0199, B:56:0x01a3, B:58:0x01a6, B:62:0x0204, B:65:0x0215, B:67:0x0270, B:69:0x02c7, B:72:0x02d4, B:78:0x0318, B:82:0x034d, B:86:0x036e, B:88:0x0372, B:91:0x0390, B:92:0x03a6, B:77:0x02fc, B:95:0x03c7, B:96:0x03cc, B:97:0x03cd, B:102:0x0430, B:16:0x004e, B:19:0x006b, B:22:0x0084, B:26:0x0095, B:27:0x00bb, B:29:0x00c5, B:31:0x00d7, B:33:0x00df, B:39:0x0104, B:41:0x0108, B:42:0x0111, B:44:0x0142, B:46:0x0162, B:37:0x00e7), top: B:110:0x0012, inners: #0 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x0425 -> B:101:0x0429). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r43) {
            /*
                Method dump skipped, instruction units count: 1142
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b.C0643b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.ChunkedMediaDownloaderImpl", f = "ChunkedMediaDownloader.kt", i = {0, 0, 1, 1, 1}, l = {276, 278}, m = "writeChunkToFile", n = {"this", "dstFile", "this", "dstFile", "channel"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f50111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f50112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f50113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f50114d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f50116f;

        public c(jc.c<? super c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f50114d = obj;
            this.f50116f |= Integer.MIN_VALUE;
            return b.this.b(null, null, this);
        }
    }

    public b(@NotNull l mediaConfig, @NotNull h0 connectivityService, @NotNull com.moloco.sdk.internal.error.b errorReportingService, @NotNull HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(mediaConfig, "mediaConfig");
        Intrinsics.checkNotNullParameter(connectivityService, "connectivityService");
        Intrinsics.checkNotNullParameter(errorReportingService, "errorReportingService");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.f50088a = mediaConfig;
        this.f50089b = connectivityService;
        this.f50090c = errorReportingService;
        this.f50091d = httpClient;
        this.f50092e = "ChunkedMediaDownloader";
    }

    public static final long a(g0 delayMillis, int i10) {
        Intrinsics.checkNotNullParameter(delayMillis, "$this$delayMillis");
        return 100L;
    }

    public final String d(File file) {
        File fileC = c(file);
        if (fileC.exists()) {
            return kotlin.io.b.readText$default(fileC, null, 1, null);
        }
        return null;
    }

    public final String e(File file) {
        File fileF = f(file);
        if (fileF.exists()) {
            return kotlin.io.b.readText$default(fileF, null, 1, null);
        }
        return null;
    }

    public final File f(File file) {
        return new File(file.getParent(), file.getName() + ".range");
    }

    public final void g(File file) {
        c(file).delete();
    }

    public final void h(File file) {
        f(file).delete();
    }

    public final File c(File file) {
        return new File(file.getParent(), file.getName() + ".etag");
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a
    public boolean b(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return file.exists() && !f(file).exists();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089 A[LOOP:0: B:27:0x0083->B:29:0x0089, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007e -> B:26:0x0081). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.io.File r13, io.ktor.client.statement.HttpResponse r14, jc.c<? super kotlin.m> r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b.c
            if (r0 == 0) goto L13
            r0 = r15
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$c r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b.c) r0
            int r1 = r0.f50116f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50116f = r1
            goto L18
        L13:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$c r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$c
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f50114d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f50116f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r13 = r0.f50113c
            io.ktor.utils.io.ByteReadChannel r13 = (io.ktor.utils.io.ByteReadChannel) r13
            java.lang.Object r14 = r0.f50112b
            java.io.File r14 = (java.io.File) r14
            java.lang.Object r2 = r0.f50111a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b r2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b) r2
            kotlin.ResultKt.throwOnFailure(r15)
            goto L81
        L38:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L40:
            java.lang.Object r13 = r0.f50112b
            java.io.File r13 = (java.io.File) r13
            java.lang.Object r14 = r0.f50111a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L5d
        L4c:
            kotlin.ResultKt.throwOnFailure(r15)
            r0.f50111a = r12
            r0.f50112b = r13
            r0.f50116f = r4
            java.lang.Object r15 = io.ktor.client.statement.HttpResponseKt.bodyAsChannel(r14, r0)
            if (r15 != r1) goto L5c
            return r1
        L5c:
            r14 = r12
        L5d:
            io.ktor.utils.io.ByteReadChannel r15 = (io.ktor.utils.io.ByteReadChannel) r15
            r2 = r14
            r14 = r13
            r13 = r15
        L62:
            boolean r15 = r13.isClosedForRead()
            if (r15 != 0) goto Lb7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.l r15 = r2.f50088a
            int r15 = r15.e()
            long r4 = (long) r15
            r6 = 2
            long r4 = r4 * r6
            r0.f50111a = r2
            r0.f50112b = r14
            r0.f50113c = r13
            r0.f50116f = r3
            java.lang.Object r15 = io.ktor.utils.io.ByteReadChannelOperationsKt.readRemaining(r13, r4, r0)
            if (r15 != r1) goto L81
            return r1
        L81:
            kotlinx.io.Source r15 = (kotlinx.io.Source) r15
        L83:
            boolean r4 = io.ktor.utils.io.core.PacketKt.isEmpty(r15)
            if (r4 != 0) goto L62
            byte[] r4 = io.ktor.utils.io.core.StringsKt.readBytes(r15)
            kotlin.io.b.appendBytes(r14, r4)
            com.moloco.sdk.internal.MolocoLogger r5 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r6 = r2.f50092e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "dst file length: "
            r4.append(r7)
            long r7 = r14.length()
            r4.append(r7)
            java.lang.String r7 = " bytes"
            r4.append(r7)
            java.lang.String r7 = r4.toString()
            r10 = 12
            r11 = 0
            r8 = 0
            r9 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r5, r6, r7, r8, r9, r10, r11)
            goto L83
        Lb7:
            kotlin.m r13 = kotlin.m.f77947a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b.b(java.io.File, io.ktor.client.statement.HttpResponse, jc.c):java.lang.Object");
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a
    public boolean a(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return file.exists() && f(file).exists();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a
    @Nullable
    public Object a(@NotNull String str, @NotNull File file, @NotNull String str2, @Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar, @NotNull jc.c<? super t.a> cVar) {
        return BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new C0643b(str, file, aVar, str2, null), cVar);
    }

    public final t.a a(File file, HttpResponse httpResponse, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar) {
        int value = httpResponse.getStatus().getValue();
        if (400 <= value && value < 500) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f50092e, "Failed to fetch media from url: " + HttpResponseKt.getRequest(httpResponse).getUrl() + ", status: " + httpResponse.getStatus(), null, false, 12, null);
            if (aVar != null) {
                aVar.a(new c.b(t.a.AbstractC0645a.e.f50209a));
            }
            return t.a.AbstractC0645a.e.f50209a;
        }
        if (500 <= value && value < 600) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f50092e, "Failed to fetch media from url: " + HttpResponseKt.getRequest(httpResponse).getUrl() + ", status: " + httpResponse.getStatus(), null, false, 12, null);
            if (aVar != null) {
                aVar.a(new c.b(t.a.AbstractC0645a.h.f50212a));
            }
            return t.a.AbstractC0645a.h.f50212a;
        }
        return new t.a.b(file);
    }

    public final t.a a(File file, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar) {
        g(file);
        h(file);
        if (aVar != null) {
            aVar.a(new c.a(file));
        }
        return new t.a.b(file);
    }

    public final Object a(String str, final long j10, final int i10, final String str2, jc.c<? super HttpResponse> cVar) {
        HttpClient httpClient = this.f50091d;
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        HttpRequestKt.url(aVar, str);
        HttpRequestRetryKt.retry(aVar, new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.g
            @Override // oc.l
            public final Object invoke(Object obj) {
                return b.a(this.f50128a, (HttpRequestRetryConfig) obj);
            }
        });
        HttpRequestKt.headers(aVar, new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i
            @Override // oc.l
            public final Object invoke(Object obj) {
                return b.a(j10, this, i10, str2, (x) obj);
            }
        });
        aVar.setMethod(HttpMethod.f69424b.getGet());
        return new HttpStatement(aVar, httpClient).execute(cVar);
    }

    public static final kotlin.m a(final b bVar, HttpRequestRetryConfig retry) {
        Intrinsics.checkNotNullParameter(retry, "$this$retry");
        retry.setMaxRetries(10);
        HttpRequestRetryConfig.delayMillis$default(retry, false, new oc.p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return Long.valueOf(b.a((g0) obj, ((Integer) obj2).intValue()));
            }
        }, 1, null);
        retry.retryOnException(10, true);
        retry.retryOnServerErrors(10);
        retry.modifyRequest(new oc.p() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return b.a(this.f50127a, (i0) obj, (io.ktor.client.request.a) obj2);
            }
        });
        return kotlin.m.f77947a;
    }

    public static final kotlin.m a(b bVar, i0 modifyRequest, io.ktor.client.request.a it) {
        Intrinsics.checkNotNullParameter(modifyRequest, "$this$modifyRequest");
        Intrinsics.checkNotNullParameter(it, "it");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, bVar.f50092e, "Retry attempt #" + modifyRequest.getRetryCount() + " for " + modifyRequest.getRequest().getUrl(), null, false, 12, null);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m a(long j10, b bVar, int i10, String str, x headers) {
        Intrinsics.checkNotNullParameter(headers, "$this$headers");
        String str2 = "bytes=" + j10 + '-' + Math.min(j10 + ((long) bVar.f50088a.e()), i10);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        String str3 = bVar.f50092e;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Adding ");
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        sb2.append(httpHeaders.getRange());
        sb2.append(" header: ");
        sb2.append(str2);
        MolocoLogger.info$default(molocoLogger, str3, sb2.toString(), null, false, 12, null);
        headers.append(httpHeaders.getRange(), str2);
        if (str != null) {
            MolocoLogger.info$default(molocoLogger, bVar.f50092e, "Adding " + httpHeaders.getIfRange() + " header: " + str, null, false, 12, null);
            headers.append(httpHeaders.getIfRange(), str);
            MolocoLogger.info$default(molocoLogger, bVar.f50092e, "Adding " + httpHeaders.getETag() + " header: " + str, null, false, 12, null);
            headers.append(httpHeaders.getETag(), str);
        }
        return kotlin.m.f77947a;
    }

    public final void a(File file, String str) {
        kotlin.io.b.writeText$default(f(file), str, null, 2, null);
    }

    public final void a(File file, HttpResponse httpResponse) {
        Headers headers = httpResponse.getHeaders();
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        String str = headers.get(httpHeaders.getETag());
        if (str != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, this.f50092e, httpHeaders.getETag() + ": " + str, null, false, 12, null);
            kotlin.io.b.writeText$default(c(file), str, null, 2, null);
            return;
        }
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, this.f50092e, "No " + httpHeaders.getETag() + " in header", null, false, 12, null);
        g(file);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.io.File r18, io.ktor.client.statement.HttpResponse r19, jc.c<? super kotlin.m> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b.a(java.io.File, io.ktor.client.statement.HttpResponse, jc.c):java.lang.Object");
    }
}
