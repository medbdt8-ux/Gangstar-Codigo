package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.Tables;
import com.google.common.collect.i5;
import com.google.common.collect.u5;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
abstract class u5 {

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f27410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i5 f27411b;

        private b() {
            this.f27410a = new ArrayList();
            this.f27411b = HashBasedTable.create();
        }

        b a(b bVar, BinaryOperator binaryOperator) {
            for (c cVar : bVar.f27410a) {
                b(cVar.getRowKey(), cVar.getColumnKey(), cVar.getValue(), binaryOperator);
            }
            return this;
        }

        void b(Object obj, Object obj2, Object obj3, BinaryOperator binaryOperator) {
            c cVar = (c) this.f27411b.get(obj, obj2);
            if (cVar != null) {
                cVar.a(obj3, binaryOperator);
                return;
            }
            c cVar2 = new c(obj, obj2, obj3);
            this.f27410a.add(cVar2);
            this.f27411b.put(obj, obj2, cVar2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public ImmutableTable c() {
            return ImmutableTable.l(this.f27410a);
        }
    }

    private static final class c extends Tables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f27412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f27413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f27414c;

        c(Object obj, Object obj2, Object obj3) {
            this.f27412a = Preconditions.checkNotNull(obj, "row");
            this.f27413b = Preconditions.checkNotNull(obj2, "column");
            this.f27414c = Preconditions.checkNotNull(obj3, "value");
        }

        void a(Object obj, BinaryOperator binaryOperator) {
            Preconditions.checkNotNull(obj, "value");
            this.f27414c = Preconditions.checkNotNull(binaryOperator.apply(this.f27414c, obj), "mergeFunction.apply");
        }

        @Override // com.google.common.collect.Tables.b, com.google.common.collect.i5.a
        public Object getColumnKey() {
            return this.f27413b;
        }

        @Override // com.google.common.collect.Tables.b, com.google.common.collect.i5.a
        public Object getRowKey() {
            return this.f27412a;
        }

        @Override // com.google.common.collect.Tables.b, com.google.common.collect.i5.a
        public Object getValue() {
            return this.f27414c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(Function function, Function function2, Function function3, ImmutableTable.a aVar, Object obj) {
        aVar.put(function.apply(obj), function2.apply(obj), function3.apply(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b j() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(Function function, Function function2, Function function3, BinaryOperator binaryOperator, b bVar, Object obj) {
        bVar.b(function.apply(obj), function2.apply(obj), function3.apply(obj), binaryOperator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b l(BinaryOperator binaryOperator, b bVar, b bVar2) {
        return bVar.a(bVar2, binaryOperator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object n(Object obj, Object obj2) {
        throw new IllegalStateException("Conflicting values " + obj + " and " + obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(Function function, Function function2, Function function3, BinaryOperator binaryOperator, i5 i5Var, Object obj) {
        q(i5Var, function.apply(obj), function2.apply(obj), function3.apply(obj), binaryOperator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i5 p(BinaryOperator binaryOperator, i5 i5Var, i5 i5Var2) {
        for (i5.a aVar : i5Var2.cellSet()) {
            q(i5Var, aVar.getRowKey(), aVar.getColumnKey(), aVar.getValue(), binaryOperator);
        }
        return i5Var;
    }

    private static void q(i5 i5Var, Object obj, Object obj2, Object obj3, BinaryOperator binaryOperator) {
        Preconditions.checkNotNull(obj3);
        Object obj4 = i5Var.get(obj, obj2);
        if (obj4 == null) {
            i5Var.put(obj, obj2, obj3);
            return;
        }
        Object objApply = binaryOperator.apply(obj4, obj3);
        if (objApply == null) {
            i5Var.remove(obj, obj2);
        } else {
            i5Var.put(obj, obj2, objApply);
        }
    }

    static Collector r(final Function function, final Function function2, final Function function3) {
        Preconditions.checkNotNull(function, "rowFunction");
        Preconditions.checkNotNull(function2, "columnFunction");
        Preconditions.checkNotNull(function3, "valueFunction");
        return Collector.of(new Supplier() { // from class: com.google.common.collect.r5
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ImmutableTable.a();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.s5
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                u5.i(function, function2, function3, (ImmutableTable.a) obj, obj2);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.t5
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableTable.a) obj).a((ImmutableTable.a) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.k5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableTable.a) obj).build();
            }
        }, new Collector.Characteristics[0]);
    }

    static Collector s(final Function function, final Function function2, final Function function3, final BinaryOperator binaryOperator) {
        Preconditions.checkNotNull(function, "rowFunction");
        Preconditions.checkNotNull(function2, "columnFunction");
        Preconditions.checkNotNull(function3, "valueFunction");
        Preconditions.checkNotNull(binaryOperator, "mergeFunction");
        return Collector.of(new Supplier() { // from class: com.google.common.collect.n5
            @Override // java.util.function.Supplier
            public final Object get() {
                return u5.j();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.o5
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                u5.k(function, function2, function3, binaryOperator, (u5.b) obj, obj2);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.p5
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return u5.l(binaryOperator, (u5.b) obj, (u5.b) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.q5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((u5.b) obj).c();
            }
        }, new Collector.Characteristics[0]);
    }

    static Collector t(final Function function, final Function function2, final Function function3, final BinaryOperator binaryOperator, Supplier supplier) {
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(function2);
        Preconditions.checkNotNull(function3);
        Preconditions.checkNotNull(binaryOperator);
        Preconditions.checkNotNull(supplier);
        return Collector.of(supplier, new BiConsumer() { // from class: com.google.common.collect.l5
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                u5.o(function, function2, function3, binaryOperator, (i5) obj, obj2);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.m5
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return u5.p(binaryOperator, (i5) obj, (i5) obj2);
            }
        }, new Collector.Characteristics[0]);
    }

    static Collector u(Function function, Function function2, Function function3, Supplier supplier) {
        return t(function, function2, function3, new BinaryOperator() { // from class: com.google.common.collect.j5
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return u5.n(obj, obj2);
            }
        }, supplier);
    }
}
