package io.ktor.websocket;

import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.pool.ObjectPool;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSocketWriter implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteWriteChannel f70228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f70229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f70230c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ObjectPool f70231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Channel f70232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f70233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Job f70234h;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CompletableJob f70235a;

        public a(@Nullable Job job) {
            this.f70235a = JobKt.Job(job);
        }

        @Nullable
        public final Object await(@NotNull jc.c<? super kotlin.m> cVar) {
            Object objJoin = this.f70235a.join(cVar);
            return objJoin == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objJoin : kotlin.m.f77947a;
        }

        public final boolean complete() {
            return this.f70235a.complete();
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.WebSocketWriter$flush$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.websocket.WebSocketWriter", f = "WebSocketWriter.kt", i = {0}, l = {163, 166, 171}, m = "flush", n = {"it"}, s = {"L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketWriter.this.flush(this);
        }
    }

    public WebSocketWriter(@NotNull ByteWriteChannel writeChannel, @NotNull CoroutineContext coroutineContext, boolean z10, @NotNull ObjectPool pool) {
        Intrinsics.checkNotNullParameter(writeChannel, "writeChannel");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(pool, "pool");
        this.f70228a = writeChannel;
        this.f70229b = coroutineContext;
        this.f70230c = z10;
        this.f70231e = pool;
        this.f70232f = ChannelKt.Channel$default(8, null, null, 6, null);
        this.f70233g = new d();
        this.f70234h = BuildersKt.launch(this, new CoroutineName("ws-writer"), CoroutineStart.f78397c, new WebSocketWriter$writeLoopJob$1(this, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        throw new java.lang.IllegalArgumentException("unknown message " + r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a() {
        /*
            r4 = this;
            kotlinx.coroutines.channels.Channel r0 = r4.f70232f
            r1 = 0
            r2 = 1
            kotlinx.coroutines.channels.SendChannel.DefaultImpls.close$default(r0, r1, r2, r1)
        L7:
            kotlinx.coroutines.channels.Channel r0 = r4.f70232f     // Catch: java.util.concurrent.CancellationException -> L4b
            java.lang.Object r0 = r0.mo8816tryReceivePtdJZtk()     // Catch: java.util.concurrent.CancellationException -> L4b
            java.lang.Object r0 = kotlinx.coroutines.channels.ChannelResult.m8829getOrNullimpl(r0)     // Catch: java.util.concurrent.CancellationException -> L4b
            if (r0 != 0) goto L14
            goto L4b
        L14:
            boolean r1 = r0 instanceof io.ktor.websocket.Frame.b     // Catch: java.util.concurrent.CancellationException -> L4b
            if (r1 != 0) goto L7
            boolean r1 = r0 instanceof io.ktor.websocket.Frame.d     // Catch: java.util.concurrent.CancellationException -> L4b
            if (r1 != 0) goto L7
            boolean r1 = r0 instanceof io.ktor.websocket.Frame.e     // Catch: java.util.concurrent.CancellationException -> L4b
            if (r1 == 0) goto L21
            goto L7
        L21:
            boolean r1 = r0 instanceof io.ktor.websocket.WebSocketWriter.a     // Catch: java.util.concurrent.CancellationException -> L4b
            if (r1 == 0) goto L2b
            io.ktor.websocket.WebSocketWriter$a r0 = (io.ktor.websocket.WebSocketWriter.a) r0     // Catch: java.util.concurrent.CancellationException -> L4b
            r0.complete()     // Catch: java.util.concurrent.CancellationException -> L4b
            goto L7
        L2b:
            boolean r1 = r0 instanceof io.ktor.websocket.Frame.f     // Catch: java.util.concurrent.CancellationException -> L4b
            if (r1 != 0) goto L7
            boolean r1 = r0 instanceof io.ktor.websocket.Frame.a     // Catch: java.util.concurrent.CancellationException -> L4b
            if (r1 == 0) goto L34
            goto L7
        L34:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.util.concurrent.CancellationException -> L4b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.util.concurrent.CancellationException -> L4b
            r2.<init>()     // Catch: java.util.concurrent.CancellationException -> L4b
            java.lang.String r3 = "unknown message "
            r2.append(r3)     // Catch: java.util.concurrent.CancellationException -> L4b
            r2.append(r0)     // Catch: java.util.concurrent.CancellationException -> L4b
            java.lang.String r0 = r2.toString()     // Catch: java.util.concurrent.CancellationException -> L4b
            r1.<init>(r0)     // Catch: java.util.concurrent.CancellationException -> L4b
            throw r1     // Catch: java.util.concurrent.CancellationException -> L4b
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketWriter.a():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:74:0x015a, B:75:0x015c], limit reached: 89 */
    /* JADX WARN: Path cross not found for [B:75:0x015c, B:74:0x015a], limit reached: 89 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v17, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [int] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x012e -> B:72:0x0154). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0134 -> B:72:0x0154). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x013a -> B:72:0x0154). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x014c -> B:71:0x014f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:20:0x0074
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(io.ktor.websocket.Frame r9, java.nio.ByteBuffer r10, jc.c r11) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketWriter.b(io.ktor.websocket.Frame, java.nio.ByteBuffer, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088 A[Catch: all -> 0x00ac, ChannelWriteException -> 0x00af, TryCatch #5 {ChannelWriteException -> 0x00af, all -> 0x00ac, blocks: (B:38:0x00a0, B:31:0x0080, B:33:0x0088, B:35:0x0090, B:46:0x00b2, B:48:0x00b6, B:49:0x00c0, B:50:0x00d6), top: B:73:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x009d -> B:73:0x00a0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00b6 -> B:41:0x00a9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.nio.ByteBuffer r8, jc.c r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketWriter.c(java.nio.ByteBuffer, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, io.ktor.websocket.WebSocketWriter$a] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object flush(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof io.ktor.websocket.WebSocketWriter.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.websocket.WebSocketWriter$flush$1 r0 = (io.ktor.websocket.WebSocketWriter.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.websocket.WebSocketWriter$flush$1 r0 = new io.ktor.websocket.WebSocketWriter$flush$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4e
            if (r2 == r5) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r9)
            goto L98
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L38:
            java.lang.Object r2 = r0.L$0
            io.ktor.websocket.WebSocketWriter$a r2 = (io.ktor.websocket.WebSocketWriter.a) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8a
        L40:
            java.lang.Object r2 = r0.L$1
            io.ktor.websocket.WebSocketWriter$a r2 = (io.ktor.websocket.WebSocketWriter.a) r2
            java.lang.Object r5 = r0.L$0
            io.ktor.websocket.WebSocketWriter$a r5 = (io.ktor.websocket.WebSocketWriter.a) r5
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L77
            goto L8b
        L4c:
            r9 = move-exception
            goto L73
        L4e:
            kotlin.ResultKt.throwOnFailure(r9)
            io.ktor.websocket.WebSocketWriter$a r2 = new io.ktor.websocket.WebSocketWriter$a
            kotlin.coroutines.CoroutineContext r9 = r8.getCoroutineContext()
            kotlinx.coroutines.Job$a r7 = kotlinx.coroutines.Job.Q8
            kotlin.coroutines.CoroutineContext$Element r9 = r9.get(r7)
            kotlinx.coroutines.Job r9 = (kotlinx.coroutines.Job) r9
            r2.<init>(r9)
            kotlinx.coroutines.channels.Channel r9 = r8.f70232f     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L71
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L71
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L71
            r0.label = r5     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L71
            java.lang.Object r9 = r9.send(r2, r0)     // Catch: java.lang.Throwable -> L4c kotlinx.coroutines.channels.ClosedSendChannelException -> L71
            if (r9 != r1) goto L8a
            return r1
        L71:
            r5 = r2
            goto L77
        L73:
            r2.complete()
            throw r9
        L77:
            r2.complete()
            kotlinx.coroutines.Job r9 = r8.f70234h
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r9 = r9.join(r0)
            if (r9 != r1) goto L89
            return r1
        L89:
            r2 = r5
        L8a:
            r5 = r2
        L8b:
            r0.L$0 = r6
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r9 = r5.await(r0)
            if (r9 != r1) goto L98
            return r1
        L98:
            kotlin.m r9 = kotlin.m.f77947a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketWriter.flush(jc.c):java.lang.Object");
    }

    @Override // kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f70229b;
    }

    public final boolean getMasking() {
        return this.f70230c;
    }

    @NotNull
    public final SendChannel getOutgoing() {
        return this.f70232f;
    }

    @NotNull
    public final ObjectPool getPool() {
        return this.f70231e;
    }

    @Nullable
    public final Object send(@NotNull Frame frame, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objSend = this.f70232f.send(frame, cVar);
        return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
    }

    public final void setMasking(boolean z10) {
        this.f70230c = z10;
    }

    public /* synthetic */ WebSocketWriter(ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, boolean z10, ObjectPool objectPool, int i10, kotlin.jvm.internal.l lVar) {
        this(byteWriteChannel, coroutineContext, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? ByteBufferPoolKt.getKtorDefaultPool() : objectPool);
    }
}
