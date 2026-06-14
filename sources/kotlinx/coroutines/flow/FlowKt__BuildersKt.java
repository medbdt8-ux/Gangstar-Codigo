package kotlinx.coroutines.flow;

import java.util.Iterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class FlowKt__BuildersKt {

    public static final class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oc.a f78630a;

        public a(oc.a aVar) {
            this.f78630a = aVar;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object collect(f fVar, jc.c<? super kotlin.m> cVar) {
            Object objEmit = fVar.emit(this.f78630a.invoke(), cVar);
            return objEmit == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objEmit : kotlin.m.f77947a;
        }
    }

    public static final class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f78640a;

        public b(Object obj) {
            this.f78640a = obj;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object collect(f fVar, jc.c<? super kotlin.m> cVar) {
            Object objEmit = fVar.emit(this.f78640a, cVar);
            return objEmit == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objEmit : kotlin.m.f77947a;
        }
    }

    @NotNull
    public static final <T> e asFlow(@NotNull oc.a aVar) {
        return new a(aVar);
    }

    @NotNull
    public static final <T> e callbackFlow(@NotNull oc.p pVar) {
        return new CallbackFlowBuilder(pVar, null, 0, null, 14, null);
    }

    @NotNull
    public static final <T> e channelFlow(@NotNull oc.p pVar) {
        return new c(pVar, null, 0, null, 14, null);
    }

    @NotNull
    public static final <T> e emptyFlow() {
        return d.f78832a;
    }

    @NotNull
    public static final <T> e flow(@NotNull oc.p pVar) {
        return new p(pVar);
    }

    @NotNull
    public static final <T> e flowOf(@NotNull T... tArr) {
        return new FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1(tArr);
    }

    @NotNull
    public static final <T> e asFlow(@NotNull oc.l lVar) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2(lVar);
    }

    @NotNull
    public static final <T> e flowOf(T t10) {
        return new b(t10);
    }

    @NotNull
    public static final <T> e asFlow(@NotNull Iterable<? extends T> iterable) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3(iterable);
    }

    @NotNull
    public static final <T> e asFlow(@NotNull Iterator<? extends T> it) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4(it);
    }

    @NotNull
    public static final <T> e asFlow(@NotNull kotlin.sequences.f fVar) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5(fVar);
    }

    @NotNull
    public static final <T> e asFlow(@NotNull T[] tArr) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6(tArr);
    }

    @NotNull
    public static final e asFlow(@NotNull int[] iArr) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7(iArr);
    }

    @NotNull
    public static final e asFlow(@NotNull long[] jArr) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8(jArr);
    }

    @NotNull
    public static final e asFlow(@NotNull IntRange intRange) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9(intRange);
    }

    @NotNull
    public static final e asFlow(@NotNull LongRange longRange) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10(longRange);
    }
}
