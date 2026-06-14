package io.ktor.util.pipeline;

import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SuspendFunctionGun<TSubject, TContext> extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f69970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final jc.c f69971c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f69972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final jc.c[] f69973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f69974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f69975h;

    public static final class a implements jc.c, kotlin.coroutines.jvm.internal.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f69976a = Integer.MIN_VALUE;

        a() {
        }

        private final jc.c a() {
            if (this.f69976a == Integer.MIN_VALUE) {
                this.f69976a = SuspendFunctionGun.this.f69974g;
            }
            if (this.f69976a < 0) {
                this.f69976a = Integer.MIN_VALUE;
                return null;
            }
            try {
                jc.c[] cVarArr = SuspendFunctionGun.this.f69973f;
                int i10 = this.f69976a;
                jc.c cVar = cVarArr[i10];
                if (cVar == null) {
                    return f.f69990a;
                }
                this.f69976a = i10 - 1;
                return cVar;
            } catch (Throwable unused) {
                return f.f69990a;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.b
        public kotlin.coroutines.jvm.internal.b getCallerFrame() {
            jc.c cVarA = a();
            if (cVarA instanceof kotlin.coroutines.jvm.internal.b) {
                return (kotlin.coroutines.jvm.internal.b) cVarA;
            }
            return null;
        }

        @Override // jc.c
        public CoroutineContext getContext() {
            jc.c cVar = SuspendFunctionGun.this.f69973f[SuspendFunctionGun.this.f69974g];
            if (cVar != this && cVar != null) {
                return cVar.getContext();
            }
            int i10 = SuspendFunctionGun.this.f69974g - 1;
            while (i10 >= 0) {
                int i11 = i10 - 1;
                jc.c cVar2 = SuspendFunctionGun.this.f69973f[i10];
                if (cVar2 != this && cVar2 != null) {
                    return cVar2.getContext();
                }
                i10 = i11;
            }
            throw new IllegalStateException("Not started");
        }

        public final int getCurrentIndex() {
            return this.f69976a;
        }

        @Override // kotlin.coroutines.jvm.internal.b
        public StackTraceElement getStackTraceElement() {
            return null;
        }

        @Override // jc.c
        public void resumeWith(Object obj) {
            if (!Result.m8236isFailureimpl(obj)) {
                SuspendFunctionGun.this.b(false);
                return;
            }
            SuspendFunctionGun suspendFunctionGun = SuspendFunctionGun.this;
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(obj);
            Intrinsics.checkNotNull(thM8234exceptionOrNullimpl);
            suspendFunctionGun.c(Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl)));
        }

        public final void setCurrentIndex(int i10) {
            this.f69976a = i10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuspendFunctionGun(@NotNull TSubject initial, @NotNull TContext context, @NotNull List<? extends q> blocks) {
        super(context);
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        this.f69970b = blocks;
        this.f69971c = new a();
        this.f69972e = initial;
        this.f69973f = new jc.c[blocks.size()];
        this.f69974g = -1;
    }

    private final void a() {
        int i10 = this.f69974g;
        if (i10 < 0) {
            throw new IllegalStateException("No more continuations to resume");
        }
        jc.c[] cVarArr = this.f69973f;
        this.f69974g = i10 - 1;
        cVarArr[i10] = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b(boolean z10) {
        int i10;
        do {
            i10 = this.f69975h;
            if (i10 == this.f69970b.size()) {
                if (z10) {
                    return true;
                }
                Result.a aVar = Result.f77513a;
                c(Result.m8231constructorimpl(getSubject()));
                return false;
            }
            this.f69975h = i10 + 1;
            try {
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                c(Result.m8231constructorimpl(ResultKt.createFailure(th)));
                return false;
            }
        } while (PipelineJvmKt.pipelineStartCoroutineUninterceptedOrReturn((q) this.f69970b.get(i10), this, getSubject(), this.f69971c) != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Object obj) {
        int i10 = this.f69974g;
        if (i10 < 0) {
            throw new IllegalStateException("No more continuations to resume");
        }
        jc.c cVar = this.f69973f[i10];
        Intrinsics.checkNotNull(cVar);
        jc.c[] cVarArr = this.f69973f;
        int i11 = this.f69974g;
        this.f69974g = i11 - 1;
        cVarArr[i11] = null;
        if (!Result.m8236isFailureimpl(obj)) {
            cVar.resumeWith(obj);
            return;
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(obj);
        Intrinsics.checkNotNull(thM8234exceptionOrNullimpl);
        cVar.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(StackTraceRecoverKt.recoverStackTraceBridge(thM8234exceptionOrNullimpl, cVar))));
    }

    public final void addContinuation$ktor_utils(@NotNull jc.c<? super TSubject> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        jc.c[] cVarArr = this.f69973f;
        int i10 = this.f69974g + 1;
        this.f69974g = i10;
        cVarArr[i10] = continuation;
    }

    @Override // io.ktor.util.pipeline.b
    @Nullable
    public Object execute$ktor_utils(@NotNull TSubject tsubject, @NotNull jc.c<? super TSubject> cVar) {
        this.f69975h = 0;
        if (this.f69970b.size() == 0) {
            return tsubject;
        }
        setSubject(tsubject);
        if (this.f69974g < 0) {
            return proceed(cVar);
        }
        throw new IllegalStateException("Already started");
    }

    @Override // io.ktor.util.pipeline.b
    public void finish() {
        this.f69975h = this.f69970b.size();
    }

    @NotNull
    public final jc.c<m> getContinuation$ktor_utils() {
        return this.f69971c;
    }

    @Override // io.ktor.util.pipeline.b, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f69971c.getContext();
    }

    @Override // io.ktor.util.pipeline.b
    @NotNull
    public TSubject getSubject() {
        return (TSubject) this.f69972e;
    }

    @Override // io.ktor.util.pipeline.b
    @Nullable
    public Object proceed(@NotNull jc.c<? super TSubject> cVar) {
        Object coroutine_suspended;
        if (this.f69975h == this.f69970b.size()) {
            coroutine_suspended = getSubject();
        } else {
            addContinuation$ktor_utils(kotlin.coroutines.intrinsics.a.intercepted(cVar));
            if (b(true)) {
                a();
                coroutine_suspended = getSubject();
            } else {
                coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            }
        }
        if (coroutine_suspended == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return coroutine_suspended;
    }

    @Override // io.ktor.util.pipeline.b
    @Nullable
    public Object proceedWith(@NotNull TSubject tsubject, @NotNull jc.c<? super TSubject> cVar) {
        setSubject(tsubject);
        return proceed(cVar);
    }

    @Override // io.ktor.util.pipeline.b
    public void setSubject(@NotNull TSubject tsubject) {
        Intrinsics.checkNotNullParameter(tsubject, "<set-?>");
        this.f69972e = tsubject;
    }
}
