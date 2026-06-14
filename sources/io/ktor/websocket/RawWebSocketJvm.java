package io.ktor.websocket;

import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.pool.ObjectPool;
import io.ktor.websocket.WebSocketSession;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RawWebSocketJvm implements WebSocketSession {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f70185i = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(RawWebSocketJvm.class, "maxFrameSize", "getMaxFrameSize()J", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(RawWebSocketJvm.class, "masking", "getMasking()Z", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompletableJob f70186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Channel f70187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoroutineContext f70188c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.properties.e f70189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final kotlin.properties.e f70190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final WebSocketWriter f70191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final WebSocketReader f70192h;

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketJvm$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.websocket.RawWebSocketJvm$1", f = "RawWebSocketJvm.kt", i = {}, l = {TokenParametersOuterClass$TokenParameters.COPPAAPPLIES_FIELD_NUMBER, 71}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements oc.p {
        Object L$0;
        int label;

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return RawWebSocketJvm.this.new AnonymousClass1(cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x004e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x005a A[Catch: all -> 0x0018, CancellationException -> 0x001a, ProtocolViolationException -> 0x001d, FrameTooBigException -> 0x0020, TRY_LEAVE, TryCatch #3 {all -> 0x0018, blocks: (B:7:0x0013, B:24:0x0044, B:28:0x0052, B:30:0x005a, B:20:0x002f, B:23:0x0036), top: B:45:0x0009, outer: #1 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x006e -> B:8:0x0016). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketJvm.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public static final class a extends kotlin.properties.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RawWebSocketJvm f70193b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, RawWebSocketJvm rawWebSocketJvm) {
            super(obj);
            this.f70193b = rawWebSocketJvm;
        }

        @Override // kotlin.properties.c
        protected void afterChange(KProperty property, Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            long jLongValue = ((Number) obj2).longValue();
            ((Number) obj).longValue();
            this.f70193b.getReader$ktor_websockets().setMaxFrameSize(jLongValue);
        }
    }

    public static final class b extends kotlin.properties.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RawWebSocketJvm f70194b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, RawWebSocketJvm rawWebSocketJvm) {
            super(obj);
            this.f70194b = rawWebSocketJvm;
        }

        @Override // kotlin.properties.c
        protected void afterChange(KProperty property, Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            ((Boolean) obj).booleanValue();
            this.f70194b.getWriter$ktor_websockets().setMasking(zBooleanValue);
        }
    }

    public RawWebSocketJvm(@NotNull ByteReadChannel input, @NotNull ByteWriteChannel output, long j10, boolean z10, @NotNull CoroutineContext coroutineContext, @NotNull ObjectPool pool) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(pool, "pool");
        CompletableJob completableJobJob = JobKt.Job((Job) coroutineContext.get(Job.Q8));
        this.f70186a = completableJobJob;
        this.f70187b = ChannelKt.Channel$default(0, null, null, 6, null);
        this.f70188c = coroutineContext.plus(completableJobJob).plus(new CoroutineName("raw-ws"));
        kotlin.properties.a aVar = kotlin.properties.a.f77955a;
        this.f70189e = new a(Long.valueOf(j10), this);
        this.f70190f = new b(Boolean.valueOf(z10), this);
        this.f70191g = new WebSocketWriter(output, getCoroutineContext(), z10, pool);
        this.f70192h = new WebSocketReader(input, getCoroutineContext(), j10, pool);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
        completableJobJob.complete();
    }

    @Override // io.ktor.websocket.WebSocketSession
    @Nullable
    public Object flush(@NotNull jc.c<? super kotlin.m> cVar) {
        Object objFlush = this.f70191g.flush(cVar);
        return objFlush == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objFlush : kotlin.m.f77947a;
    }

    @Override // io.ktor.websocket.WebSocketSession, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f70188c;
    }

    @Override // io.ktor.websocket.WebSocketSession
    @NotNull
    public List<k> getExtensions() {
        return b0.emptyList();
    }

    @Override // io.ktor.websocket.WebSocketSession
    @NotNull
    public ReceiveChannel getIncoming() {
        return this.f70187b;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public boolean getMasking() {
        return ((Boolean) this.f70190f.getValue(this, f70185i[1])).booleanValue();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return ((Number) this.f70189e.getValue(this, f70185i[0])).longValue();
    }

    @Override // io.ktor.websocket.WebSocketSession
    @NotNull
    public SendChannel getOutgoing() {
        return this.f70191g.getOutgoing();
    }

    @NotNull
    public final WebSocketReader getReader$ktor_websockets() {
        return this.f70192h;
    }

    @NotNull
    public final WebSocketWriter getWriter$ktor_websockets() {
        return this.f70191g;
    }

    @Override // io.ktor.websocket.WebSocketSession
    @Nullable
    public Object send(@NotNull Frame frame, @NotNull jc.c<? super kotlin.m> cVar) {
        return WebSocketSession.DefaultImpls.send(this, frame, cVar);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z10) {
        this.f70190f.setValue(this, f70185i[1], Boolean.valueOf(z10));
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j10) {
        this.f70189e.setValue(this, f70185i[0], Long.valueOf(j10));
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void terminate() {
        SendChannel.DefaultImpls.close$default(getOutgoing(), null, 1, null);
        this.f70186a.complete();
    }

    public /* synthetic */ RawWebSocketJvm(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j10, boolean z10, CoroutineContext coroutineContext, ObjectPool objectPool, int i10, kotlin.jvm.internal.l lVar) {
        this(byteReadChannel, byteWriteChannel, (i10 & 4) != 0 ? 2147483647L : j10, (i10 & 8) != 0 ? false : z10, coroutineContext, (i10 & 32) != 0 ? ByteBufferPoolKt.getKtorDefaultPool() : objectPool);
    }
}
