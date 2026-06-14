package kotlinx.coroutines.debug.internal;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DebugCoroutineInfoImpl {

    @Nullable
    public volatile WeakReference<kotlin.coroutines.jvm.internal.b> _lastObservedFrame;

    @NotNull
    public volatile String _state = "CREATED";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f78582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f78583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference f78584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f78585d;

    @Nullable
    public volatile Thread lastObservedThread;

    public DebugCoroutineInfoImpl(@Nullable CoroutineContext coroutineContext, @Nullable k kVar, long j10) {
        this.f78582a = kVar;
        this.f78583b = j10;
        this.f78584c = new WeakReference(coroutineContext);
    }

    private final List a() {
        k kVar = this.f78582a;
        return kVar == null ? b0.emptyList() : kotlin.sequences.i.toList(kotlin.sequences.i.sequence(new DebugCoroutineInfoImpl$creationStackTrace$1(this, kVar, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004b -> B:25:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005c -> B:24:0x005f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(kotlin.sequences.h r5, kotlin.coroutines.jvm.internal.b r6, jc.c r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$yieldFrames$1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$yieldFrames$1 r0 = (kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$yieldFrames$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$yieldFrames$1 r0 = new kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$yieldFrames$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.L$2
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r5 = (kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl) r5
            java.lang.Object r6 = r0.L$1
            kotlin.coroutines.jvm.internal.b r6 = (kotlin.coroutines.jvm.internal.b) r6
            java.lang.Object r2 = r0.L$0
            kotlin.sequences.h r2 = (kotlin.sequences.h) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5f
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r4
        L42:
            if (r7 != 0) goto L47
            kotlin.m r5 = kotlin.m.f77947a
            return r5
        L47:
            java.lang.StackTraceElement r2 = r7.getStackTraceElement()
            if (r2 == 0) goto L62
            r0.L$0 = r5
            r0.L$1 = r7
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r2 = r5.yield(r2, r0)
            if (r2 != r1) goto L5c
            return r1
        L5c:
            r2 = r5
            r5 = r6
            r6 = r7
        L5f:
            r7 = r6
            r6 = r5
            r5 = r2
        L62:
            kotlin.coroutines.jvm.internal.b r7 = r7.getCallerFrame()
            if (r7 == 0) goto L69
            goto L42
        L69:
            kotlin.m r5 = kotlin.m.f77947a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl.b(kotlin.sequences.h, kotlin.coroutines.jvm.internal.b, jc.c):java.lang.Object");
    }

    @Nullable
    public final CoroutineContext getContext() {
        return (CoroutineContext) this.f78584c.get();
    }

    @Nullable
    public final k getCreationStackBottom$kotlinx_coroutines_core() {
        return this.f78582a;
    }

    @NotNull
    public final List<StackTraceElement> getCreationStackTrace() {
        return a();
    }

    @Nullable
    public final kotlin.coroutines.jvm.internal.b getLastObservedFrame$kotlinx_coroutines_core() {
        WeakReference<kotlin.coroutines.jvm.internal.b> weakReference = this._lastObservedFrame;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @NotNull
    public final String getState$kotlinx_coroutines_core() {
        return this._state;
    }

    @NotNull
    public final List<StackTraceElement> lastObservedStackTrace$kotlinx_coroutines_core() {
        kotlin.coroutines.jvm.internal.b lastObservedFrame$kotlinx_coroutines_core = getLastObservedFrame$kotlinx_coroutines_core();
        if (lastObservedFrame$kotlinx_coroutines_core == null) {
            return b0.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        while (lastObservedFrame$kotlinx_coroutines_core != null) {
            StackTraceElement stackTraceElement = lastObservedFrame$kotlinx_coroutines_core.getStackTraceElement();
            if (stackTraceElement != null) {
                arrayList.add(stackTraceElement);
            }
            lastObservedFrame$kotlinx_coroutines_core = lastObservedFrame$kotlinx_coroutines_core.getCallerFrame();
        }
        return arrayList;
    }

    public final void setLastObservedFrame$kotlinx_coroutines_core(@Nullable kotlin.coroutines.jvm.internal.b bVar) {
        this._lastObservedFrame = bVar != null ? new WeakReference<>(bVar) : null;
    }

    @NotNull
    public String toString() {
        return "DebugCoroutineInfo(state=" + getState$kotlinx_coroutines_core() + ",context=" + getContext() + ')';
    }

    public final synchronized void updateState$kotlinx_coroutines_core(@NotNull String str, @NotNull jc.c<?> cVar, boolean z10) {
        try {
            if (Intrinsics.areEqual(this._state, "RUNNING") && Intrinsics.areEqual(str, "RUNNING") && z10) {
                this.f78585d++;
            } else if (this.f78585d > 0 && Intrinsics.areEqual(str, "SUSPENDED")) {
                this.f78585d--;
                return;
            }
            if (Intrinsics.areEqual(this._state, str) && Intrinsics.areEqual(str, "SUSPENDED") && getLastObservedFrame$kotlinx_coroutines_core() != null) {
                return;
            }
            this._state = str;
            setLastObservedFrame$kotlinx_coroutines_core(cVar instanceof kotlin.coroutines.jvm.internal.b ? (kotlin.coroutines.jvm.internal.b) cVar : null);
            this.lastObservedThread = Intrinsics.areEqual(str, "RUNNING") ? Thread.currentThread() : null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
