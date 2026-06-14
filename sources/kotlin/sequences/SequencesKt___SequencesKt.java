package kotlin.sequences;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.SlidingWindowKt;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
public class SequencesKt___SequencesKt extends SequencesKt___SequencesJvmKt {

    public static final class a implements Iterable, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.sequences.f f78075a;

        public a(kotlin.sequences.f fVar) {
            this.f78075a = fVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f78075a.iterator();
        }
    }

    public static final class b implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f78076a = new b();

        @Override // oc.l
        public final Boolean invoke(Object obj) {
            Intrinsics.reifiedOperationMarker(3, "R");
            return Boolean.valueOf(Objects.nonNull(obj));
        }
    }

    public static final class c implements h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.sequences.f f78077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ oc.l f78078b;

        public c(kotlin.sequences.f fVar, oc.l lVar) {
            this.f78077a = fVar;
            this.f78078b = lVar;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [K, java.lang.Object] */
        @Override // kotlin.collections.h0
        public K keyOf(T t10) {
            return this.f78078b.invoke(t10);
        }

        @Override // kotlin.collections.h0
        public Iterator<T> sourceIterator() {
            return this.f78077a.iterator();
        }
    }

    public static final class d implements kotlin.sequences.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.sequences.f f78079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f78080b;

        d(kotlin.sequences.f fVar, Object obj) {
            this.f78079a = fVar;
            this.f78080b = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean b(Ref$BooleanRef ref$BooleanRef, Object obj, Object obj2) {
            if (ref$BooleanRef.element || !Intrinsics.areEqual(obj2, obj)) {
                return true;
            }
            ref$BooleanRef.element = true;
            return false;
        }

        @Override // kotlin.sequences.f
        public Iterator<T> iterator() {
            final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            kotlin.sequences.f fVar = this.f78079a;
            final Object obj = this.f78080b;
            return kotlin.sequences.i.filter(fVar, new oc.l() { // from class: kotlin.sequences.a0
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(SequencesKt___SequencesKt.d.b(ref$BooleanRef, obj, obj2));
                }
            }).iterator();
        }
    }

    public static final class e implements kotlin.sequences.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.sequences.f f78081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object[] f78082b;

        e(kotlin.sequences.f fVar, Object[] objArr) {
            this.f78081a = fVar;
            this.f78082b = objArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean b(Object[] objArr, Object obj) {
            return kotlin.collections.n.contains(objArr, obj);
        }

        @Override // kotlin.sequences.f
        public Iterator<T> iterator() {
            kotlin.sequences.f fVar = this.f78081a;
            final Object[] objArr = this.f78082b;
            return kotlin.sequences.i.filterNot(fVar, new oc.l() { // from class: kotlin.sequences.b0
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SequencesKt___SequencesKt.e.b(objArr, obj));
                }
            }).iterator();
        }
    }

    public static final class f implements kotlin.sequences.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f78083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.sequences.f f78084b;

        f(Iterable iterable, kotlin.sequences.f fVar) {
            this.f78083a = iterable;
            this.f78084b = fVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean b(Collection collection, Object obj) {
            return collection.contains(obj);
        }

        @Override // kotlin.sequences.f
        public Iterator<T> iterator() {
            final Collection collectionConvertToListIfNotCollection = kotlin.collections.b0.convertToListIfNotCollection(this.f78083a);
            return collectionConvertToListIfNotCollection.isEmpty() ? this.f78084b.iterator() : kotlin.sequences.i.filterNot(this.f78084b, new oc.l() { // from class: kotlin.sequences.c0
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SequencesKt___SequencesKt.f.b(collectionConvertToListIfNotCollection, obj));
                }
            }).iterator();
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.SequencesKt___SequencesKt$flatMap$1, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements oc.l {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AnonymousClass1 f78085e = new AnonymousClass1();

        AnonymousClass1() {
            super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // oc.l
        public final Iterator<R> invoke(Iterable<? extends R> p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            return p02.iterator();
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.SequencesKt___SequencesKt$flatMap$2, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements oc.l {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AnonymousClass2 f78086e = new AnonymousClass2();

        AnonymousClass2() {
            super(1, kotlin.sequences.f.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // oc.l
        public final Iterator<R> invoke(kotlin.sequences.f p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            return p02.iterator();
        }
    }

    public static final class g implements kotlin.sequences.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.sequences.f f78089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.sequences.f f78090b;

        g(kotlin.sequences.f fVar, kotlin.sequences.f fVar2) {
            this.f78089a = fVar;
            this.f78090b = fVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean b(List list, Object obj) {
            return list.contains(obj);
        }

        @Override // kotlin.sequences.f
        public Iterator<T> iterator() {
            final List list = kotlin.sequences.i.toList(this.f78089a);
            return list.isEmpty() ? this.f78090b.iterator() : kotlin.sequences.i.filterNot(this.f78090b, new oc.l() { // from class: kotlin.sequences.d0
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SequencesKt___SequencesKt.g.b(list, obj));
                }
            }).iterator();
        }
    }

    public static final class h implements kotlin.sequences.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.sequences.f f78091a;

        h(kotlin.sequences.f fVar) {
            this.f78091a = fVar;
        }

        @Override // kotlin.sequences.f
        public Iterator<T> iterator() {
            List mutableList = SequencesKt___SequencesKt.toMutableList(this.f78091a);
            kotlin.collections.b0.sort(mutableList);
            return mutableList.iterator();
        }
    }

    public static final class i implements kotlin.sequences.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.sequences.f f78092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator f78093b;

        i(kotlin.sequences.f fVar, Comparator comparator) {
            this.f78092a = fVar;
            this.f78093b = comparator;
        }

        @Override // kotlin.sequences.f
        public Iterator<T> iterator() {
            List mutableList = SequencesKt___SequencesKt.toMutableList(this.f78092a);
            kotlin.collections.b0.sortWith(mutableList, this.f78093b);
            return mutableList.iterator();
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.SequencesKt___SequencesKt$runningFold$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFold$1", f = "_Sequences.kt", i = {0, 1, 1, 1}, l = {2423, 2427}, m = "invokeSuspend", n = {"$this$sequence", "$this$sequence", "accumulator", "element"}, s = {"L$0", "L$0", "L$1", "L$3"})
    static final class C41131 extends RestrictedSuspendLambda implements oc.p {
        final /* synthetic */ R $initial;
        final /* synthetic */ oc.p $operation;
        final /* synthetic */ kotlin.sequences.f $this_runningFold;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C41131(Object obj, kotlin.sequences.f fVar, oc.p pVar, jc.c cVar) {
            super(2, cVar);
            this.$initial = obj;
            this.$this_runningFold = fVar;
            this.$operation = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            C41131 c41131 = new C41131(this.$initial, this.$this_runningFold, this.$operation, cVar);
            c41131.L$0 = obj;
            return c41131;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                kotlin.sequences.h r0 = (kotlin.sequences.h) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r2 = r6.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L29
                if (r2 == r4) goto L25
                if (r2 != r3) goto L1d
                java.lang.Object r2 = r6.L$2
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r4 = r6.L$1
                kotlin.ResultKt.throwOnFailure(r7)
                r7 = r4
                goto L41
            L1d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L39
            L29:
                kotlin.ResultKt.throwOnFailure(r7)
                R r7 = r6.$initial
                r6.L$0 = r0
                r6.label = r4
                java.lang.Object r7 = r0.yield(r7, r6)
                if (r7 != r1) goto L39
                return r1
            L39:
                R r7 = r6.$initial
                kotlin.sequences.f r2 = r6.$this_runningFold
                java.util.Iterator r2 = r2.iterator()
            L41:
                boolean r4 = r2.hasNext()
                if (r4 == 0) goto L66
                java.lang.Object r4 = r2.next()
                oc.p r5 = r6.$operation
                java.lang.Object r7 = r5.invoke(r7, r4)
                r6.L$0 = r0
                r6.L$1 = r7
                r6.L$2 = r2
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r6.L$3 = r4
                r6.label = r3
                java.lang.Object r4 = r0.yield(r7, r6)
                if (r4 != r1) goto L41
                return r1
            L66:
                kotlin.m r7 = kotlin.m.f77947a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt.C41131.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        public final Object invoke(kotlin.sequences.h hVar, jc.c<? super kotlin.m> cVar) {
            return ((C41131) create(hVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", f = "_Sequences.kt", i = {0, 1, 1, 1, 1}, l = {2451, 2456}, m = "invokeSuspend", n = {"$this$sequence", "$this$sequence", "accumulator", "element", "index"}, s = {"L$0", "L$0", "L$1", "L$3", "I$0"})
    static final class C41141 extends RestrictedSuspendLambda implements oc.p {
        final /* synthetic */ R $initial;
        final /* synthetic */ oc.q $operation;
        final /* synthetic */ kotlin.sequences.f $this_runningFoldIndexed;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C41141(Object obj, kotlin.sequences.f fVar, oc.q qVar, jc.c cVar) {
            super(2, cVar);
            this.$initial = obj;
            this.$this_runningFoldIndexed = fVar;
            this.$operation = qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            C41141 c41141 = new C41141(this.$initial, this.$this_runningFoldIndexed, this.$operation, cVar);
            c41141.L$0 = obj;
            return c41141;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                kotlin.sequences.h r0 = (kotlin.sequences.h) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r2 = r9.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L2b
                if (r2 == r4) goto L27
                if (r2 != r3) goto L1f
                int r2 = r9.I$0
                java.lang.Object r4 = r9.L$2
                java.util.Iterator r4 = (java.util.Iterator) r4
                java.lang.Object r5 = r9.L$1
                kotlin.ResultKt.throwOnFailure(r10)
                r10 = r5
                goto L47
            L1f:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L27:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L3b
            L2b:
                kotlin.ResultKt.throwOnFailure(r10)
                R r10 = r9.$initial
                r9.L$0 = r0
                r9.label = r4
                java.lang.Object r10 = r0.yield(r10, r9)
                if (r10 != r1) goto L3b
                return r1
            L3b:
                R r10 = r9.$initial
                kotlin.sequences.f r2 = r9.$this_runningFoldIndexed
                java.util.Iterator r2 = r2.iterator()
                r4 = 0
                r8 = r4
                r4 = r2
                r2 = r8
            L47:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L7b
                java.lang.Object r5 = r4.next()
                oc.q r6 = r9.$operation
                int r7 = r2 + 1
                if (r2 >= 0) goto L5a
                kotlin.collections.b0.throwIndexOverflow()
            L5a:
                java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
                java.lang.Object r10 = r6.invoke(r2, r10, r5)
                r9.L$0 = r0
                r9.L$1 = r10
                r9.L$2 = r4
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r9.L$3 = r2
                r9.I$0 = r7
                r9.label = r3
                java.lang.Object r2 = r0.yield(r10, r9)
                if (r2 != r1) goto L79
                return r1
            L79:
                r2 = r7
                goto L47
            L7b:
                kotlin.m r10 = kotlin.m.f77947a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt.C41141.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        public final Object invoke(kotlin.sequences.h hVar, jc.c<? super kotlin.m> cVar) {
            return ((C41141) create(hVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1", f = "_Sequences.kt", i = {0, 0, 0, 1, 1, 1}, l = {2480, 2483}, m = "invokeSuspend", n = {"$this$sequence", "iterator", "accumulator", "$this$sequence", "iterator", "accumulator"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C41151 extends RestrictedSuspendLambda implements oc.p {
        final /* synthetic */ oc.p $operation;
        final /* synthetic */ kotlin.sequences.f $this_runningReduce;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C41151(kotlin.sequences.f fVar, oc.p pVar, jc.c cVar) {
            super(2, cVar);
            this.$this_runningReduce = fVar;
            this.$operation = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            C41151 c41151 = new C41151(this.$this_runningReduce, this.$operation, cVar);
            c41151.L$0 = obj;
            return c41151;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            Iterator<Object> it;
            kotlin.sequences.h hVar = (kotlin.sequences.h) this.L$0;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Iterator<Object> it2 = this.$this_runningReduce.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    this.L$0 = hVar;
                    this.L$1 = it2;
                    this.L$2 = next;
                    this.label = 1;
                    if (hVar.yield(next, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = it2;
                }
                return kotlin.m.f77947a;
            }
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            next = this.L$2;
            it = (Iterator) this.L$1;
            ResultKt.throwOnFailure(obj);
            while (it.hasNext()) {
                next = this.$operation.invoke(next, it.next());
                this.L$0 = hVar;
                this.L$1 = it;
                this.L$2 = next;
                this.label = 2;
                if (hVar.yield(next, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(kotlin.sequences.h hVar, jc.c<? super kotlin.m> cVar) {
            return ((C41151) create(hVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", f = "_Sequences.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {2509, 2513}, m = "invokeSuspend", n = {"$this$sequence", "iterator", "accumulator", "$this$sequence", "iterator", "accumulator", "index"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0"})
    static final class C41161 extends RestrictedSuspendLambda implements oc.p {
        final /* synthetic */ oc.q $operation;
        final /* synthetic */ kotlin.sequences.f $this_runningReduceIndexed;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C41161(kotlin.sequences.f fVar, oc.q qVar, jc.c cVar) {
            super(2, cVar);
            this.$this_runningReduceIndexed = fVar;
            this.$operation = qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            C41161 c41161 = new C41161(this.$this_runningReduceIndexed, this.$operation, cVar);
            c41161.L$0 = obj;
            return c41161;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Iterator<Object> it;
            Object next;
            kotlin.sequences.h hVar = (kotlin.sequences.h) this.L$0;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            int i11 = 1;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                it = this.$this_runningReduceIndexed.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    this.L$0 = hVar;
                    this.L$1 = it;
                    this.L$2 = next;
                    this.label = 1;
                    if (hVar.yield(next, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return kotlin.m.f77947a;
            }
            if (i10 == 1) {
                next = this.L$2;
                it = (Iterator) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i12 = this.I$0;
                Object obj2 = this.L$2;
                it = (Iterator) this.L$1;
                ResultKt.throwOnFailure(obj);
                i11 = i12;
                next = obj2;
            }
            while (it.hasNext()) {
                oc.q qVar = this.$operation;
                int i13 = i11 + 1;
                if (i11 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                Object objInvoke = qVar.invoke(Boxing.boxInt(i11), next, it.next());
                this.L$0 = hVar;
                this.L$1 = it;
                this.L$2 = objInvoke;
                this.I$0 = i13;
                this.label = 2;
                if (hVar.yield(objInvoke, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                next = objInvoke;
                i11 = i13;
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(kotlin.sequences.h hVar, jc.c<? super kotlin.m> cVar) {
            return ((C41161) create(hVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2", f = "_Sequences.kt", i = {0, 0, 0, 0}, l = {2979}, m = "invokeSuspend", n = {"$this$result", "iterator", "current", "next"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C41172 extends RestrictedSuspendLambda implements oc.p {
        final /* synthetic */ kotlin.sequences.f $this_zipWithNext;
        final /* synthetic */ oc.p $transform;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C41172(kotlin.sequences.f fVar, oc.p pVar, jc.c cVar) {
            super(2, cVar);
            this.$this_zipWithNext = fVar;
            this.$transform = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            C41172 c41172 = new C41172(this.$this_zipWithNext, this.$transform, cVar);
            c41172.L$0 = obj;
            return c41172;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            Iterator<Object> it;
            kotlin.sequences.h hVar = (kotlin.sequences.h) this.L$0;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Iterator<Object> it2 = this.$this_zipWithNext.iterator();
                if (!it2.hasNext()) {
                    return kotlin.m.f77947a;
                }
                next = it2.next();
                it = it2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                next = this.L$3;
                it = (Iterator) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                Object next2 = it.next();
                Object objInvoke = this.$transform.invoke(next, next2);
                this.L$0 = hVar;
                this.L$1 = it;
                this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                this.L$3 = next2;
                this.label = 1;
                if (hVar.yield(objInvoke, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                next = next2;
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(kotlin.sequences.h hVar, jc.c<? super kotlin.m> cVar) {
            return ((C41172) create(hVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object A(IndexedValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(Object obj) {
        return obj == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object C(oc.l lVar, Object obj) {
        lVar.invoke(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object D(oc.p pVar, int i10, Object obj) {
        pVar.invoke(Integer.valueOf(i10), obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object E(kotlin.sequences.f fVar, Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new IllegalArgumentException("null element found in " + fVar + '.');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair F(Object obj, Object obj2) {
        return TuplesKt.to(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair G(Object obj, Object obj2) {
        return TuplesKt.to(obj, obj2);
    }

    public static final <T> boolean all(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            if (!((Boolean) predicate.invoke(it.next())).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean any(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return fVar.iterator().hasNext();
    }

    @NotNull
    public static <T> Iterable<T> asIterable(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return new a(fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T, K, V> Map<K, V> associate(@NotNull kotlin.sequences.f fVar, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) transform.invoke(it.next());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T, K> Map<K, T> associateBy(@NotNull kotlin.sequences.f fVar, @NotNull oc.l keySelector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : fVar) {
            linkedHashMap.put(keySelector.invoke(obj), obj);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T, K, M extends Map<? super K, ? super T>> M associateByTo(@NotNull kotlin.sequences.f fVar, @NotNull M destination, @NotNull oc.l keySelector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        for (Object obj : fVar) {
            destination.put(keySelector.invoke(obj), obj);
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateTo(@NotNull kotlin.sequences.f fVar, @NotNull M destination, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) transform.invoke(it.next());
            destination.put(pair.getFirst(), pair.getSecond());
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <K, V> Map<K, V> associateWith(@NotNull kotlin.sequences.f fVar, @NotNull oc.l valueSelector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : fVar) {
            linkedHashMap.put(obj, valueSelector.invoke(obj));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <K, V, M extends Map<? super K, ? super V>> M associateWithTo(@NotNull kotlin.sequences.f fVar, @NotNull M destination, @NotNull oc.l valueSelector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(valueSelector, "valueSelector");
        for (Object obj : fVar) {
            destination.put(obj, valueSelector.invoke(obj));
        }
        return destination;
    }

    public static final double averageOfByte(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        double dByteValue = 0.0d;
        int i10 = 0;
        while (it.hasNext()) {
            dByteValue += (double) ((Number) it.next()).byteValue();
            i10++;
            if (i10 < 0) {
                kotlin.collections.b0.throwCountOverflow();
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return dByteValue / ((double) i10);
    }

    public static final double averageOfDouble(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        double dDoubleValue = 0.0d;
        int i10 = 0;
        while (it.hasNext()) {
            dDoubleValue += ((Number) it.next()).doubleValue();
            i10++;
            if (i10 < 0) {
                kotlin.collections.b0.throwCountOverflow();
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return dDoubleValue / ((double) i10);
    }

    public static final double averageOfFloat(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        double dFloatValue = 0.0d;
        int i10 = 0;
        while (it.hasNext()) {
            dFloatValue += (double) ((Number) it.next()).floatValue();
            i10++;
            if (i10 < 0) {
                kotlin.collections.b0.throwCountOverflow();
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i10);
    }

    public static final double averageOfInt(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        double dIntValue = 0.0d;
        int i10 = 0;
        while (it.hasNext()) {
            dIntValue += (double) ((Number) it.next()).intValue();
            i10++;
            if (i10 < 0) {
                kotlin.collections.b0.throwCountOverflow();
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return dIntValue / ((double) i10);
    }

    public static final double averageOfLong(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        double dLongValue = 0.0d;
        int i10 = 0;
        while (it.hasNext()) {
            dLongValue += ((Number) it.next()).longValue();
            i10++;
            if (i10 < 0) {
                kotlin.collections.b0.throwCountOverflow();
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return dLongValue / ((double) i10);
    }

    public static final double averageOfShort(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        double dShortValue = 0.0d;
        int i10 = 0;
        while (it.hasNext()) {
            dShortValue += (double) ((Number) it.next()).shortValue();
            i10++;
            if (i10 < 0) {
                kotlin.collections.b0.throwCountOverflow();
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return dShortValue / ((double) i10);
    }

    @NotNull
    public static final <T> kotlin.sequences.f chunked(@NotNull kotlin.sequences.f fVar, int i10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return windowed(fVar, i10, i10, true);
    }

    public static <T> boolean contains(@NotNull kotlin.sequences.f fVar, T t10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return indexOf(fVar, t10) >= 0;
    }

    public static <T> int count(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                kotlin.collections.b0.throwCountOverflow();
            }
        }
        return i10;
    }

    @NotNull
    public static <T> kotlin.sequences.f distinct(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return distinctBy(fVar, new oc.l() { // from class: kotlin.sequences.z
            @Override // oc.l
            public final Object invoke(Object obj) {
                return SequencesKt___SequencesKt.x(obj);
            }
        });
    }

    @NotNull
    public static final <T, K> kotlin.sequences.f distinctBy(@NotNull kotlin.sequences.f fVar, @NotNull oc.l selector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        return new kotlin.sequences.c(fVar, selector);
    }

    @NotNull
    public static <T> kotlin.sequences.f drop(@NotNull kotlin.sequences.f fVar, int i10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (i10 >= 0) {
            return i10 == 0 ? fVar : fVar instanceof kotlin.sequences.d ? ((kotlin.sequences.d) fVar).drop(i10) : new DropSequence(fVar, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    public static final <T> kotlin.sequences.f dropWhile(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new DropWhileSequence(fVar, predicate);
    }

    public static final <T> T elementAt(@NotNull kotlin.sequences.f fVar, final int i10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return (T) elementAtOrElse(fVar, i10, new oc.l() { // from class: kotlin.sequences.v
            @Override // oc.l
            public final Object invoke(Object obj) {
                return SequencesKt___SequencesKt.y(i10, ((Integer) obj).intValue());
            }
        });
    }

    public static final <T> T elementAtOrElse(@NotNull kotlin.sequences.f fVar, int i10, @NotNull oc.l defaultValue) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (i10 < 0) {
            return (T) defaultValue.invoke(Integer.valueOf(i10));
        }
        Iterator<Object> it = fVar.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            T t10 = (T) it.next();
            int i12 = i11 + 1;
            if (i10 == i11) {
                return t10;
            }
            i11 = i12;
        }
        return (T) defaultValue.invoke(Integer.valueOf(i10));
    }

    @Nullable
    public static final <T> T elementAtOrNull(@NotNull kotlin.sequences.f fVar, int i10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (i10 < 0) {
            return null;
        }
        Iterator<Object> it = fVar.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            T t10 = (T) it.next();
            int i12 = i11 + 1;
            if (i10 == i11) {
                return t10;
            }
            i11 = i12;
        }
        return null;
    }

    @NotNull
    public static <T> kotlin.sequences.f filter(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new FilteringSequence(fVar, true, predicate);
    }

    @NotNull
    public static final <T> kotlin.sequences.f filterIndexed(@NotNull kotlin.sequences.f fVar, @NotNull final oc.p predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new TransformingSequence(new FilteringSequence(new IndexingSequence(fVar), true, new oc.l() { // from class: kotlin.sequences.s
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SequencesKt___SequencesKt.z(predicate, (IndexedValue) obj));
            }
        }), new oc.l() { // from class: kotlin.sequences.t
            @Override // oc.l
            public final Object invoke(Object obj) {
                return SequencesKt___SequencesKt.A((IndexedValue) obj);
            }
        });
    }

    @NotNull
    public static final <T, C extends Collection<? super T>> C filterIndexedTo(@NotNull kotlin.sequences.f fVar, @NotNull C destination, @NotNull oc.p predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int i10 = 0;
        for (Object obj : fVar) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            if (((Boolean) predicate.invoke(Integer.valueOf(i10), obj)).booleanValue()) {
                destination.add(obj);
            }
            i10 = i11;
        }
        return destination;
    }

    public static final /* synthetic */ <R> kotlin.sequences.f filterIsInstance(kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.needClassReification();
        kotlin.sequences.f fVarFilter = kotlin.sequences.i.filter(fVar, b.f78076a);
        Intrinsics.checkNotNull(fVarFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return fVarFilter;
    }

    public static final /* synthetic */ <R, C extends Collection<? super R>> C filterIsInstanceTo(kotlin.sequences.f fVar, C destination) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        for (Object obj : fVar) {
            Intrinsics.reifiedOperationMarker(3, "R");
            if (obj != null) {
                destination.add(obj);
            }
        }
        return destination;
    }

    @NotNull
    public static <T> kotlin.sequences.f filterNot(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new FilteringSequence(fVar, false, predicate);
    }

    @NotNull
    public static final <T> kotlin.sequences.f filterNotNull(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        kotlin.sequences.f fVarFilterNot = kotlin.sequences.i.filterNot(fVar, new oc.l() { // from class: kotlin.sequences.w
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SequencesKt___SequencesKt.B(obj));
            }
        });
        Intrinsics.checkNotNull(fVarFilterNot, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return fVarFilterNot;
    }

    @NotNull
    public static final <C extends Collection<? super T>, T> C filterNotNullTo(@NotNull kotlin.sequences.f fVar, @NotNull C destination) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        for (Object obj : fVar) {
            if (obj != null) {
                destination.add(obj);
            }
        }
        return destination;
    }

    @NotNull
    public static final <T, C extends Collection<? super T>> C filterNotTo(@NotNull kotlin.sequences.f fVar, @NotNull C destination, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (Object obj : fVar) {
            if (!((Boolean) predicate.invoke(obj)).booleanValue()) {
                destination.add(obj);
            }
        }
        return destination;
    }

    @NotNull
    public static final <T, C extends Collection<? super T>> C filterTo(@NotNull kotlin.sequences.f fVar, @NotNull C destination, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (Object obj : fVar) {
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                destination.add(obj);
            }
        }
        return destination;
    }

    public static final <T> T first(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (it.hasNext()) {
            return (T) it.next();
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    @Nullable
    public static <T> T firstOrNull(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (it.hasNext()) {
            return (T) it.next();
        }
        return null;
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f flatMap(@NotNull kotlin.sequences.f fVar, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new FlatteningSequence(fVar, transform, AnonymousClass2.f78086e);
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f flatMapIndexedIterable(@NotNull kotlin.sequences.f fVar, @NotNull oc.p transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return SequencesKt__SequencesKt.flatMapIndexed(fVar, transform, SequencesKt___SequencesKt$flatMapIndexed$1.f78087e);
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f flatMapIndexedSequence(@NotNull kotlin.sequences.f fVar, @NotNull oc.p transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return SequencesKt__SequencesKt.flatMapIndexed(fVar, transform, SequencesKt___SequencesKt$flatMapIndexed$2.f78088e);
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f flatMapIterable(@NotNull kotlin.sequences.f fVar, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new FlatteningSequence(fVar, transform, AnonymousClass1.f78085e);
    }

    @NotNull
    public static final <T, R, C extends Collection<? super R>> C flatMapIterableTo(@NotNull kotlin.sequences.f fVar, @NotNull C destination, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            kotlin.collections.b0.addAll(destination, (Iterable) transform.invoke(it.next()));
        }
        return destination;
    }

    @NotNull
    public static final <T, R, C extends Collection<? super R>> C flatMapTo(@NotNull kotlin.sequences.f fVar, @NotNull C destination, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            kotlin.collections.b0.addAll(destination, (kotlin.sequences.f) transform.invoke(it.next()));
        }
        return destination;
    }

    public static final <T, R> R fold(@NotNull kotlin.sequences.f fVar, R r10, @NotNull oc.p operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            r10 = (R) operation.invoke(r10, it.next());
        }
        return r10;
    }

    public static final <T, R> R foldIndexed(@NotNull kotlin.sequences.f fVar, R r10, @NotNull oc.q operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        int i10 = 0;
        for (Object obj : fVar) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            r10 = (R) operation.invoke(Integer.valueOf(i10), r10, obj);
            i10 = i11;
        }
        return r10;
    }

    public static final <T> void forEach(@NotNull kotlin.sequences.f fVar, @NotNull oc.l action) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            action.invoke(it.next());
        }
    }

    public static final <T> void forEachIndexed(@NotNull kotlin.sequences.f fVar, @NotNull oc.p action) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int i10 = 0;
        for (Object obj : fVar) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            action.invoke(Integer.valueOf(i10), obj);
            i10 = i11;
        }
    }

    @NotNull
    public static final <T, K> Map<K, List<T>> groupBy(@NotNull kotlin.sequences.f fVar, @NotNull oc.l keySelector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : fVar) {
            Object objInvoke = keySelector.invoke(obj);
            Object arrayList = linkedHashMap.get(objInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(objInvoke, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }

    @NotNull
    public static final <T, K, M extends Map<? super K, List<T>>> M groupByTo(@NotNull kotlin.sequences.f fVar, @NotNull M destination, @NotNull oc.l keySelector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        for (Object obj : fVar) {
            Object objInvoke = keySelector.invoke(obj);
            Object arrayList = destination.get(objInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(objInvoke, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return destination;
    }

    @NotNull
    public static final <T, K> h0 groupingBy(@NotNull kotlin.sequences.f fVar, @NotNull oc.l keySelector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        return new c(fVar, keySelector);
    }

    public static final <T> int indexOf(@NotNull kotlin.sequences.f fVar, T t10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        int i10 = 0;
        for (Object obj : fVar) {
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(t10, obj)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final <T> int indexOfFirst(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int i10 = 0;
        for (Object obj : fVar) {
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final <T> int indexOfLast(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int i10 = -1;
        int i11 = 0;
        for (Object obj : fVar) {
            if (i11 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                i10 = i11;
            }
            i11++;
        }
        return i10;
    }

    @NotNull
    public static final <T, A extends Appendable> A joinTo(@NotNull kotlin.sequences.f fVar, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i10, @NotNull CharSequence truncated, @Nullable oc.l lVar) throws IOException {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (Object obj : fVar) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            kotlin.text.j.appendElement(buffer, obj, lVar);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    @NotNull
    public static final <T> String joinToString(@NotNull kotlin.sequences.f fVar, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i10, @NotNull CharSequence truncated, @Nullable oc.l lVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        return ((StringBuilder) joinTo(fVar, new StringBuilder(), separator, prefix, postfix, i10, truncated, lVar)).toString();
    }

    public static /* synthetic */ String joinToString$default(kotlin.sequences.f fVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, oc.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i11 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i11 & 4) == 0 ? charSequence3 : "";
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        return joinToString(fVar, charSequence, charSequence5, charSequence6, i12, charSequence7, lVar);
    }

    public static <T> T last(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T t10 = (T) it.next();
        while (it.hasNext()) {
            t10 = (T) it.next();
        }
        return t10;
    }

    public static final <T> int lastIndexOf(@NotNull kotlin.sequences.f fVar, T t10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        int i10 = -1;
        int i11 = 0;
        for (Object obj : fVar) {
            if (i11 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(t10, obj)) {
                i10 = i11;
            }
            i11++;
        }
        return i10;
    }

    @Nullable
    public static final <T> T lastOrNull(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t10 = (T) it.next();
        while (it.hasNext()) {
            t10 = (T) it.next();
        }
        return t10;
    }

    @NotNull
    public static <T, R> kotlin.sequences.f map(@NotNull kotlin.sequences.f fVar, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new TransformingSequence(fVar, transform);
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f mapIndexed(@NotNull kotlin.sequences.f fVar, @NotNull oc.p transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new TransformingIndexedSequence(fVar, transform);
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f mapIndexedNotNull(@NotNull kotlin.sequences.f fVar, @NotNull oc.p transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return filterNotNull(new TransformingIndexedSequence(fVar, transform));
    }

    @NotNull
    public static final <T, R, C extends Collection<? super R>> C mapIndexedNotNullTo(@NotNull kotlin.sequences.f fVar, @NotNull C destination, @NotNull oc.p transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int i10 = 0;
        for (Object obj : fVar) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            Object objInvoke = transform.invoke(Integer.valueOf(i10), obj);
            if (objInvoke != null) {
                destination.add(objInvoke);
            }
            i10 = i11;
        }
        return destination;
    }

    @NotNull
    public static final <T, R, C extends Collection<? super R>> C mapIndexedTo(@NotNull kotlin.sequences.f fVar, @NotNull C destination, @NotNull oc.p transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        int i10 = 0;
        for (Object obj : fVar) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            destination.add(transform.invoke(Integer.valueOf(i10), obj));
            i10 = i11;
        }
        return destination;
    }

    @NotNull
    public static <T, R> kotlin.sequences.f mapNotNull(@NotNull kotlin.sequences.f fVar, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return filterNotNull(new TransformingSequence(fVar, transform));
    }

    @NotNull
    public static final <T, R, C extends Collection<? super R>> C mapNotNullTo(@NotNull kotlin.sequences.f fVar, @NotNull C destination, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            Object objInvoke = transform.invoke(it.next());
            if (objInvoke != null) {
                destination.add(objInvoke);
            }
        }
        return destination;
    }

    @NotNull
    public static final <T, R, C extends Collection<? super R>> C mapTo(@NotNull kotlin.sequences.f fVar, @NotNull C destination, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(transform, "transform");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            destination.add(transform.invoke(it.next()));
        }
        return destination;
    }

    @Nullable
    public static final <T, R extends Comparable<? super R>> T maxByOrNull(@NotNull kotlin.sequences.f fVar, @NotNull oc.l selector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t10 = (T) it.next();
        if (!it.hasNext()) {
            return t10;
        }
        Comparable comparable = (Comparable) selector.invoke(t10);
        do {
            Object next = it.next();
            Comparable comparable2 = (Comparable) selector.invoke(next);
            if (comparable.compareTo(comparable2) < 0) {
                t10 = (T) next;
                comparable = comparable2;
            }
        } while (it.hasNext());
        return t10;
    }

    public static final <T, R extends Comparable<? super R>> T maxByOrThrow(@NotNull kotlin.sequences.f fVar, @NotNull oc.l selector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T t10 = (T) it.next();
        if (!it.hasNext()) {
            return t10;
        }
        Comparable comparable = (Comparable) selector.invoke(t10);
        do {
            Object next = it.next();
            Comparable comparable2 = (Comparable) selector.invoke(next);
            if (comparable.compareTo(comparable2) < 0) {
                t10 = (T) next;
                comparable = comparable2;
            }
        } while (it.hasNext());
        return t10;
    }

    @Nullable
    /* JADX INFO: renamed from: maxOrNull, reason: collision with other method in class */
    public static final Double m8679maxOrNull(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final double maxOrThrow(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @Nullable
    public static final <T> T maxWithOrNull(@NotNull kotlin.sequences.f fVar, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t10 = (T) it.next();
        while (it.hasNext()) {
            Object next = it.next();
            if (comparator.compare(t10, next) < 0) {
                t10 = (T) next;
            }
        }
        return t10;
    }

    public static final <T> T maxWithOrThrow(@NotNull kotlin.sequences.f fVar, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T t10 = (T) it.next();
        while (it.hasNext()) {
            Object next = it.next();
            if (comparator.compare(t10, next) < 0) {
                t10 = (T) next;
            }
        }
        return t10;
    }

    @Nullable
    public static final <T, R extends Comparable<? super R>> T minByOrNull(@NotNull kotlin.sequences.f fVar, @NotNull oc.l selector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t10 = (T) it.next();
        if (!it.hasNext()) {
            return t10;
        }
        Comparable comparable = (Comparable) selector.invoke(t10);
        do {
            Object next = it.next();
            Comparable comparable2 = (Comparable) selector.invoke(next);
            if (comparable.compareTo(comparable2) > 0) {
                t10 = (T) next;
                comparable = comparable2;
            }
        } while (it.hasNext());
        return t10;
    }

    public static final <T, R extends Comparable<? super R>> T minByOrThrow(@NotNull kotlin.sequences.f fVar, @NotNull oc.l selector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T t10 = (T) it.next();
        if (!it.hasNext()) {
            return t10;
        }
        Comparable comparable = (Comparable) selector.invoke(t10);
        do {
            Object next = it.next();
            Comparable comparable2 = (Comparable) selector.invoke(next);
            if (comparable.compareTo(comparable2) > 0) {
                t10 = (T) next;
                comparable = comparable2;
            }
        } while (it.hasNext());
        return t10;
    }

    @Nullable
    /* JADX INFO: renamed from: minOrNull, reason: collision with other method in class */
    public static final Double m8683minOrNull(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final double minOrThrow(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @Nullable
    public static final <T> T minWithOrNull(@NotNull kotlin.sequences.f fVar, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t10 = (T) it.next();
        while (it.hasNext()) {
            Object next = it.next();
            if (comparator.compare(t10, next) > 0) {
                t10 = (T) next;
            }
        }
        return t10;
    }

    public static final <T> T minWithOrThrow(@NotNull kotlin.sequences.f fVar, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T t10 = (T) it.next();
        while (it.hasNext()) {
            Object next = it.next();
            if (comparator.compare(t10, next) > 0) {
                t10 = (T) next;
            }
        }
        return t10;
    }

    @NotNull
    public static final <T> kotlin.sequences.f minus(@NotNull kotlin.sequences.f fVar, T t10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return new d(fVar, t10);
    }

    public static final <T> boolean none(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return !fVar.iterator().hasNext();
    }

    @NotNull
    public static final <T> kotlin.sequences.f onEach(@NotNull kotlin.sequences.f fVar, @NotNull final oc.l action) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        return kotlin.sequences.i.map(fVar, new oc.l() { // from class: kotlin.sequences.x
            @Override // oc.l
            public final Object invoke(Object obj) {
                return SequencesKt___SequencesKt.C(action, obj);
            }
        });
    }

    @NotNull
    public static final <T> kotlin.sequences.f onEachIndexed(@NotNull kotlin.sequences.f fVar, @NotNull final oc.p action) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        return mapIndexed(fVar, new oc.p() { // from class: kotlin.sequences.y
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return SequencesKt___SequencesKt.D(action, ((Integer) obj).intValue(), obj2);
            }
        });
    }

    @NotNull
    public static final <T> Pair<List<T>, List<T>> partition(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : fVar) {
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    @NotNull
    public static final <T> kotlin.sequences.f plus(@NotNull kotlin.sequences.f fVar, T t10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return SequencesKt__SequencesKt.flatten(kotlin.sequences.i.sequenceOf((Object[]) new kotlin.sequences.f[]{fVar, kotlin.sequences.i.sequenceOf(t10)}));
    }

    public static final <S, T extends S> S reduce(@NotNull kotlin.sequences.f fVar, @NotNull oc.p operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty sequence can't be reduced.");
        }
        S s10 = (S) it.next();
        while (it.hasNext()) {
            s10 = (S) operation.invoke(s10, it.next());
        }
        return s10;
    }

    public static final <S, T extends S> S reduceIndexed(@NotNull kotlin.sequences.f fVar, @NotNull oc.q operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty sequence can't be reduced.");
        }
        S s10 = (S) it.next();
        int i10 = 1;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            s10 = (S) operation.invoke(Integer.valueOf(i10), s10, it.next());
            i10 = i11;
        }
        return s10;
    }

    @Nullable
    public static final <S, T extends S> S reduceIndexedOrNull(@NotNull kotlin.sequences.f fVar, @NotNull oc.q operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S s10 = (S) it.next();
        int i10 = 1;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            s10 = (S) operation.invoke(Integer.valueOf(i10), s10, it.next());
            i10 = i11;
        }
        return s10;
    }

    @Nullable
    public static final <S, T extends S> S reduceOrNull(@NotNull kotlin.sequences.f fVar, @NotNull oc.p operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S s10 = (S) it.next();
        while (it.hasNext()) {
            s10 = (S) operation.invoke(s10, it.next());
        }
        return s10;
    }

    @NotNull
    public static final <T> kotlin.sequences.f requireNoNulls(@NotNull final kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return kotlin.sequences.i.map(fVar, new oc.l() { // from class: kotlin.sequences.r
            @Override // oc.l
            public final Object invoke(Object obj) {
                return SequencesKt___SequencesKt.E(fVar, obj);
            }
        });
    }

    @NotNull
    public static <T, R> kotlin.sequences.f runningFold(@NotNull kotlin.sequences.f fVar, R r10, @NotNull oc.p operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        return kotlin.sequences.i.sequence(new C41131(r10, fVar, operation, null));
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f runningFoldIndexed(@NotNull kotlin.sequences.f fVar, R r10, @NotNull oc.q operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        return kotlin.sequences.i.sequence(new C41141(r10, fVar, operation, null));
    }

    @NotNull
    public static final <S, T extends S> kotlin.sequences.f runningReduce(@NotNull kotlin.sequences.f fVar, @NotNull oc.p operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        return kotlin.sequences.i.sequence(new C41151(fVar, operation, null));
    }

    @NotNull
    public static final <S, T extends S> kotlin.sequences.f runningReduceIndexed(@NotNull kotlin.sequences.f fVar, @NotNull oc.q operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        return kotlin.sequences.i.sequence(new C41161(fVar, operation, null));
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f scan(@NotNull kotlin.sequences.f fVar, R r10, @NotNull oc.p operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        return kotlin.sequences.i.runningFold(fVar, r10, operation);
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f scanIndexed(@NotNull kotlin.sequences.f fVar, R r10, @NotNull oc.q operation) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        return runningFoldIndexed(fVar, r10, operation);
    }

    public static final <T> T single(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T t10 = (T) it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Sequence has more than one element.");
        }
        return t10;
    }

    @Nullable
    public static final <T> T singleOrNull(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t10 = (T) it.next();
        if (it.hasNext()) {
            return null;
        }
        return t10;
    }

    @NotNull
    public static final <T extends Comparable<? super T>> kotlin.sequences.f sorted(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return new h(fVar);
    }

    @NotNull
    public static final <T, R extends Comparable<? super R>> kotlin.sequences.f sortedBy(@NotNull kotlin.sequences.f fVar, @NotNull oc.l selector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        return kotlin.sequences.i.sortedWith(fVar, new kotlin.comparisons.g(selector));
    }

    @NotNull
    public static final <T, R extends Comparable<? super R>> kotlin.sequences.f sortedByDescending(@NotNull kotlin.sequences.f fVar, @NotNull oc.l selector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        return kotlin.sequences.i.sortedWith(fVar, new kotlin.comparisons.h(selector));
    }

    @NotNull
    public static final <T extends Comparable<? super T>> kotlin.sequences.f sortedDescending(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return kotlin.sequences.i.sortedWith(fVar, kotlin.comparisons.a.reverseOrder());
    }

    @NotNull
    public static <T> kotlin.sequences.f sortedWith(@NotNull kotlin.sequences.f fVar, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return new i(fVar, comparator);
    }

    public static final <T> int sumBy(@NotNull kotlin.sequences.f fVar, @NotNull oc.l selector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Iterator<Object> it = fVar.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) selector.invoke(it.next())).intValue();
        }
        return iIntValue;
    }

    public static final <T> double sumByDouble(@NotNull kotlin.sequences.f fVar, @NotNull oc.l selector) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Iterator<Object> it = fVar.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += ((Number) selector.invoke(it.next())).doubleValue();
        }
        return dDoubleValue;
    }

    public static final int sumOfByte(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        int iByteValue = 0;
        while (it.hasNext()) {
            iByteValue += ((Number) it.next()).byteValue();
        }
        return iByteValue;
    }

    public static final double sumOfDouble(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += ((Number) it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    public static final float sumOfFloat(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += ((Number) it.next()).floatValue();
        }
        return fFloatValue;
    }

    public static final int sumOfInt(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) it.next()).intValue();
        }
        return iIntValue;
    }

    public static long sumOfLong(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += ((Number) it.next()).longValue();
        }
        return jLongValue;
    }

    public static final int sumOfShort(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        int iShortValue = 0;
        while (it.hasNext()) {
            iShortValue += ((Number) it.next()).shortValue();
        }
        return iShortValue;
    }

    @NotNull
    public static <T> kotlin.sequences.f take(@NotNull kotlin.sequences.f fVar, int i10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (i10 >= 0) {
            return i10 == 0 ? kotlin.sequences.i.emptySequence() : fVar instanceof kotlin.sequences.d ? ((kotlin.sequences.d) fVar).take(i10) : new TakeSequence(fVar, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    @NotNull
    public static final <T> kotlin.sequences.f takeWhile(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return new TakeWhileSequence(fVar, predicate);
    }

    @NotNull
    public static final <T, C extends Collection<? super T>> C toCollection(@NotNull kotlin.sequences.f fVar, @NotNull C destination) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    @NotNull
    public static final <T> HashSet<T> toHashSet(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return (HashSet) toCollection(fVar, new HashSet());
    }

    @NotNull
    public static <T> List<T> toList(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return kotlin.collections.b0.emptyList();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return kotlin.collections.b0.listOf(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @NotNull
    public static final <T> List<T> toMutableList(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return (List) toCollection(fVar, new ArrayList());
    }

    @NotNull
    public static final <T> Set<T> toMutableSet(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    @NotNull
    public static <T> Set<T> toSet(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return s0.emptySet();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return s0.setOf(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    @NotNull
    public static final <T> kotlin.sequences.f windowed(@NotNull kotlin.sequences.f fVar, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return SlidingWindowKt.windowedSequence(fVar, i10, i11, z10, false);
    }

    public static /* synthetic */ kotlin.sequences.f windowed$default(kotlin.sequences.f fVar, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 1;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        return windowed(fVar, i10, i11, z10);
    }

    @NotNull
    public static final <T> kotlin.sequences.f withIndex(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return new IndexingSequence(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object x(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object y(int i10, int i11) {
        throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + i10 + '.');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(oc.p pVar, IndexedValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((Boolean) pVar.invoke(Integer.valueOf(it.getIndex()), it.getValue())).booleanValue();
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f zip(@NotNull kotlin.sequences.f fVar, @NotNull kotlin.sequences.f other) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return new MergingSequence(fVar, other, new oc.p() { // from class: kotlin.sequences.q
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return SequencesKt___SequencesKt.F(obj, obj2);
            }
        });
    }

    @NotNull
    public static final <T> kotlin.sequences.f zipWithNext(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return zipWithNext(fVar, new oc.p() { // from class: kotlin.sequences.u
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return SequencesKt___SequencesKt.G(obj, obj2);
            }
        });
    }

    public static final <T> boolean any(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            if (((Boolean) predicate.invoke(it.next())).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f chunked(@NotNull kotlin.sequences.f fVar, int i10, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return windowed(fVar, i10, i10, true, transform);
    }

    public static final <T> int count(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<Object> it = fVar.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((Boolean) predicate.invoke(it.next())).booleanValue() && (i10 = i10 + 1) < 0) {
                kotlin.collections.b0.throwCountOverflow();
            }
        }
        return i10;
    }

    @NotNull
    public static final <T> kotlin.sequences.f minus(@NotNull kotlin.sequences.f fVar, @NotNull T[] elements) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length == 0 ? fVar : new e(fVar, elements);
    }

    public static final <T> boolean none(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            if (((Boolean) predicate.invoke(it.next())).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static final <T> kotlin.sequences.f plus(@NotNull kotlin.sequences.f fVar, @NotNull T[] elements) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        return kotlin.sequences.i.plus(fVar, (Iterable) kotlin.collections.n.asList(elements));
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f windowed(@NotNull kotlin.sequences.f fVar, int i10, int i11, boolean z10, @NotNull oc.l transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return kotlin.sequences.i.map(SlidingWindowKt.windowedSequence(fVar, i10, i11, z10, true), transform);
    }

    public static /* synthetic */ kotlin.sequences.f windowed$default(kotlin.sequences.f fVar, int i10, int i11, boolean z10, oc.l lVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 1;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        return windowed(fVar, i10, i11, z10, lVar);
    }

    @NotNull
    public static final <T, R, V> kotlin.sequences.f zip(@NotNull kotlin.sequences.f fVar, @NotNull kotlin.sequences.f other, @NotNull oc.p transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new MergingSequence(fVar, other, transform);
    }

    @NotNull
    public static final <T, R> kotlin.sequences.f zipWithNext(@NotNull kotlin.sequences.f fVar, @NotNull oc.p transform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return kotlin.sequences.i.sequence(new C41172(fVar, transform, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateByTo(@NotNull kotlin.sequences.f fVar, @NotNull M destination, @NotNull oc.l keySelector, @NotNull oc.l valueTransform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        for (Object obj : fVar) {
            destination.put(keySelector.invoke(obj), valueTransform.invoke(obj));
        }
        return destination;
    }

    @NotNull
    public static <T> kotlin.sequences.f plus(@NotNull kotlin.sequences.f fVar, @NotNull Iterable<? extends T> elements) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        return SequencesKt__SequencesKt.flatten(kotlin.sequences.i.sequenceOf((Object[]) new kotlin.sequences.f[]{fVar, kotlin.collections.b0.asSequence(elements)}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T, K, V> Map<K, V> associateBy(@NotNull kotlin.sequences.f fVar, @NotNull oc.l keySelector, @NotNull oc.l valueTransform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : fVar) {
            linkedHashMap.put(keySelector.invoke(obj), valueTransform.invoke(obj));
        }
        return linkedHashMap;
    }

    @Nullable
    public static final <T> T firstOrNull(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (((Boolean) predicate.invoke(t10)).booleanValue()) {
                return t10;
            }
        }
        return null;
    }

    @NotNull
    public static final <T> kotlin.sequences.f minus(@NotNull kotlin.sequences.f fVar, @NotNull Iterable<? extends T> elements) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        return new f(elements, fVar);
    }

    @NotNull
    public static final <T> kotlin.sequences.f plus(@NotNull kotlin.sequences.f fVar, @NotNull kotlin.sequences.f elements) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        return SequencesKt__SequencesKt.flatten(kotlin.sequences.i.sequenceOf((Object[]) new kotlin.sequences.f[]{fVar, elements}));
    }

    public static final <T> T first(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<Object> it = fVar.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (((Boolean) predicate.invoke(t10)).booleanValue()) {
                return t10;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    @NotNull
    public static final <T> kotlin.sequences.f minus(@NotNull kotlin.sequences.f fVar, @NotNull kotlin.sequences.f elements) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        return new g(elements, fVar);
    }

    @Nullable
    public static final <T> T singleOrNull(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        boolean z10 = false;
        T t10 = null;
        for (Object obj : fVar) {
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                if (z10) {
                    return null;
                }
                z10 = true;
                t10 = (T) obj;
            }
        }
        if (z10) {
            return t10;
        }
        return null;
    }

    @Nullable
    public static final <T> T lastOrNull(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        T t10 = null;
        for (Object obj : fVar) {
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                t10 = (T) obj;
            }
        }
        return t10;
    }

    public static final <T> T last(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        T t10 = null;
        boolean z10 = false;
        for (Object obj : fVar) {
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                z10 = true;
                t10 = (T) obj;
            }
        }
        if (z10) {
            return t10;
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public static final <T> T single(@NotNull kotlin.sequences.f fVar, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        T t10 = null;
        boolean z10 = false;
        for (Object obj : fVar) {
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                if (z10) {
                    throw new IllegalArgumentException("Sequence contains more than one matching element.");
                }
                z10 = true;
                t10 = (T) obj;
            }
        }
        if (z10) {
            return t10;
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T, K, V, M extends Map<? super K, List<V>>> M groupByTo(@NotNull kotlin.sequences.f fVar, @NotNull M destination, @NotNull oc.l keySelector, @NotNull oc.l valueTransform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        for (Object obj : fVar) {
            Object objInvoke = keySelector.invoke(obj);
            Object arrayList = destination.get(objInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(objInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(obj));
        }
        return destination;
    }

    @Nullable
    /* JADX INFO: renamed from: maxOrNull, reason: collision with other method in class */
    public static final Float m8680maxOrNull(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX INFO: renamed from: maxOrThrow, reason: collision with other method in class */
    public static final float m8681maxOrThrow(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @Nullable
    /* JADX INFO: renamed from: minOrNull, reason: collision with other method in class */
    public static final Float m8684minOrNull(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX INFO: renamed from: minOrThrow, reason: collision with other method in class */
    public static final float m8685minOrThrow(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T, K, V> Map<K, List<V>> groupBy(@NotNull kotlin.sequences.f fVar, @NotNull oc.l keySelector, @NotNull oc.l valueTransform) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        Intrinsics.checkNotNullParameter(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : fVar) {
            Object objInvoke = keySelector.invoke(obj);
            Object arrayList = linkedHashMap.get(objInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(objInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(obj));
        }
        return linkedHashMap;
    }

    @Nullable
    public static <T extends Comparable<? super T>> T maxOrNull(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t10 = (T) it.next();
        while (it.hasNext()) {
            Comparable comparable = (Comparable) it.next();
            if (t10.compareTo(comparable) < 0) {
                t10 = (T) comparable;
            }
        }
        return t10;
    }

    @NotNull
    /* JADX INFO: renamed from: maxOrThrow, reason: collision with other method in class */
    public static final <T extends Comparable<? super T>> T m8682maxOrThrow(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (it.hasNext()) {
            T t10 = (T) it.next();
            while (it.hasNext()) {
                Comparable comparable = (Comparable) it.next();
                if (t10.compareTo(comparable) < 0) {
                    t10 = (T) comparable;
                }
            }
            return t10;
        }
        throw new NoSuchElementException();
    }

    @Nullable
    public static final <T extends Comparable<? super T>> T minOrNull(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t10 = (T) it.next();
        while (it.hasNext()) {
            Comparable comparable = (Comparable) it.next();
            if (t10.compareTo(comparable) > 0) {
                t10 = (T) comparable;
            }
        }
        return t10;
    }

    @NotNull
    /* JADX INFO: renamed from: minOrThrow, reason: collision with other method in class */
    public static final <T extends Comparable<? super T>> T m8686minOrThrow(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        if (it.hasNext()) {
            T t10 = (T) it.next();
            while (it.hasNext()) {
                Comparable comparable = (Comparable) it.next();
                if (t10.compareTo(comparable) > 0) {
                    t10 = (T) comparable;
                }
            }
            return t10;
        }
        throw new NoSuchElementException();
    }
}
