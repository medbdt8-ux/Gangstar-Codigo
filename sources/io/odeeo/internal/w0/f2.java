package io.odeeo.internal.w0;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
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

/* JADX INFO: loaded from: classes10.dex */
public abstract class f2<K0, V0> {

    public static class a extends k<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f75815a;

        public a(int i10) {
            this.f75815a = i10;
        }

        @Override // io.odeeo.internal.w0.f2.k
        public <K, V> Map<K, Collection<V>> a() {
            return r2.a(this.f75815a);
        }
    }

    public static class b extends k<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f75816a;

        public b(int i10) {
            this.f75816a = i10;
        }

        @Override // io.odeeo.internal.w0.f2.k
        public <K, V> Map<K, Collection<V>> a() {
            return r2.c(this.f75816a);
        }
    }

    public static class c extends k<K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Comparator f75817a;

        public c(Comparator comparator) {
            this.f75817a = comparator;
        }

        @Override // io.odeeo.internal.w0.f2.k
        public <K extends K0, V> Map<K, Collection<V>> a() {
            return new TreeMap(this.f75817a);
        }
    }

    public static class d extends k<K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Class f75818a;

        public d(Class cls) {
            this.f75818a = cls;
        }

        @Override // io.odeeo.internal.w0.f2.k
        public <K extends K0, V> Map<K, Collection<V>> a() {
            return new EnumMap(this.f75818a);
        }
    }

    public static final class e<V> implements io.odeeo.internal.v0.b0<List<V>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75819a;

        public e(int i10) {
            this.f75819a = r.a(i10, "expectedValuesPerKey");
        }

        @Override // io.odeeo.internal.v0.b0
        public List<V> get() {
            return new ArrayList(this.f75819a);
        }
    }

    public static final class f<V extends Enum<V>> implements io.odeeo.internal.v0.b0<Set<V>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<V> f75820a;

        public f(Class<V> cls) {
            this.f75820a = (Class) io.odeeo.internal.v0.u.checkNotNull(cls);
        }

        @Override // io.odeeo.internal.v0.b0
        public Set<V> get() {
            return EnumSet.noneOf(this.f75820a);
        }
    }

    public static final class g<V> implements io.odeeo.internal.v0.b0<Set<V>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75821a;

        public g(int i10) {
            this.f75821a = r.a(i10, "expectedValuesPerKey");
        }

        @Override // io.odeeo.internal.v0.b0
        public Set<V> get() {
            return r2.b(this.f75821a);
        }
    }

    public static final class h<V> implements io.odeeo.internal.v0.b0<Set<V>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75822a;

        public h(int i10) {
            this.f75822a = r.a(i10, "expectedValuesPerKey");
        }

        @Override // io.odeeo.internal.v0.b0
        public Set<V> get() {
            return r2.d(this.f75822a);
        }
    }

    public enum i implements io.odeeo.internal.v0.b0<List<Object>> {
        INSTANCE;

        public static <V> io.odeeo.internal.v0.b0<List<V>> instance() {
            return INSTANCE;
        }

        @Override // io.odeeo.internal.v0.b0
        public List<Object> get() {
            return new LinkedList();
        }
    }

    public static abstract class k<K0> {

        public class a extends j<K0, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f75825a;

            public a(int i10) {
                this.f75825a = i10;
            }

            @Override // io.odeeo.internal.w0.f2.j, io.odeeo.internal.w0.f2
            public <K extends K0, V> y1<K, V> build() {
                return g2.newListMultimap(k.this.a(), new e(this.f75825a));
            }
        }

        public class b extends j<K0, Object> {
            public b() {
            }

            @Override // io.odeeo.internal.w0.f2.j, io.odeeo.internal.w0.f2
            public <K extends K0, V> y1<K, V> build() {
                return g2.newListMultimap(k.this.a(), i.instance());
            }
        }

        public class c extends l<K0, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f75828a;

            public c(int i10) {
                this.f75828a = i10;
            }

            @Override // io.odeeo.internal.w0.f2.l, io.odeeo.internal.w0.f2
            public <K extends K0, V> d3<K, V> build() {
                return g2.newSetMultimap(k.this.a(), new g(this.f75828a));
            }
        }

        public class d extends l<K0, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f75830a;

            public d(int i10) {
                this.f75830a = i10;
            }

            @Override // io.odeeo.internal.w0.f2.l, io.odeeo.internal.w0.f2
            public <K extends K0, V> d3<K, V> build() {
                return g2.newSetMultimap(k.this.a(), new h(this.f75830a));
            }
        }

        public class f extends l<K0, V0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Class f75834a;

            public f(Class cls) {
                this.f75834a = cls;
            }

            @Override // io.odeeo.internal.w0.f2.l, io.odeeo.internal.w0.f2
            public <K extends K0, V extends V0> d3<K, V> build() {
                return g2.newSetMultimap(k.this.a(), new f(this.f75834a));
            }
        }

        public abstract <K extends K0, V> Map<K, Collection<V>> a();

        public j<K0, Object> arrayListValues() {
            return arrayListValues(2);
        }

        public <V0 extends Enum<V0>> l<K0, V0> enumSetValues(Class<V0> cls) {
            io.odeeo.internal.v0.u.checkNotNull(cls, "valueClass");
            return new f(cls);
        }

        public l<K0, Object> hashSetValues() {
            return hashSetValues(2);
        }

        public l<K0, Object> linkedHashSetValues() {
            return linkedHashSetValues(2);
        }

        public j<K0, Object> linkedListValues() {
            return new b();
        }

        public m<K0, Comparable> treeSetValues() {
            return treeSetValues(p2.natural());
        }

        public class e extends m<K0, V0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Comparator f75832a;

            public e(Comparator comparator) {
                this.f75832a = comparator;
            }

            @Override // io.odeeo.internal.w0.f2.m, io.odeeo.internal.w0.f2.l, io.odeeo.internal.w0.f2
            public <K extends K0, V extends V0> l3<K, V> build() {
                return g2.newSortedSetMultimap(k.this.a(), new n(this.f75832a));
            }
        }

        public j<K0, Object> arrayListValues(int i10) {
            r.a(i10, "expectedValuesPerKey");
            return new a(i10);
        }

        public l<K0, Object> hashSetValues(int i10) {
            r.a(i10, "expectedValuesPerKey");
            return new c(i10);
        }

        public l<K0, Object> linkedHashSetValues(int i10) {
            r.a(i10, "expectedValuesPerKey");
            return new d(i10);
        }

        public <V0> m<K0, V0> treeSetValues(Comparator<V0> comparator) {
            io.odeeo.internal.v0.u.checkNotNull(comparator, "comparator");
            return new e(comparator);
        }
    }

    public static final class n<V> implements io.odeeo.internal.v0.b0<SortedSet<V>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Comparator<? super V> f75836a;

        public n(Comparator<? super V> comparator) {
            this.f75836a = (Comparator) io.odeeo.internal.v0.u.checkNotNull(comparator);
        }

        @Override // io.odeeo.internal.v0.b0
        public SortedSet<V> get() {
            return new TreeSet(this.f75836a);
        }
    }

    public f2() {
    }

    public static <K0 extends Enum<K0>> k<K0> enumKeys(Class<K0> cls) {
        io.odeeo.internal.v0.u.checkNotNull(cls);
        return new d(cls);
    }

    public static k<Object> hashKeys() {
        return hashKeys(8);
    }

    public static k<Object> linkedHashKeys() {
        return linkedHashKeys(8);
    }

    public static k<Comparable> treeKeys() {
        return treeKeys(p2.natural());
    }

    public abstract <K extends K0, V extends V0> e2<K, V> build();

    public <K extends K0, V extends V0> e2<K, V> build(e2<? extends K, ? extends V> e2Var) {
        e2<K, V> e2VarBuild = build();
        e2VarBuild.putAll(e2Var);
        return e2VarBuild;
    }

    public static abstract class j<K0, V0> extends f2<K0, V0> {
        public j() {
            super(null);
        }

        @Override // io.odeeo.internal.w0.f2
        public abstract <K extends K0, V extends V0> y1<K, V> build();

        @Override // io.odeeo.internal.w0.f2
        public <K extends K0, V extends V0> y1<K, V> build(e2<? extends K, ? extends V> e2Var) {
            return (y1) super.build((e2) e2Var);
        }
    }

    public static abstract class l<K0, V0> extends f2<K0, V0> {
        public l() {
            super(null);
        }

        @Override // io.odeeo.internal.w0.f2
        public abstract <K extends K0, V extends V0> d3<K, V> build();

        @Override // io.odeeo.internal.w0.f2
        public <K extends K0, V extends V0> d3<K, V> build(e2<? extends K, ? extends V> e2Var) {
            return (d3) super.build((e2) e2Var);
        }
    }

    public /* synthetic */ f2(a aVar) {
        this();
    }

    public static k<Object> hashKeys(int i10) {
        r.a(i10, "expectedKeys");
        return new a(i10);
    }

    public static k<Object> linkedHashKeys(int i10) {
        r.a(i10, "expectedKeys");
        return new b(i10);
    }

    public static <K0> k<K0> treeKeys(Comparator<K0> comparator) {
        io.odeeo.internal.v0.u.checkNotNull(comparator);
        return new c(comparator);
    }

    public static abstract class m<K0, V0> extends l<K0, V0> {
        @Override // io.odeeo.internal.w0.f2.l, io.odeeo.internal.w0.f2
        public abstract <K extends K0, V extends V0> l3<K, V> build();

        @Override // io.odeeo.internal.w0.f2.l, io.odeeo.internal.w0.f2
        public <K extends K0, V extends V0> l3<K, V> build(e2<? extends K, ? extends V> e2Var) {
            return (l3) super.build((e2) e2Var);
        }
    }
}
