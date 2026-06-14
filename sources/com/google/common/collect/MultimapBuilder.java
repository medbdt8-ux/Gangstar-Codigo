package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MultimapBuilder<K0, V0> {

    private static final class ArrayListSupplier<V> implements com.google.common.base.k, Serializable {
        private final int expectedValuesPerKey;

        ArrayListSupplier(int i10) {
            this.expectedValuesPerKey = l2.b(i10, "expectedValuesPerKey");
        }

        @Override // com.google.common.base.k
        public List<V> get() {
            return new ArrayList(this.expectedValuesPerKey);
        }
    }

    private static final class EnumSetSupplier<V extends Enum<V>> implements com.google.common.base.k, Serializable {
        private final Class<V> clazz;

        EnumSetSupplier(Class cls) {
            this.clazz = (Class) Preconditions.checkNotNull(cls);
        }

        @Override // com.google.common.base.k
        public Set<V> get() {
            return EnumSet.noneOf(this.clazz);
        }
    }

    private static final class HashSetSupplier<V> implements com.google.common.base.k, Serializable {
        private final int expectedValuesPerKey;

        HashSetSupplier(int i10) {
            this.expectedValuesPerKey = l2.b(i10, "expectedValuesPerKey");
        }

        @Override // com.google.common.base.k
        public Set<V> get() {
            return v4.e(this.expectedValuesPerKey);
        }
    }

    private static final class LinkedHashSetSupplier<V> implements com.google.common.base.k, Serializable {
        private final int expectedValuesPerKey;

        LinkedHashSetSupplier(int i10) {
            this.expectedValuesPerKey = l2.b(i10, "expectedValuesPerKey");
        }

        @Override // com.google.common.base.k
        public Set<V> get() {
            return v4.g(this.expectedValuesPerKey);
        }
    }

    private enum LinkedListSupplier implements com.google.common.base.k {
        INSTANCE;

        public static <V> com.google.common.base.k instance() {
            return INSTANCE;
        }

        @Override // com.google.common.base.k
        public List<?> get() {
            return new LinkedList();
        }
    }

    private static final class TreeSetSupplier<V> implements com.google.common.base.k, Serializable {
        private final Comparator<? super V> comparator;

        TreeSetSupplier(Comparator comparator) {
            this.comparator = (Comparator) Preconditions.checkNotNull(comparator);
        }

        @Override // com.google.common.base.k
        public SortedSet<V> get() {
            return new TreeSet(this.comparator);
        }
    }

    class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f26951a;

        a(int i10) {
            this.f26951a = i10;
        }

        @Override // com.google.common.collect.MultimapBuilder.f
        Map a() {
            return v4.d(this.f26951a);
        }
    }

    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f26952a;

        b(int i10) {
            this.f26952a = i10;
        }

        @Override // com.google.common.collect.MultimapBuilder.f
        Map a() {
            return v4.f(this.f26952a);
        }
    }

    class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f26953a;

        c(Comparator comparator) {
            this.f26953a = comparator;
        }

        @Override // com.google.common.collect.MultimapBuilder.f
        Map a() {
            return new TreeMap(this.f26953a);
        }
    }

    class d extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f26954a;

        d(Class cls) {
            this.f26954a = cls;
        }

        @Override // com.google.common.collect.MultimapBuilder.f
        Map a() {
            return new EnumMap(this.f26954a);
        }
    }

    public static abstract class f {

        class a extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f26955a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f26956b;

            a(f fVar, int i10) {
                this.f26955a = i10;
                this.f26956b = fVar;
            }

            @Override // com.google.common.collect.MultimapBuilder.e, com.google.common.collect.MultimapBuilder
            public <K, V> e4 build() {
                return Multimaps.newListMultimap(this.f26956b.a(), new ArrayListSupplier(this.f26955a));
            }
        }

        class b extends e {
            b() {
            }

            @Override // com.google.common.collect.MultimapBuilder.e, com.google.common.collect.MultimapBuilder
            public <K, V> e4 build() {
                return Multimaps.newListMultimap(f.this.a(), LinkedListSupplier.instance());
            }
        }

        class c extends g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f26958a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f26959b;

            c(f fVar, int i10) {
                this.f26958a = i10;
                this.f26959b = fVar;
            }

            @Override // com.google.common.collect.MultimapBuilder.g, com.google.common.collect.MultimapBuilder
            public <K, V> b5 build() {
                return Multimaps.newSetMultimap(this.f26959b.a(), new HashSetSupplier(this.f26958a));
            }
        }

        class d extends g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f26960a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f26961b;

            d(f fVar, int i10) {
                this.f26960a = i10;
                this.f26961b = fVar;
            }

            @Override // com.google.common.collect.MultimapBuilder.g, com.google.common.collect.MultimapBuilder
            public <K, V> b5 build() {
                return Multimaps.newSetMultimap(this.f26961b.a(), new LinkedHashSetSupplier(this.f26960a));
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.MultimapBuilder$f$f, reason: collision with other inner class name */
        class C0344f extends g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f26964a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f26965b;

            C0344f(f fVar, Class cls) {
                this.f26964a = cls;
                this.f26965b = fVar;
            }

            @Override // com.google.common.collect.MultimapBuilder.g, com.google.common.collect.MultimapBuilder
            public <K, V extends Enum<Object>> b5 build() {
                return Multimaps.newSetMultimap(this.f26965b.a(), new EnumSetSupplier(this.f26964a));
            }
        }

        f() {
        }

        abstract Map a();

        public e arrayListValues() {
            return arrayListValues(2);
        }

        public <V0 extends Enum<V0>> g enumSetValues(Class<V0> cls) {
            Preconditions.checkNotNull(cls, "valueClass");
            return new C0344f(this, cls);
        }

        public g hashSetValues() {
            return hashSetValues(2);
        }

        public g linkedHashSetValues() {
            return linkedHashSetValues(2);
        }

        public e linkedListValues() {
            return new b();
        }

        public h treeSetValues() {
            return treeSetValues(Ordering.natural());
        }

        class e extends h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Comparator f26962a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f26963b;

            e(f fVar, Comparator comparator) {
                this.f26962a = comparator;
                this.f26963b = fVar;
            }

            @Override // com.google.common.collect.MultimapBuilder.h, com.google.common.collect.MultimapBuilder.g, com.google.common.collect.MultimapBuilder
            public <K, V> h5 build() {
                return Multimaps.newSortedSetMultimap(this.f26963b.a(), new TreeSetSupplier(this.f26962a));
            }
        }

        public e arrayListValues(int i10) {
            l2.b(i10, "expectedValuesPerKey");
            return new a(this, i10);
        }

        public g hashSetValues(int i10) {
            l2.b(i10, "expectedValuesPerKey");
            return new c(this, i10);
        }

        public g linkedHashSetValues(int i10) {
            l2.b(i10, "expectedValuesPerKey");
            return new d(this, i10);
        }

        public <V0> h treeSetValues(Comparator<V0> comparator) {
            Preconditions.checkNotNull(comparator, "comparator");
            return new e(this, comparator);
        }
    }

    /* synthetic */ MultimapBuilder(a aVar) {
        this();
    }

    public static <K0 extends Enum<K0>> f enumKeys(Class<K0> cls) {
        Preconditions.checkNotNull(cls);
        return new d(cls);
    }

    public static f hashKeys() {
        return hashKeys(8);
    }

    public static f linkedHashKeys() {
        return linkedHashKeys(8);
    }

    public static f treeKeys() {
        return treeKeys(Ordering.natural());
    }

    public abstract <K extends K0, V extends V0> m4 build();

    public <K extends K0, V extends V0> m4 build(m4 m4Var) {
        m4 m4VarBuild = build();
        m4VarBuild.putAll(m4Var);
        return m4VarBuild;
    }

    public static abstract class e extends MultimapBuilder {
        e() {
            super(null);
        }

        @Override // com.google.common.collect.MultimapBuilder
        public abstract <K, V> e4 build();

        @Override // com.google.common.collect.MultimapBuilder
        public <K, V> e4 build(m4 m4Var) {
            return (e4) super.build(m4Var);
        }
    }

    public static abstract class g extends MultimapBuilder {
        g() {
            super(null);
        }

        @Override // com.google.common.collect.MultimapBuilder
        public abstract <K, V> b5 build();

        @Override // com.google.common.collect.MultimapBuilder
        public <K, V> b5 build(m4 m4Var) {
            return (b5) super.build(m4Var);
        }
    }

    private MultimapBuilder() {
    }

    public static f hashKeys(int i10) {
        l2.b(i10, "expectedKeys");
        return new a(i10);
    }

    public static f linkedHashKeys(int i10) {
        l2.b(i10, "expectedKeys");
        return new b(i10);
    }

    public static <K0> f treeKeys(Comparator<K0> comparator) {
        Preconditions.checkNotNull(comparator);
        return new c(comparator);
    }

    public static abstract class h extends g {
        h() {
        }

        @Override // com.google.common.collect.MultimapBuilder.g, com.google.common.collect.MultimapBuilder
        public abstract <K, V> h5 build();

        @Override // com.google.common.collect.MultimapBuilder.g, com.google.common.collect.MultimapBuilder
        public <K, V> h5 build(m4 m4Var) {
            return (h5) super.build(m4Var);
        }
    }
}
