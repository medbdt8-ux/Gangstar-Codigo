package io.bidmachine.util.download;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.download.DownloadManager;
import io.bidmachine.util.download.DownloadManagerImpl;
import io.bidmachine.util.log.EmptyLoggerInstance;
import io.bidmachine.util.log.LoggerInstance;
import io.bidmachine.util.network.NetworkRequest;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class DownloadManagerImpl implements DownloadManager {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f64898k = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f64899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f64900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SdkDispatchers f64901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LoggerInstance f64902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f64903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f64904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f64905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f64906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f64907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Deferred f64908j;

    /* JADX INFO: Access modifiers changed from: private */
    static final class DownloadKey {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f64910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f64911b;

        public DownloadKey(@NotNull String url, @NotNull String outputFilePath) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(outputFilePath, "outputFilePath");
            this.f64910a = url;
            this.f64911b = outputFilePath;
        }

        public static /* synthetic */ DownloadKey copy$default(DownloadKey downloadKey, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = downloadKey.f64910a;
            }
            if ((i10 & 2) != 0) {
                str2 = downloadKey.f64911b;
            }
            return downloadKey.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.f64910a;
        }

        @NotNull
        public final String component2() {
            return this.f64911b;
        }

        @NotNull
        public final DownloadKey copy(@NotNull String url, @NotNull String outputFilePath) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(outputFilePath, "outputFilePath");
            return new DownloadKey(url, outputFilePath);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DownloadKey)) {
                return false;
            }
            DownloadKey downloadKey = (DownloadKey) obj;
            return Intrinsics.areEqual(this.f64910a, downloadKey.f64910a) && Intrinsics.areEqual(this.f64911b, downloadKey.f64911b);
        }

        @NotNull
        public final String getOutputFilePath() {
            return this.f64911b;
        }

        @NotNull
        public final String getUrl() {
            return this.f64910a;
        }

        public int hashCode() {
            return (this.f64910a.hashCode() * 31) + this.f64911b.hashCode();
        }

        @NotNull
        public String toString() {
            return "DownloadKey(url=" + this.f64910a + ", outputFilePath=" + this.f64911b + ')';
        }
    }

    public static final class NetworkContentFetcher implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f64912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final LoggerInstance f64913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f64914c;

        public NetworkContentFetcher(@NotNull Context context, @NotNull File tempDownloadDir, @NotNull LoggerInstance logger) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(tempDownloadDir, "tempDownloadDir");
            Intrinsics.checkNotNullParameter(logger, "logger");
            this.f64912a = tempDownloadDir;
            this.f64913b = logger;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            this.f64914c = applicationContext;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // io.bidmachine.util.download.DownloadManagerImpl.b
        @org.jetbrains.annotations.Nullable
        /* JADX INFO: renamed from: get-WS52aQU, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object mo8043getWS52aQU(@org.jetbrains.annotations.NotNull final java.lang.String r8, @org.jetbrains.annotations.NotNull java.io.File r9, @org.jetbrains.annotations.Nullable kotlin.time.Duration r10, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.Result<io.bidmachine.util.download.DownloadManager.DownloadData>> r11) {
            /*
                Method dump skipped, instruction units count: 202
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl.NetworkContentFetcher.mo8043getWS52aQU(java.lang.String, java.io.File, kotlin.time.Duration, jc.c):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // io.bidmachine.util.download.DownloadManagerImpl.b
        @org.jetbrains.annotations.Nullable
        /* JADX INFO: renamed from: head-2Ivn440, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object mo8044head2Ivn440(@org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.Nullable kotlin.time.Duration r9, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.Result<io.bidmachine.util.download.DownloadManager.CallData>> r10) {
            /*
                r7 = this;
                boolean r0 = r10 instanceof io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$1
                if (r0 == 0) goto L13
                r0 = r10
                io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$1 r0 = (io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$1 r0 = new io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$1
                r0.<init>(r7, r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L39
                if (r2 != r3) goto L31
                java.lang.Object r8 = r0.L$1
                kotlin.time.Duration r8 = (kotlin.time.Duration) r8
                java.lang.Object r8 = r0.L$0
                java.lang.String r8 = (java.lang.String) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto L9a
            L31:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L39:
                kotlin.ResultKt.throwOnFailure(r10)
                r0.L$0 = r8
                r0.L$1 = r9
                r0.label = r3
                kotlinx.coroutines.CancellableContinuationImpl r10 = new kotlinx.coroutines.CancellableContinuationImpl
                jc.c r2 = kotlin.coroutines.intrinsics.a.intercepted(r0)
                r10.<init>(r2, r3)
                r10.initCancellability()
                io.bidmachine.util.download.DownloadManagerImpl$c r2 = new io.bidmachine.util.download.DownloadManagerImpl$c
                io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1 r4 = new oc.p() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1
                    static {
                        /*
                            io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1 r0 = new io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1
                            r0.<init>()
                            
                            // error: 0x0005: SPUT (r0 I:io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1) io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1.l io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1.<clinit>():void");
                    }

                    {
                        /*
                            r1 = this;
                            r0 = 2
                            r1.<init>(r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1.<init>():void");
                    }

                    @Override // oc.p
                    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
                        /*
                            r0 = this;
                            io.bidmachine.util.network.NetworkRequest r1 = (io.bidmachine.util.network.NetworkRequest) r1
                            java.util.Map r2 = (java.util.Map) r2
                            java.lang.Object r1 = r0.m8047invokegIAlus(r1, r2)
                            kotlin.Result r1 = kotlin.Result.m8230boximpl(r1)
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }

                    @org.jetbrains.annotations.NotNull
                    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
                    public final java.lang.Object m8047invokegIAlus(@org.jetbrains.annotations.Nullable io.bidmachine.util.network.NetworkRequest<java.util.Map<java.lang.String, java.util.List<java.lang.String>>> r4, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r5) {
                        /*
                            r3 = this;
                            kotlin.Result$a r0 = kotlin.Result.f77513a
                            io.bidmachine.util.download.DownloadManager$CallData r0 = new io.bidmachine.util.download.DownloadManager$CallData
                            if (r4 == 0) goto L11
                            kotlin.time.Duration r4 = r4.m8049getExecutionTimeFghU774()
                            if (r4 == 0) goto L11
                            long r1 = r4.m8739unboximpl()
                            goto L1a
                        L11:
                            kotlin.time.Duration$Companion r4 = kotlin.time.Duration.f78311b
                            r4 = 0
                            kotlin.time.DurationUnit r1 = kotlin.time.DurationUnit.f78320c
                            long r1 = kotlin.time.DurationKt.toDuration(r4, r1)
                        L1a:
                            if (r5 != 0) goto L20
                            java.util.Map r5 = kotlin.collections.o0.emptyMap()
                        L20:
                            r4 = 0
                            r0.<init>(r1, r5, r4)
                            java.lang.Object r4 = kotlin.Result.m8231constructorimpl(r0)
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1.m8047invokegIAlus(io.bidmachine.util.network.NetworkRequest, java.util.Map):java.lang.Object");
                    }
                }
                io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2 r5 = new oc.p() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2
                    static {
                        /*
                            io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2 r0 = new io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2
                            r0.<init>()
                            
                            // error: 0x0005: SPUT (r0 I:io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2) io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2.l io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2.<clinit>():void");
                    }

                    {
                        /*
                            r1 = this;
                            r0 = 2
                            r1.<init>(r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2.<init>():void");
                    }

                    @Override // oc.p
                    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
                        /*
                            r0 = this;
                            io.bidmachine.util.network.NetworkRequest r1 = (io.bidmachine.util.network.NetworkRequest) r1
                            io.bidmachine.util.network.c r2 = (io.bidmachine.util.network.c) r2
                            java.lang.Object r1 = r0.m8048invokegIAlus(r1, r2)
                            kotlin.Result r1 = kotlin.Result.m8230boximpl(r1)
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }

                    @org.jetbrains.annotations.NotNull
                    /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
                    public final java.lang.Object m8048invokegIAlus(@org.jetbrains.annotations.Nullable io.bidmachine.util.network.NetworkRequest<java.util.Map<java.lang.String, java.util.List<java.lang.String>>> r1, @org.jetbrains.annotations.NotNull io.bidmachine.util.network.c r2) {
                        /*
                            r0 = this;
                            java.lang.String r1 = "networkError"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                            kotlin.Result$a r1 = kotlin.Result.f77513a
                            java.lang.Throwable r1 = r2.getThrowable()
                            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
                            java.lang.Object r1 = kotlin.Result.m8231constructorimpl(r1)
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2.m8048invokegIAlus(io.bidmachine.util.network.NetworkRequest, io.bidmachine.util.network.c):java.lang.Object");
                    }
                }
                r2.<init>(r10, r4, r5)
                io.bidmachine.util.network.NetworkRequest$Builder r4 = new io.bidmachine.util.network.NetworkRequest$Builder
                io.bidmachine.util.network.Method r5 = io.bidmachine.util.network.Method.Head
                r4.<init>(r8, r5)
                io.bidmachine.util.network.b r8 = new io.bidmachine.util.network.b
                r8.<init>()
                io.bidmachine.util.network.NetworkRequest$Builder r8 = r4.setResponseProcessor(r8)
                io.bidmachine.util.network.NetworkRequest$Builder r8 = r8.setListener(r2)
                r4 = 0
                if (r9 == 0) goto L7b
                long r5 = r9.m8739unboximpl()
                long r5 = kotlin.time.Duration.m8709getInWholeMillisecondsimpl(r5)
                java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
                goto L7c
            L7b:
                r9 = r4
            L7c:
                io.bidmachine.util.network.NetworkRequest$Builder r8 = r8.setTimeoutMs(r9)
                io.bidmachine.util.network.NetworkRequest r8 = r8.build()
                r2.setRequest(r8)
                io.bidmachine.util.network.NetworkRequest.send$default(r8, r4, r3, r4)
                java.lang.Object r10 = r10.getResult()
                java.lang.Object r8 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                if (r10 != r8) goto L97
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
            L97:
                if (r10 != r1) goto L9a
                return r1
            L9a:
                kotlin.Result r10 = (kotlin.Result) r10
                java.lang.Object r8 = r10.m8239unboximpl()
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl.NetworkContentFetcher.mo8044head2Ivn440(java.lang.String, kotlin.time.Duration, jc.c):java.lang.Object");
        }
    }

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public interface b {
        @Nullable
        /* JADX INFO: renamed from: get-WS52aQU */
        Object mo8043getWS52aQU(@NotNull String str, @NotNull File file, @Nullable Duration duration, @NotNull jc.c<? super Result<DownloadManager.DownloadData>> cVar);

        @Nullable
        /* JADX INFO: renamed from: head-2Ivn440 */
        Object mo8044head2Ivn440(@NotNull String str, @Nullable Duration duration, @NotNull jc.c<? super Result<DownloadManager.CallData>> cVar);
    }

    private static final class c implements NetworkRequest.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CancellableContinuation f64917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p f64918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p f64919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private NetworkRequest f64920d;

        public c(@NotNull CancellableContinuation continuation, @NotNull p successBuilder, @NotNull p errorBuilder) {
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            Intrinsics.checkNotNullParameter(successBuilder, "successBuilder");
            Intrinsics.checkNotNullParameter(errorBuilder, "errorBuilder");
            this.f64917a = continuation;
            this.f64918b = successBuilder;
            this.f64919c = errorBuilder;
        }

        @Nullable
        public final NetworkRequest<Object> getRequest() {
            return this.f64920d;
        }

        @Override // io.bidmachine.util.network.NetworkRequest.b
        public void onError(@NotNull io.bidmachine.util.network.c networkError) {
            Intrinsics.checkNotNullParameter(networkError, "networkError");
            if (this.f64917a.isActive()) {
                CancellableContinuation cancellableContinuation = this.f64917a;
                Result.a aVar = Result.f77513a;
                cancellableContinuation.resumeWith(Result.m8231constructorimpl(this.f64919c.invoke(this.f64920d, networkError)));
            }
        }

        @Override // io.bidmachine.util.network.NetworkRequest.b
        public void onSuccess(@Nullable Object obj) {
            if (this.f64917a.isActive()) {
                CancellableContinuation cancellableContinuation = this.f64917a;
                Result.a aVar = Result.f77513a;
                cancellableContinuation.resumeWith(Result.m8231constructorimpl(this.f64918b.invoke(this.f64920d, obj)));
            }
        }

        public final void setRequest(@Nullable NetworkRequest<Object> networkRequest) {
            this.f64920d = networkRequest;
        }
    }

    public DownloadManagerImpl(@NotNull Context context, @NotNull File tempDir, @NotNull q contentFetcherBuilder, @NotNull SdkDispatchers dispatchers, @NotNull LoggerInstance logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tempDir, "tempDir");
        Intrinsics.checkNotNullParameter(contentFetcherBuilder, "contentFetcherBuilder");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f64899a = tempDir;
        this.f64900b = contentFetcherBuilder;
        this.f64901c = dispatchers;
        this.f64902d = logger;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f64903e = applicationContext;
        this.f64904f = g.lazy(new oc.a() { // from class: io.bidmachine.util.download.DownloadManagerImpl$scope$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final s invoke() {
                return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(this.this$0.f64901c.getIo()));
            }
        });
        this.f64905g = g.lazy(new oc.a() { // from class: io.bidmachine.util.download.DownloadManagerImpl$contentFetcher$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final DownloadManagerImpl.b invoke() {
                return (DownloadManagerImpl.b) this.this$0.f64900b.invoke(this.this$0.f64903e, this.this$0.f64899a, this.this$0.f64902d);
            }
        });
        this.f64906h = new Object();
        this.f64907i = new LinkedHashMap();
        this.f64908j = a();
    }

    private final Deferred a() {
        return BuildersKt__Builders_commonKt.async$default(d(), this.f64901c.getIo(), null, new DownloadManagerImpl$cleanupNotCompletedDownloads$1(this, null), 2, null);
    }

    private final DownloadKey b(String str, File file) {
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "outputFile.path");
        return new DownloadKey(str, path);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b c() {
        return (b) this.f64905g.getValue();
    }

    private final s d() {
        return (s) this.f64904f.getValue();
    }

    private final Deferred e(DownloadKey downloadKey, String str, File file, Duration duration) {
        return BuildersKt__Builders_commonKt.async$default(d(), null, null, new DownloadManagerImpl$runDownload$1(this, str, file, duration, downloadKey, null), 3, null);
    }

    @Override // io.bidmachine.util.download.DownloadManager
    @NotNull
    /* JADX INFO: renamed from: download-moChb0s */
    public DownloadManager.DownloadTask mo8033downloadmoChb0s(@NotNull final String url, @NotNull File outputFile, @Nullable Duration duration) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        synchronized (this.f64906h) {
            DownloadKey downloadKeyB = b(url, outputFile);
            DownloadManager.DownloadTask downloadTask = (DownloadManager.DownloadTask) this.f64907i.get(downloadKeyB);
            if (downloadTask != null) {
                this.f64902d.d("DownloadManager", new oc.a() { // from class: io.bidmachine.util.download.DownloadManagerImpl$download$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // oc.a
                    @NotNull
                    public final String invoke() {
                        return "Active download detected: " + url;
                    }
                });
                return downloadTask;
            }
            DownloadManager.DownloadTask downloadTask2 = new DownloadManager.DownloadTask(url, e(downloadKeyB, url, outputFile, duration));
            this.f64907i.put(downloadKeyB, downloadTask2);
            return downloadTask2;
        }
    }

    @VisibleForTesting
    @Nullable
    public final Object ensureCleanupCompleted$bidmachine_android_sdk_ca_3_5_0(@NotNull jc.c<? super m> cVar) {
        Object objAwait = this.f64908j.await(cVar);
        return objAwait == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objAwait : m.f77947a;
    }

    @Override // io.bidmachine.util.download.DownloadManager
    @Nullable
    public DownloadManager.DownloadTask getActiveDownloadTask(@NotNull String url, @NotNull File outputFile) {
        DownloadManager.DownloadTask downloadTask;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        synchronized (this.f64906h) {
            downloadTask = (DownloadManager.DownloadTask) this.f64907i.get(b(url, outputFile));
        }
        return downloadTask;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.util.download.DownloadManager
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: getHeadCallData-2Ivn440 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo8034getHeadCallData2Ivn440(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.Nullable kotlin.time.Duration r7, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.Result<io.bidmachine.util.download.DownloadManager.CallData>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.bidmachine.util.download.DownloadManagerImpl$getHeadCallData$1
            if (r0 == 0) goto L13
            r0 = r8
            io.bidmachine.util.download.DownloadManagerImpl$getHeadCallData$1 r0 = (io.bidmachine.util.download.DownloadManagerImpl$getHeadCallData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.bidmachine.util.download.DownloadManagerImpl$getHeadCallData$1 r0 = new io.bidmachine.util.download.DownloadManagerImpl$getHeadCallData$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            io.bidmachine.util.SdkDispatchers r8 = r5.f64901c
            kotlinx.coroutines.CoroutineDispatcher r8 = r8.getIo()
            io.bidmachine.util.download.DownloadManagerImpl$getHeadCallData$2 r2 = new io.bidmachine.util.download.DownloadManagerImpl$getHeadCallData$2
            r4 = 0
            r2.<init>(r5, r6, r7, r4)
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r6 = r8.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.download.DownloadManagerImpl.mo8034getHeadCallData2Ivn440(java.lang.String, kotlin.time.Duration, jc.c):java.lang.Object");
    }

    public /* synthetic */ DownloadManagerImpl(Context context, File file, q qVar, SdkDispatchers sdkDispatchers, LoggerInstance loggerInstance, int i10, l lVar) {
        this(context, file, (i10 & 4) != 0 ? new q() { // from class: io.bidmachine.util.download.DownloadManagerImpl.1
            @Override // oc.q
            @NotNull
            public final NetworkContentFetcher invoke(@NotNull Context context2, @NotNull File tempDownloadDir, @NotNull LoggerInstance logger) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(tempDownloadDir, "tempDownloadDir");
                Intrinsics.checkNotNullParameter(logger, "logger");
                return new NetworkContentFetcher(context2, tempDownloadDir, logger);
            }
        } : qVar, (i10 & 8) != 0 ? SdkDispatchers.f64802g.getDefault() : sdkDispatchers, (i10 & 16) != 0 ? EmptyLoggerInstance.f64943a.getINSTANCE() : loggerInstance);
    }
}
