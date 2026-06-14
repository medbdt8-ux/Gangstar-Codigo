package io.ktor.util.pipeline;

import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DebugPipelineContext<TSubject, TContext> extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f69959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoroutineContext f69960c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f69961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f69962f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugPipelineContext(@NotNull TContext context, @NotNull List<? extends q> interceptors, @NotNull TSubject subject, @NotNull CoroutineContext coroutineContext) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f69959b = interceptors;
        this.f69960c = coroutineContext;
        this.f69961e = subject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(jc.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.util.pipeline.DebugPipelineContext$proceedLoop$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.util.pipeline.DebugPipelineContext$proceedLoop$1 r0 = (io.ktor.util.pipeline.DebugPipelineContext$proceedLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.util.pipeline.DebugPipelineContext$proceedLoop$1 r0 = new io.ktor.util.pipeline.DebugPipelineContext$proceedLoop$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2e
            if (r2 != r3) goto L26
            goto L2e
        L26:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2e:
            kotlin.ResultKt.throwOnFailure(r6)
        L31:
            int r6 = r5.f69962f
            r2 = -1
            if (r6 != r2) goto L37
            goto L42
        L37:
            java.util.List r2 = r5.f69959b
            int r4 = r2.size()
            if (r6 < r4) goto L47
            r5.finish()
        L42:
            java.lang.Object r6 = r5.getSubject()
            return r6
        L47:
            java.lang.Object r2 = r2.get(r6)
            oc.q r2 = (oc.q) r2
            int r6 = r6 + 1
            r5.f69962f = r6
            java.lang.Object r6 = r5.getSubject()
            r0.label = r3
            java.lang.Object r6 = r2.invoke(r5, r6, r0)
            if (r6 != r1) goto L31
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.pipeline.DebugPipelineContext.a(jc.c):java.lang.Object");
    }

    @Override // io.ktor.util.pipeline.b
    @Nullable
    public Object execute$ktor_utils(@NotNull TSubject tsubject, @NotNull jc.c<? super TSubject> cVar) {
        this.f69962f = 0;
        setSubject(tsubject);
        return proceed(cVar);
    }

    @Override // io.ktor.util.pipeline.b
    public void finish() {
        this.f69962f = -1;
    }

    @Override // io.ktor.util.pipeline.b, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f69960c;
    }

    @Override // io.ktor.util.pipeline.b
    @NotNull
    public TSubject getSubject() {
        return (TSubject) this.f69961e;
    }

    @Override // io.ktor.util.pipeline.b
    @Nullable
    public Object proceed(@NotNull jc.c<? super TSubject> cVar) {
        int i10 = this.f69962f;
        if (i10 < 0) {
            return getSubject();
        }
        if (i10 < this.f69959b.size()) {
            return a(cVar);
        }
        finish();
        return getSubject();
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
        this.f69961e = tsubject;
    }
}
