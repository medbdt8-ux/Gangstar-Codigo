package io.ktor.utils.io;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteChannel implements ByteReadChannel, a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f69995g = AtomicReferenceFieldUpdater.newUpdater(ByteChannel.class, Object.class, "suspensionSlot");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f69996h = AtomicReferenceFieldUpdater.newUpdater(ByteChannel.class, Object.class, "_closedCause");

    @NotNull
    volatile /* synthetic */ Object _closedCause;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f69997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Buffer f69998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f69999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Buffer f70000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Buffer f70001f;
    private volatile int flushBufferSize;

    @NotNull
    volatile /* synthetic */ Object suspensionSlot;

    private interface Slot {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Companion f70002a = Companion.f70004a;

        public static final class Closed implements Slot {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Throwable f70003b;

            public Closed(@Nullable Throwable th) {
                this.f70003b = th;
            }

            public static /* synthetic */ Closed copy$default(Closed closed, Throwable th, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    th = closed.f70003b;
                }
                return closed.copy(th);
            }

            @Nullable
            public final Throwable component1() {
                return this.f70003b;
            }

            @NotNull
            public final Closed copy(@Nullable Throwable th) {
                return new Closed(th);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Closed) && Intrinsics.areEqual(this.f70003b, ((Closed) obj).f70003b);
            }

            @Nullable
            public final Throwable getCause() {
                return this.f70003b;
            }

            public int hashCode() {
                Throwable th = this.f70003b;
                if (th == null) {
                    return 0;
                }
                return th.hashCode();
            }

            @NotNull
            public String toString() {
                return "Closed(cause=" + this.f70003b + ')';
            }
        }

        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f70004a = new Companion();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final Closed f70005b = new Closed(null);

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static final Object f70006c;

            static {
                Result.a aVar = Result.f77513a;
                f70006c = Result.m8231constructorimpl(m.f77947a);
            }

            private Companion() {
            }

            public static /* synthetic */ void getCLOSED$annotations() {
            }

            /* JADX INFO: renamed from: getRESUME-d1pmJ48$annotations, reason: not valid java name */
            public static /* synthetic */ void m8147getRESUMEd1pmJ48$annotations() {
            }

            @NotNull
            public final Closed getCLOSED() {
                return f70005b;
            }

            @NotNull
            /* JADX INFO: renamed from: getRESUME-d1pmJ48, reason: not valid java name */
            public final Object m8148getRESUMEd1pmJ48() {
                return f70006c;
            }
        }

        public interface Task extends Slot {

            public static final class DefaultImpls {
                public static void resume(@NotNull Task task) {
                    task.getContinuation().resumeWith(Slot.f70002a.m8148getRESUMEd1pmJ48());
                }

                public static /* synthetic */ void resume$default(Task task, Throwable th, int i10, Object obj) {
                    if (obj != null) {
                        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resume");
                    }
                    if ((i10 & 1) != 0) {
                        th = null;
                    }
                    task.resume(th);
                }

                public static void resume(@NotNull Task task, @Nullable Throwable th) {
                    Object objM8148getRESUMEd1pmJ48;
                    jc.c<m> continuation = task.getContinuation();
                    if (th != null) {
                        Result.a aVar = Result.f77513a;
                        objM8148getRESUMEd1pmJ48 = Result.m8231constructorimpl(ResultKt.createFailure(th));
                    } else {
                        objM8148getRESUMEd1pmJ48 = Slot.f70002a.m8148getRESUMEd1pmJ48();
                    }
                    continuation.resumeWith(objM8148getRESUMEd1pmJ48);
                }
            }

            @NotNull
            jc.c<m> getContinuation();

            @Nullable
            Throwable getCreated();

            void resume();

            void resume(@Nullable Throwable th);

            @NotNull
            String taskName();
        }

        public static final class a implements Slot {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f70007b = new a();

            private a() {
            }

            public boolean equals(@Nullable Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return -231472095;
            }

            @NotNull
            public String toString() {
                return "Empty";
            }
        }

        public static final class b implements Task {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final jc.c f70008b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Throwable f70009c;

            public b(@NotNull jc.c<? super m> continuation) {
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                this.f70008b = continuation;
                if (ByteChannel_jvmKt.getDEVELOPMENT_MODE()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("ReadTask 0x");
                    String string = Integer.toString(getContinuation().hashCode(), kotlin.text.b.checkRadix(16));
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb2.append(string);
                    Throwable th = new Throwable(sb2.toString());
                    kotlin.c.stackTraceToString(th);
                    setCreated(th);
                }
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            @NotNull
            public jc.c<m> getContinuation() {
                return this.f70008b;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            @Nullable
            public Throwable getCreated() {
                return this.f70009c;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public void resume() {
                Task.DefaultImpls.resume(this);
            }

            public void setCreated(@Nullable Throwable th) {
                this.f70009c = th;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            @NotNull
            public String taskName() {
                return "read";
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public void resume(@Nullable Throwable th) {
                Task.DefaultImpls.resume(this, th);
            }
        }

        public static final class c implements Task {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final jc.c f70010b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Throwable f70011c;

            public c(@NotNull jc.c<? super m> continuation) {
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                this.f70010b = continuation;
                if (ByteChannel_jvmKt.getDEVELOPMENT_MODE()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("WriteTask 0x");
                    String string = Integer.toString(getContinuation().hashCode(), kotlin.text.b.checkRadix(16));
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb2.append(string);
                    Throwable th = new Throwable(sb2.toString());
                    kotlin.c.stackTraceToString(th);
                    setCreated(th);
                }
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            @NotNull
            public jc.c<m> getContinuation() {
                return this.f70010b;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            @Nullable
            public Throwable getCreated() {
                return this.f70011c;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public void resume() {
                Task.DefaultImpls.resume(this);
            }

            public void setCreated(@Nullable Throwable th) {
                this.f70011c = th;
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            @NotNull
            public String taskName() {
                return "write";
            }

            @Override // io.ktor.utils.io.ByteChannel.Slot.Task
            public void resume(@Nullable Throwable th) {
                Task.DefaultImpls.resume(this, th);
            }
        }

        @NotNull
        static Closed getCLOSED() {
            return f70002a.getCLOSED();
        }

        @NotNull
        /* JADX INFO: renamed from: getRESUME-d1pmJ48, reason: not valid java name */
        static Object m8146getRESUMEd1pmJ48() {
            return f70002a.m8148getRESUMEd1pmJ48();
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteChannel$awaitContent$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteChannel", f = "ByteChannel.kt", i = {0, 0}, l = {284}, m = "awaitContent", n = {"this_$iv", "min"}, s = {"L$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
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
            return ByteChannel.this.awaitContent(0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteChannel$flush$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteChannel", f = "ByteChannel.kt", i = {0}, l = {284}, m = "flush", n = {"this_$iv"}, s = {"L$0"})
    static final class C40481 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C40481(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteChannel.this.flush(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteChannel$flushAndClose$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteChannel", f = "ByteChannel.kt", i = {}, l = {128}, m = "flushAndClose", n = {}, s = {})
    static final class C40491 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C40491(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteChannel.this.flushAndClose(this);
        }
    }

    public ByteChannel() {
        this(false, 1, null);
    }

    private final void a(Throwable th) {
        Slot slot = (Slot) f69995g.getAndSet(this, th != null ? new Slot.Closed(th) : Slot.f70002a.getCLOSED());
        if (slot instanceof Slot.Task) {
            ((Slot.Task) slot).resume(th);
        }
    }

    private final void b() {
        synchronized (this.f69999d) {
            this.f69998c.transferTo(this.f70000e);
            this.flushBufferSize = 0;
            m mVar = m.f77947a;
        }
        Slot slot = (Slot) this.suspensionSlot;
        if ((slot instanceof Slot.c) && androidx.concurrent.futures.a.a(f69995g, this, slot, Slot.a.f70007b)) {
            ((Slot.Task) slot).resume();
        }
    }

    public static /* synthetic */ void getReadBuffer$annotations() {
    }

    public static /* synthetic */ void getWriteBuffer$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.ktor.utils.io.ByteReadChannel
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object awaitContent(int r11, @org.jetbrains.annotations.NotNull jc.c<? super java.lang.Boolean> r12) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteChannel.awaitContent(int, jc.c):java.lang.Object");
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
    public void cancel(@Nullable Throwable th) {
        if (this._closedCause != null) {
            return;
        }
        CloseToken closeToken = new CloseToken(th);
        androidx.concurrent.futures.a.a(f69996h, this, null, closeToken);
        a(CloseToken.wrapCause$default(closeToken, null, 1, null));
    }

    @Override // io.ktor.utils.io.a
    public void close() {
        flushWriteBuffer();
        if (androidx.concurrent.futures.a.a(f69996h, this, null, CloseTokenKt.getCLOSED())) {
            a(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object flush(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r10) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteChannel.flush(jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object flushAndClose(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof io.ktor.utils.io.ByteChannel.C40491
            if (r0 == 0) goto L13
            r0 = r5
            io.ktor.utils.io.ByteChannel$flushAndClose$1 r0 = (io.ktor.utils.io.ByteChannel.C40491) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteChannel$flushAndClose$1 r0 = new io.ktor.utils.io.ByteChannel$flushAndClose$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r5 = move-exception
            goto L47
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlin.Result$a r5 = kotlin.Result.f77513a     // Catch: java.lang.Throwable -> L29
            r0.label = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r4.flush(r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.m r5 = kotlin.m.f77947a     // Catch: java.lang.Throwable -> L29
            kotlin.Result.m8231constructorimpl(r5)     // Catch: java.lang.Throwable -> L29
            goto L50
        L47:
            kotlin.Result$a r0 = kotlin.Result.f77513a
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m8231constructorimpl(r5)
        L50:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = io.ktor.utils.io.ByteChannel.f69996h
            io.ktor.utils.io.CloseToken r0 = io.ktor.utils.io.CloseTokenKt.getCLOSED()
            r1 = 0
            boolean r5 = androidx.concurrent.futures.a.a(r5, r4, r1, r0)
            if (r5 != 0) goto L60
            kotlin.m r5 = kotlin.m.f77947a
            return r5
        L60:
            r4.a(r1)
            kotlin.m r5 = kotlin.m.f77947a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteChannel.flushAndClose(jc.c):java.lang.Object");
    }

    @Override // io.ktor.utils.io.a
    public void flushWriteBuffer() {
        if (this.f70001f.exhausted()) {
            return;
        }
        synchronized (this.f69999d) {
            int size = (int) this.f70001f.getSize();
            this.f69998c.transferFrom(this.f70001f);
            this.flushBufferSize += size;
            m mVar = m.f77947a;
        }
        Slot slot = (Slot) this.suspensionSlot;
        if ((slot instanceof Slot.b) && androidx.concurrent.futures.a.a(f69995g, this, slot, Slot.a.f70007b)) {
            ((Slot.Task) slot).resume();
        }
    }

    public final boolean getAutoFlush() {
        return this.f69997b;
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
    @Nullable
    public Throwable getClosedCause() {
        CloseToken closeToken = (CloseToken) this._closedCause;
        if (closeToken != null) {
            return CloseToken.wrapCause$default(closeToken, null, 1, null);
        }
        return null;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    @NotNull
    public Source getReadBuffer() throws Throwable {
        CloseToken closeToken = (CloseToken) this._closedCause;
        if (closeToken != null) {
            closeToken.throwOrNull(ByteChannel$readBuffer$1.f70012e);
        }
        if (this.f70000e.exhausted()) {
            b();
        }
        return this.f70000e;
    }

    @Override // io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
    @NotNull
    public Sink getWriteBuffer() throws ClosedWriteChannelException {
        CloseToken closeToken;
        if (isClosedForWrite() && ((closeToken = (CloseToken) this._closedCause) == null || closeToken.throwOrNull(ByteChannel$writeBuffer$1.f70013e) == null)) {
            throw new ClosedWriteChannelException(null, 1, null);
        }
        return this.f70001f;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public boolean isClosedForRead() {
        return getClosedCause() != null || (isClosedForWrite() && this.flushBufferSize == 0 && this.f70000e.exhausted());
    }

    @Override // io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
    public boolean isClosedForWrite() {
        return this._closedCause != null;
    }

    @NotNull
    public String toString() {
        return "ByteChannel[" + hashCode() + ']';
    }

    public ByteChannel(boolean z10) {
        this.f69997b = z10;
        this.f69998c = new Buffer();
        this.f69999d = new Object();
        this.suspensionSlot = Slot.a.f70007b;
        this.f70000e = new Buffer();
        this.f70001f = new Buffer();
        this._closedCause = null;
    }

    public /* synthetic */ ByteChannel(boolean z10, int i10, l lVar) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
