package io.ktor.network.selector;

import java.io.Closeable;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelector;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ActorSelectorManager extends SelectorManagerSupport implements Closeable, s {
    private volatile boolean closed;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicLong f69669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ContinuationHolder f69670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f69671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CoroutineContext f69672h;
    private volatile boolean inSelect;

    @Nullable
    private volatile Selector selectorRef;

    /* JADX INFO: renamed from: io.ktor.network.selector.ActorSelectorManager$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.network.selector.ActorSelectorManager$1", f = "ActorSelectorManager.kt", i = {0}, l = {44}, m = "invokeSuspend", n = {"currentSelector"}, s = {"L$2"})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return ActorSelectorManager.this.new AnonymousClass1(cVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v12, types: [java.nio.channels.spi.AbstractSelector] */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v15 */
        /* JADX WARN: Type inference failed for: r0v16 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6, types: [java.nio.channels.Selector] */
        /* JADX WARN: Type inference failed for: r0v7, types: [java.nio.channels.Selector] */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v2, types: [io.ktor.network.selector.ActorSelectorManager, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v3, types: [io.ktor.network.selector.ActorSelectorManager, io.ktor.network.selector.SelectorManagerSupport] */
        /* JADX WARN: Type inference failed for: r1v4, types: [io.ktor.network.selector.ActorSelectorManager, io.ktor.network.selector.SelectorManagerSupport] */
        /* JADX WARN: Type inference failed for: r1v5, types: [io.ktor.network.selector.ActorSelectorManager] */
        /* JADX WARN: Type inference failed for: r1v7, types: [io.ktor.network.selector.ActorSelectorManager] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            ?? r12;
            Closeable closeable;
            Throwable th;
            ?? r02;
            Closeable closeable2;
            Closeable closeable3;
            ?? r13;
            ?? r03;
            ?? r14;
            ?? r04;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AbstractSelector abstractSelectorOpenSelector = ActorSelectorManager.this.getProvider().openSelector();
                    if (abstractSelectorOpenSelector == null) {
                        throw new IllegalStateException("openSelector() = null");
                    }
                    ActorSelectorManager.this.selectorRef = abstractSelectorOpenSelector;
                    r12 = ActorSelectorManager.this;
                    try {
                        a aVar = ((ActorSelectorManager) r12).f69671g;
                        this.L$0 = abstractSelectorOpenSelector;
                        this.L$1 = r12;
                        this.L$2 = abstractSelectorOpenSelector;
                        this.label = 1;
                        if (r12.o(aVar, abstractSelectorOpenSelector, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        AbstractSelector abstractSelector = abstractSelectorOpenSelector;
                        closeable2 = abstractSelector;
                        r04 = abstractSelector;
                        r14 = r12;
                        ((ActorSelectorManager) r14).closed = true;
                        ((ActorSelectorManager) r14).f69671g.close();
                        ((ActorSelectorManager) r14).selectorRef = null;
                        r03 = r04;
                        r13 = r14;
                        closeable3 = closeable2;
                    } catch (Throwable th2) {
                        closeable = abstractSelectorOpenSelector;
                        th = th2;
                        r02 = closeable;
                        ((ActorSelectorManager) r12).closed = true;
                        ((ActorSelectorManager) r12).f69671g.close();
                        r12.c(r02, th);
                        ((ActorSelectorManager) r12).closed = true;
                        ((ActorSelectorManager) r12).f69671g.close();
                        ((ActorSelectorManager) r12).selectorRef = null;
                        r03 = r02;
                        r13 = r12;
                        closeable3 = closeable;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r02 = (AbstractSelector) this.L$2;
                    r12 = (ActorSelectorManager) this.L$1;
                    closeable = (Closeable) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        r04 = r02;
                        r14 = r12;
                        closeable2 = closeable;
                        ((ActorSelectorManager) r14).closed = true;
                        ((ActorSelectorManager) r14).f69671g.close();
                        ((ActorSelectorManager) r14).selectorRef = null;
                        r03 = r04;
                        r13 = r14;
                        closeable3 = closeable2;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            ((ActorSelectorManager) r12).closed = true;
                            ((ActorSelectorManager) r12).f69671g.close();
                            r12.c(r02, th);
                            ((ActorSelectorManager) r12).closed = true;
                            ((ActorSelectorManager) r12).f69671g.close();
                            ((ActorSelectorManager) r12).selectorRef = null;
                            r03 = r02;
                            r13 = r12;
                            closeable3 = closeable;
                        } catch (Throwable th4) {
                            ((ActorSelectorManager) r12).closed = true;
                            ((ActorSelectorManager) r12).f69671g.close();
                            ((ActorSelectorManager) r12).selectorRef = null;
                            r12.c(r02, null);
                            throw th4;
                        }
                    }
                }
                r13.c(r03, null);
                while (true) {
                    b bVar = (b) ((ActorSelectorManager) r13).f69671g.removeFirstOrNull();
                    if (bVar == null) {
                        m mVar = m.f77947a;
                        CloseableKt.closeFinally(closeable3, null);
                        return m.f77947a;
                    }
                    r13.b(bVar, new ClosedSendChannelException("Failed to apply interest: selector closed"));
                }
            } finally {
            }
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    private static final class ContinuationHolder<R, C extends jc.c<? super R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicReference f69673a = new AtomicReference(null);

        public final boolean resume(R r10) {
            jc.c cVar = (jc.c) this.f69673a.getAndSet(null);
            if (cVar == null) {
                return false;
            }
            cVar.resumeWith(Result.m8231constructorimpl(r10));
            return true;
        }

        @Nullable
        public final Object suspendIf(@NotNull C continuation, @NotNull oc.a condition) {
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            Intrinsics.checkNotNullParameter(condition, "condition");
            if (!((Boolean) condition.invoke()).booleanValue()) {
                return null;
            }
            if (!androidx.compose.animation.core.a.a(this.f69673a, null, continuation)) {
                throw new IllegalStateException("Continuation is already set");
            }
            if (((Boolean) condition.invoke()).booleanValue() || !androidx.compose.animation.core.a.a(this.f69673a, continuation, null)) {
                return kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            }
            return null;
        }
    }

    public ActorSelectorManager(@NotNull CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f69669e = new AtomicLong();
        this.f69670f = new ContinuationHolder();
        this.f69671g = new a();
        this.f69672h = context.plus(new CoroutineName("selector"));
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008a -> B:19:0x0068). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a4 -> B:19:0x0068). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00b2 -> B:19:0x0068). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00e5 -> B:44:0x00e8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(io.ktor.network.selector.a r10, java.nio.channels.Selector r11, jc.c r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.selector.ActorSelectorManager.o(io.ktor.network.selector.a, java.nio.channels.Selector, jc.c):java.lang.Object");
    }

    private final void p(a aVar, Selector selector) {
        while (true) {
            b bVar = (b) aVar.removeFirstOrNull();
            if (bVar == null) {
                return;
            } else {
                a(selector, bVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object q(a aVar, jc.c cVar) {
        b bVar = (b) aVar.removeFirstOrNull();
        return bVar == null ? r(aVar, cVar) : bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(io.ktor.network.selector.a r6, jc.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.network.selector.ActorSelectorManager$receiveOrNullSuspend$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.network.selector.ActorSelectorManager$receiveOrNullSuspend$1 r0 = (io.ktor.network.selector.ActorSelectorManager$receiveOrNullSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.network.selector.ActorSelectorManager$receiveOrNullSuspend$1 r0 = new io.ktor.network.selector.ActorSelectorManager$receiveOrNullSuspend$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            java.lang.Object r6 = r0.L$0
            io.ktor.network.selector.a r6 = (io.ktor.network.selector.a) r6
            goto L32
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
        L35:
            java.lang.Object r7 = r6.removeFirstOrNull()
            io.ktor.network.selector.b r7 = (io.ktor.network.selector.b) r7
            if (r7 == 0) goto L3e
            return r7
        L3e:
            boolean r7 = r5.closed
            r2 = 0
            if (r7 == 0) goto L44
            return r2
        L44:
            r0.L$0 = r6
            r0.label = r3
            io.ktor.network.selector.ActorSelectorManager$ContinuationHolder r7 = r5.f69670f
            boolean r4 = r6.isEmpty()
            if (r4 == 0) goto L81
            boolean r4 = r5.closed
            if (r4 != 0) goto L81
            java.util.concurrent.atomic.AtomicReference r4 = io.ktor.network.selector.ActorSelectorManager.ContinuationHolder.access$getRef$p(r7)
            boolean r4 = androidx.compose.animation.core.a.a(r4, r2, r0)
            if (r4 == 0) goto L79
            boolean r4 = r6.isEmpty()
            if (r4 == 0) goto L69
            boolean r4 = r5.closed
            if (r4 != 0) goto L69
            goto L74
        L69:
            java.util.concurrent.atomic.AtomicReference r7 = io.ktor.network.selector.ActorSelectorManager.ContinuationHolder.access$getRef$p(r7)
            boolean r7 = androidx.compose.animation.core.a.a(r7, r0, r2)
            if (r7 == 0) goto L74
            goto L81
        L74:
            java.lang.Object r2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            goto L81
        L79:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Continuation is already set"
            r6.<init>(r7)
            throw r6
        L81:
            if (r2 != 0) goto L85
            kotlin.m r2 = kotlin.m.f77947a
        L85:
            java.lang.Object r7 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            if (r2 != r7) goto L8e
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L8e:
            if (r2 != r1) goto L35
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.selector.ActorSelectorManager.r(io.ktor.network.selector.a, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.nio.channels.Selector r5, jc.c r6) throws java.io.IOException {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.network.selector.ActorSelectorManager$select$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.network.selector.ActorSelectorManager$select$1 r0 = (io.ktor.network.selector.ActorSelectorManager$select$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.network.selector.ActorSelectorManager$select$1 r0 = new io.ktor.network.selector.ActorSelectorManager$select$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.nio.channels.Selector r5 = (java.nio.channels.Selector) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r4.inSelect = r3
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.YieldKt.yield(r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            java.util.concurrent.atomic.AtomicLong r6 = r4.f69669e
            long r0 = r6.get()
            r2 = 0
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r0 = 0
            if (r6 != 0) goto L5b
            r1 = 500(0x1f4, double:2.47E-321)
            int r5 = r5.select(r1)
            r4.inSelect = r0
            goto L66
        L5b:
            r4.inSelect = r0
            java.util.concurrent.atomic.AtomicLong r6 = r4.f69669e
            r6.set(r2)
            int r5 = r5.selectNow()
        L66:
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.selector.ActorSelectorManager.s(java.nio.channels.Selector, jc.c):java.lang.Object");
    }

    private final void t() {
        Selector selector;
        if (this.f69669e.incrementAndGet() == 1 && this.inSelect && (selector = this.selectorRef) != null) {
            selector.wakeup();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
        this.f69671g.close();
        if (this.f69670f.resume(m.f77947a)) {
            return;
        }
        t();
    }

    @Override // io.ktor.network.selector.SelectorManagerSupport, io.ktor.network.selector.d, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f69672h;
    }

    @Override // io.ktor.network.selector.SelectorManagerSupport
    protected void l(b selectable) {
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        try {
            if (this.f69671g.addLast(selectable)) {
                this.f69670f.resume(m.f77947a);
                t();
            } else {
                if (!selectable.getChannel().isOpen()) {
                    throw new ClosedChannelException();
                }
                throw new ClosedSelectorException();
            }
        } catch (Throwable th) {
            b(selectable, th);
        }
    }

    @Override // io.ktor.network.selector.SelectorManagerSupport, io.ktor.network.selector.d
    public void notifyClosed(@NotNull b selectable) {
        SelectionKey selectionKeyKeyFor;
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        b(selectable, new ClosedChannelException());
        Selector selector = this.selectorRef;
        if (selector == null || (selectionKeyKeyFor = selectable.getChannel().keyFor(selector)) == null) {
            return;
        }
        selectionKeyKeyFor.cancel();
        t();
    }
}
