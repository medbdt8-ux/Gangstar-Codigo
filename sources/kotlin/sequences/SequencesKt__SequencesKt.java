package kotlin.sequences;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
public class SequencesKt__SequencesKt extends j {

    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f78071a;

        public a(Iterator it) {
            this.f78071a = it;
        }

        @Override // kotlin.sequences.f
        public Iterator<T> iterator() {
            return this.f78071a;
        }
    }

    public static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f78072a;

        public b(Object obj) {
            this.f78072a = obj;
        }

        @Override // kotlin.sequences.f
        public Iterator<T> iterator() {
            return new c(this.f78072a);
        }
    }

    public static final class c implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f78073a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f78074b;

        c(Object obj) {
            this.f78074b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f78073a;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            if (!this.f78073a) {
                throw new NoSuchElementException();
            }
            this.f78073a = false;
            return this.f78074b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", f = "Sequences.kt", i = {0, 0, 0, 0}, l = {383}, m = "invokeSuspend", n = {"$this$sequence", "element", "result", "index"}, s = {"L$0", "L$2", "L$3", "I$0"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements oc.p {
        final /* synthetic */ oc.l $iterator;
        final /* synthetic */ f $source;
        final /* synthetic */ oc.p $transform;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(f fVar, oc.p pVar, oc.l lVar, jc.c cVar) {
            super(2, cVar);
            this.$source = fVar;
            this.$transform = pVar;
            this.$iterator = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$source, this.$transform, this.$iterator, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i10;
            Iterator<Object> it;
            h hVar = (h) this.L$0;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                i10 = 0;
                it = this.$source.iterator();
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.I$0;
                it = (Iterator) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                Object next = it.next();
                oc.p pVar = this.$transform;
                int i12 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                Object objInvoke = pVar.invoke(Boxing.boxInt(i10), next);
                Iterator<Object> it2 = (Iterator) this.$iterator.invoke(objInvoke);
                this.L$0 = hVar;
                this.L$1 = it;
                this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                this.L$3 = SpillingKt.nullOutSpilledVariable(objInvoke);
                this.I$0 = i12;
                this.label = 1;
                if (hVar.yieldAll(it2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i10 = i12;
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(h hVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(hVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1", f = "Sequences.kt", i = {0, 0, 1, 1}, l = {102, 104}, m = "invokeSuspend", n = {"$this$sequence", "iterator", "$this$sequence", "iterator"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C41111 extends RestrictedSuspendLambda implements oc.p {
        final /* synthetic */ oc.a $defaultValue;
        final /* synthetic */ f $this_ifEmpty;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C41111(f fVar, oc.a aVar, jc.c cVar) {
            super(2, cVar);
            this.$this_ifEmpty = fVar;
            this.$defaultValue = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            C41111 c41111 = new C41111(this.$this_ifEmpty, this.$defaultValue, cVar);
            c41111.L$0 = obj;
            return c41111;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            h hVar = (h) this.L$0;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Iterator<Object> it = this.$this_ifEmpty.iterator();
                if (it.hasNext()) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(hVar);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(it);
                    this.label = 1;
                    if (hVar.yieldAll(it, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    f fVar = (f) this.$defaultValue.invoke();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(hVar);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(it);
                    this.label = 2;
                    if (hVar.yieldAll(fVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(h hVar, jc.c<? super kotlin.m> cVar) {
            return ((C41111) create(hVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.SequencesKt__SequencesKt$shuffled$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", f = "Sequences.kt", i = {0, 0, 0, 0, 0}, l = {178}, m = "invokeSuspend", n = {"$this$sequence", "buffer", "last", "value", "j"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class C41121 extends RestrictedSuspendLambda implements oc.p {
        final /* synthetic */ Random $random;
        final /* synthetic */ f $this_shuffled;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C41121(f fVar, Random random, jc.c cVar) {
            super(2, cVar);
            this.$this_shuffled = fVar;
            this.$random = random;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            C41121 c41121 = new C41121(this.$this_shuffled, this.$random, cVar);
            c41121.L$0 = obj;
            return c41121;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List mutableList;
            h hVar = (h) this.L$0;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                mutableList = SequencesKt___SequencesKt.toMutableList(this.$this_shuffled);
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableList = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            while (!mutableList.isEmpty()) {
                int iNextInt = this.$random.nextInt(mutableList.size());
                Object objRemoveLast = kotlin.collections.b0.removeLast(mutableList);
                Object obj2 = iNextInt < mutableList.size() ? mutableList.set(iNextInt, objRemoveLast) : objRemoveLast;
                this.L$0 = hVar;
                this.L$1 = mutableList;
                this.L$2 = SpillingKt.nullOutSpilledVariable(objRemoveLast);
                this.L$3 = SpillingKt.nullOutSpilledVariable(obj2);
                this.I$0 = iNextInt;
                this.label = 1;
                if (hVar.yield(obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(h hVar, jc.c<? super kotlin.m> cVar) {
            return ((C41121) create(hVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @NotNull
    public static <T> f asSequence(@NotNull Iterator<? extends T> it) {
        Intrinsics.checkNotNullParameter(it, "<this>");
        return i.constrainOnce(new a(it));
    }

    @NotNull
    public static <T> f constrainOnce(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return fVar instanceof kotlin.sequences.a ? fVar : new kotlin.sequences.a(fVar);
    }

    @NotNull
    public static <T> f emptySequence() {
        return e.f78130a;
    }

    private static final f f(f fVar, oc.l lVar) {
        return fVar instanceof TransformingSequence ? ((TransformingSequence) fVar).flatten$kotlin_stdlib(lVar) : new FlatteningSequence(fVar, new oc.l() { // from class: kotlin.sequences.o
            @Override // oc.l
            public final Object invoke(Object obj) {
                return SequencesKt__SequencesKt.i(obj);
            }
        }, lVar);
    }

    @NotNull
    public static final <T, C, R> f flatMapIndexed(@NotNull f source, @NotNull oc.p transform, @NotNull oc.l iterator) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(transform, "transform");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        return i.sequence(new AnonymousClass1(source, transform, iterator, null));
    }

    @NotNull
    public static final <T> f flatten(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return f(fVar, new oc.l() { // from class: kotlin.sequences.m
            @Override // oc.l
            public final Object invoke(Object obj) {
                return SequencesKt__SequencesKt.g((f) obj);
            }
        });
    }

    @NotNull
    public static final <T> f flattenSequenceOfIterable(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return f(fVar, new oc.l() { // from class: kotlin.sequences.n
            @Override // oc.l
            public final Object invoke(Object obj) {
                return SequencesKt__SequencesKt.h((Iterable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator g(f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.iterator();
    }

    @NotNull
    public static <T> f generateSequence(@NotNull final oc.a nextFunction) {
        Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return i.constrainOnce(new GeneratorSequence(nextFunction, new oc.l() { // from class: kotlin.sequences.l
            @Override // oc.l
            public final Object invoke(Object obj) {
                return SequencesKt__SequencesKt.j(nextFunction, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator h(Iterable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(Object obj) {
        return obj;
    }

    @NotNull
    public static final <T> f ifEmpty(@NotNull f fVar, @NotNull oc.a defaultValue) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return i.sequence(new C41111(fVar, defaultValue, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object j(oc.a aVar, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(Object obj) {
        return obj;
    }

    @NotNull
    public static <T> f sequenceOf(@NotNull T... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return kotlin.collections.n.asSequence(elements);
    }

    @NotNull
    public static final <T> f shuffled(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return shuffled(fVar, Random.f77961a);
    }

    @NotNull
    public static final <T, R> Pair<List<T>, List<R>> unzip(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(pair.getFirst());
            arrayList2.add(pair.getSecond());
        }
        return TuplesKt.to(arrayList, arrayList2);
    }

    @NotNull
    public static <T> f generateSequence(@Nullable final T t10, @NotNull oc.l nextFunction) {
        Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return t10 == null ? e.f78130a : new GeneratorSequence(new oc.a() { // from class: kotlin.sequences.k
            @Override // oc.a
            public final Object invoke() {
                return SequencesKt__SequencesKt.k(t10);
            }
        }, nextFunction);
    }

    @NotNull
    public static <T> f sequenceOf(T t10) {
        return new b(t10);
    }

    @NotNull
    public static final <T> f shuffled(@NotNull f fVar, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        return i.sequence(new C41121(fVar, random, null));
    }

    @NotNull
    public static <T> f generateSequence(@NotNull oc.a seedFunction, @NotNull oc.l nextFunction) {
        Intrinsics.checkNotNullParameter(seedFunction, "seedFunction");
        Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return new GeneratorSequence(seedFunction, nextFunction);
    }
}
