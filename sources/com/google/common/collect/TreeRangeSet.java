package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
public class TreeRangeSet<C extends Comparable<?>> extends f implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Set f27252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set f27253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient x4 f27254c;
    final NavigableMap<Cut<C>, Range<C>> rangesByLowerBound;

    private final class Complement extends TreeRangeSet<C> {
        Complement() {
            super(new c(TreeRangeSet.this.rangesByLowerBound));
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.x4
        public void add(Range<C> range) {
            TreeRangeSet.this.remove(range);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.x4
        public x4 complement() {
            return TreeRangeSet.this;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.x4
        public boolean contains(C c10) {
            return !TreeRangeSet.this.contains(c10);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.x4
        public void remove(Range<C> range) {
            TreeRangeSet.this.add(range);
        }
    }

    private final class SubRangeSet extends TreeRangeSet<C> {
        private final Range<C> restriction;

        /* JADX WARN: Illegal instructions before constructor call */
        SubRangeSet(Range range) {
            super(new e(Range.all(), range, TreeRangeSet.this.rangesByLowerBound));
            this.restriction = range;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.x4
        public void add(Range<C> range) {
            Preconditions.checkArgument(this.restriction.encloses(range), "Cannot add range %s to subRangeSet(%s)", range, this.restriction);
            TreeRangeSet.this.add(range);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.x4
        public void clear() {
            TreeRangeSet.this.remove(this.restriction);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.x4
        public boolean contains(C c10) {
            return this.restriction.contains(c10) && TreeRangeSet.this.contains(c10);
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.x4
        public boolean encloses(Range<C> range) {
            Range rangeB;
            return (this.restriction.isEmpty() || !this.restriction.encloses(range) || (rangeB = TreeRangeSet.this.b(range)) == null || rangeB.intersection(this.restriction).isEmpty()) ? false : true;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.x4
        public Range<C> rangeContaining(C c10) {
            Range<C> rangeRangeContaining;
            if (this.restriction.contains(c10) && (rangeRangeContaining = TreeRangeSet.this.rangeContaining(c10)) != null) {
                return rangeRangeContaining.intersection(this.restriction);
            }
            return null;
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.x4
        public void remove(Range<C> range) {
            if (range.isConnected(this.restriction)) {
                TreeRangeSet.this.remove(range.intersection(this.restriction));
            }
        }

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.f, com.google.common.collect.x4
        public x4 subRangeSet(Range<C> range) {
            return range.encloses(this.restriction) ? this : range.isConnected(this.restriction) ? new SubRangeSet(this.restriction.intersection(range)) : ImmutableRangeSet.of();
        }
    }

    final class b extends d3 implements Set {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Collection f27255a;

        b(Collection collection) {
            this.f27255a = collection;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        public Collection d() {
            return this.f27255a;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.b(this);
        }
    }

    private static final class c extends com.google.common.collect.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NavigableMap f27257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final NavigableMap f27258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Range f27259c;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Cut f27260c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Cut f27261e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ u4 f27262f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ c f27263g;

            a(c cVar, Cut cut, u4 u4Var) {
                this.f27261e = cut;
                this.f27262f = u4Var;
                this.f27263g = cVar;
                this.f27260c = cut;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry computeNext() {
                Range rangeB;
                if (this.f27263g.f27259c.upperBound.n(this.f27260c) || this.f27260c == Cut.d()) {
                    return (Map.Entry) a();
                }
                if (this.f27262f.hasNext()) {
                    Range range = (Range) this.f27262f.next();
                    rangeB = Range.b(this.f27260c, range.lowerBound);
                    this.f27260c = range.upperBound;
                } else {
                    rangeB = Range.b(this.f27260c, Cut.d());
                    this.f27260c = Cut.d();
                }
                return Maps.immutableEntry(rangeB.lowerBound, rangeB);
            }
        }

        class b extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Cut f27264c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Cut f27265e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ u4 f27266f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ c f27267g;

            b(c cVar, Cut cut, u4 u4Var) {
                this.f27265e = cut;
                this.f27266f = u4Var;
                this.f27267g = cVar;
                this.f27264c = cut;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry computeNext() {
                if (this.f27264c == Cut.g()) {
                    return (Map.Entry) a();
                }
                if (this.f27266f.hasNext()) {
                    Range range = (Range) this.f27266f.next();
                    Range rangeB = Range.b(range.upperBound, this.f27264c);
                    this.f27264c = range.lowerBound;
                    if (this.f27267g.f27259c.lowerBound.n(rangeB.lowerBound)) {
                        return Maps.immutableEntry(rangeB.lowerBound, rangeB);
                    }
                } else if (this.f27267g.f27259c.lowerBound.n(Cut.g())) {
                    Range rangeB2 = Range.b(Cut.g(), this.f27264c);
                    this.f27264c = Cut.g();
                    return Maps.immutableEntry(Cut.g(), rangeB2);
                }
                return (Map.Entry) a();
            }
        }

        c(NavigableMap navigableMap) {
            this(navigableMap, Range.all());
        }

        private NavigableMap d(Range range) {
            if (!this.f27259c.isConnected(range)) {
                return ImmutableSortedMap.of();
            }
            return new c(this.f27257a, range.intersection(this.f27259c));
        }

        @Override // com.google.common.collect.Maps.y
        Iterator a() {
            Collection collectionValues;
            Cut cutG;
            if (this.f27259c.hasLowerBound()) {
                collectionValues = this.f27258b.tailMap((Cut) this.f27259c.lowerEndpoint(), this.f27259c.lowerBoundType() == BoundType.CLOSED).values();
            } else {
                collectionValues = this.f27258b.values();
            }
            u4 u4VarPeekingIterator = Iterators.peekingIterator(collectionValues.iterator());
            if (this.f27259c.contains(Cut.g()) && (!u4VarPeekingIterator.hasNext() || ((Range) u4VarPeekingIterator.peek()).lowerBound != Cut.g())) {
                cutG = Cut.g();
            } else {
                if (!u4VarPeekingIterator.hasNext()) {
                    return Iterators.e();
                }
                cutG = ((Range) u4VarPeekingIterator.next()).upperBound;
            }
            return new a(this, cutG, u4VarPeekingIterator);
        }

        @Override // com.google.common.collect.e
        Iterator b() {
            Object obj;
            u4 u4VarPeekingIterator = Iterators.peekingIterator(this.f27258b.headMap(this.f27259c.hasUpperBound() ? (Cut) this.f27259c.upperEndpoint() : Cut.d(), this.f27259c.hasUpperBound() && this.f27259c.upperBoundType() == BoundType.CLOSED).descendingMap().values().iterator());
            if (u4VarPeekingIterator.hasNext()) {
                obj = ((Range) u4VarPeekingIterator.peek()).upperBound == Cut.d() ? ((Range) u4VarPeekingIterator.next()).lowerBound : (Cut) this.f27257a.higherKey(((Range) u4VarPeekingIterator.peek()).upperBound);
            } else {
                if (!this.f27259c.contains(Cut.g()) || this.f27257a.containsKey(Cut.g())) {
                    return Iterators.e();
                }
                obj = (Cut) this.f27257a.higherKey(Cut.g());
            }
            return new b(this, (Cut) MoreObjects.firstNonNull(obj, Cut.d()), u4VarPeekingIterator);
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<Comparable<?>>> comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.size(a());
        }

        private c(NavigableMap navigableMap, Range range) {
            this.f27257a = navigableMap;
            this.f27258b = new d(navigableMap);
            this.f27259c = range;
        }

        @Override // com.google.common.collect.e, java.util.AbstractMap, java.util.Map
        public Range<Comparable<?>> get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut<Comparable<?>> cut = (Cut) obj;
                    Map.Entry<Cut<Comparable<?>>, Range<Comparable<?>>> entryFirstEntry = tailMap(cut, true).firstEntry();
                    if (entryFirstEntry != null && entryFirstEntry.getKey().equals(cut)) {
                        return entryFirstEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> headMap(Cut<Comparable<?>> cut, boolean z10) {
            return d(Range.upTo(cut, BoundType.e(z10)));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> subMap(Cut<Comparable<?>> cut, boolean z10, Cut<Comparable<?>> cut2, boolean z11) {
            return d(Range.range(cut, BoundType.e(z10), cut2, BoundType.e(z11)));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> tailMap(Cut<Comparable<?>> cut, boolean z10) {
            return d(Range.downTo(cut, BoundType.e(z10)));
        }
    }

    static final class d extends com.google.common.collect.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NavigableMap f27268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Range f27269b;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27270c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f27271e;

            a(d dVar, Iterator it) {
                this.f27270c = it;
                this.f27271e = dVar;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry computeNext() {
                if (!this.f27270c.hasNext()) {
                    return (Map.Entry) a();
                }
                Range range = (Range) this.f27270c.next();
                return this.f27271e.f27269b.upperBound.n(range.upperBound) ? (Map.Entry) a() : Maps.immutableEntry(range.upperBound, range);
            }
        }

        class b extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u4 f27272c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f27273e;

            b(d dVar, u4 u4Var) {
                this.f27272c = u4Var;
                this.f27273e = dVar;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry computeNext() {
                if (!this.f27272c.hasNext()) {
                    return (Map.Entry) a();
                }
                Range range = (Range) this.f27272c.next();
                return this.f27273e.f27269b.lowerBound.n(range.upperBound) ? Maps.immutableEntry(range.upperBound, range) : (Map.Entry) a();
            }
        }

        d(NavigableMap navigableMap) {
            this.f27268a = navigableMap;
            this.f27269b = Range.all();
        }

        private NavigableMap d(Range range) {
            return range.isConnected(this.f27269b) ? new d(this.f27268a, range.intersection(this.f27269b)) : ImmutableSortedMap.of();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.Maps.y
        Iterator a() {
            Map.Entry entryLowerEntry;
            Iterator it = (this.f27269b.hasLowerBound() && (entryLowerEntry = this.f27268a.lowerEntry((Cut) this.f27269b.lowerEndpoint())) != null) ? this.f27269b.lowerBound.n(((Range) entryLowerEntry.getValue()).upperBound) ? this.f27268a.tailMap((Cut) entryLowerEntry.getKey(), true).values().iterator() : this.f27268a.tailMap((Cut) this.f27269b.lowerEndpoint(), true).values().iterator() : this.f27268a.values().iterator();
            return new a(this, it);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.e
        Iterator b() {
            u4 u4VarPeekingIterator = Iterators.peekingIterator((this.f27269b.hasUpperBound() ? this.f27268a.headMap((Cut) this.f27269b.upperEndpoint(), false).descendingMap().values() : this.f27268a.descendingMap().values()).iterator());
            if (u4VarPeekingIterator.hasNext() && this.f27269b.upperBound.n(((Range) u4VarPeekingIterator.peek()).upperBound)) {
                u4VarPeekingIterator.next();
            }
            return new b(this, u4VarPeekingIterator);
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<Comparable<?>>> comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f27269b.equals(Range.all()) ? this.f27268a.isEmpty() : !a().hasNext();
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f27269b.equals(Range.all()) ? this.f27268a.size() : Iterators.size(a());
        }

        @Override // com.google.common.collect.e, java.util.AbstractMap, java.util.Map
        public Range<Comparable<?>> get(Object obj) {
            Map.Entry entryLowerEntry;
            if (obj instanceof Cut) {
                try {
                    Cut cut = (Cut) obj;
                    if (this.f27269b.contains(cut) && (entryLowerEntry = this.f27268a.lowerEntry(cut)) != null && ((Range) entryLowerEntry.getValue()).upperBound.equals(cut)) {
                        return (Range) entryLowerEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> headMap(Cut<Comparable<?>> cut, boolean z10) {
            return d(Range.upTo(cut, BoundType.e(z10)));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> subMap(Cut<Comparable<?>> cut, boolean z10, Cut<Comparable<?>> cut2, boolean z11) {
            return d(Range.range(cut, BoundType.e(z10), cut2, BoundType.e(z11)));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> tailMap(Cut<Comparable<?>> cut, boolean z10) {
            return d(Range.downTo(cut, BoundType.e(z10)));
        }

        private d(NavigableMap navigableMap, Range range) {
            this.f27268a = navigableMap;
            this.f27269b = range;
        }
    }

    private static final class e extends com.google.common.collect.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Range f27274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Range f27275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final NavigableMap f27276c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final NavigableMap f27277e;

        class a extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27278c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Cut f27279e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ e f27280f;

            a(e eVar, Iterator it, Cut cut) {
                this.f27278c = it;
                this.f27279e = cut;
                this.f27280f = eVar;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry computeNext() {
                if (!this.f27278c.hasNext()) {
                    return (Map.Entry) a();
                }
                Range range = (Range) this.f27278c.next();
                if (this.f27279e.n(range.lowerBound)) {
                    return (Map.Entry) a();
                }
                Range rangeIntersection = range.intersection(this.f27280f.f27275b);
                return Maps.immutableEntry(rangeIntersection.lowerBound, rangeIntersection);
            }
        }

        class b extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f27281c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f27282e;

            b(e eVar, Iterator it) {
                this.f27281c = it;
                this.f27282e = eVar;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry computeNext() {
                if (!this.f27281c.hasNext()) {
                    return (Map.Entry) a();
                }
                Range range = (Range) this.f27281c.next();
                if (this.f27282e.f27275b.lowerBound.compareTo((Cut) range.upperBound) >= 0) {
                    return (Map.Entry) a();
                }
                Range rangeIntersection = range.intersection(this.f27282e.f27275b);
                return this.f27282e.f27274a.contains(rangeIntersection.lowerBound) ? Maps.immutableEntry(rangeIntersection.lowerBound, rangeIntersection) : (Map.Entry) a();
            }
        }

        private NavigableMap e(Range range) {
            return !range.isConnected(this.f27274a) ? ImmutableSortedMap.of() : new e(this.f27274a.intersection(range), this.f27275b, this.f27276c);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.Maps.y
        Iterator a() {
            Iterator it;
            if (this.f27275b.isEmpty()) {
                return Iterators.e();
            }
            if (this.f27274a.upperBound.n(this.f27275b.lowerBound)) {
                return Iterators.e();
            }
            if (this.f27274a.lowerBound.n(this.f27275b.lowerBound)) {
                it = this.f27277e.tailMap(this.f27275b.lowerBound, false).values().iterator();
            } else {
                it = this.f27276c.tailMap((Cut) this.f27274a.lowerBound.l(), this.f27274a.lowerBoundType() == BoundType.CLOSED).values().iterator();
            }
            return new a(this, it, (Cut) Ordering.natural().min(this.f27274a.upperBound, Cut.h(this.f27275b.upperBound)));
        }

        @Override // com.google.common.collect.e
        Iterator b() {
            if (this.f27275b.isEmpty()) {
                return Iterators.e();
            }
            Cut cut = (Cut) Ordering.natural().min(this.f27274a.upperBound, Cut.h(this.f27275b.upperBound));
            return new b(this, this.f27276c.headMap((Cut) cut.l(), cut.q() == BoundType.CLOSED).descendingMap().values().iterator());
        }

        @Override // java.util.SortedMap
        public Comparator<? super Cut<Comparable<?>>> comparator() {
            return Ordering.natural();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.size(a());
        }

        private e(Range range, Range range2, NavigableMap navigableMap) {
            this.f27274a = (Range) Preconditions.checkNotNull(range);
            this.f27275b = (Range) Preconditions.checkNotNull(range2);
            this.f27276c = (NavigableMap) Preconditions.checkNotNull(navigableMap);
            this.f27277e = new d(navigableMap);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.e, java.util.AbstractMap, java.util.Map
        public Range<Comparable<?>> get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut cut = (Cut) obj;
                    if (this.f27274a.contains(cut) && cut.compareTo((Cut) this.f27275b.lowerBound) >= 0 && cut.compareTo((Cut) this.f27275b.upperBound) < 0) {
                        if (cut.equals(this.f27275b.lowerBound)) {
                            Range range = (Range) Maps.S(this.f27276c.floorEntry(cut));
                            if (range != null && range.upperBound.compareTo((Cut) this.f27275b.lowerBound) > 0) {
                                return range.intersection(this.f27275b);
                            }
                        } else {
                            Range range2 = (Range) this.f27276c.get(cut);
                            if (range2 != null) {
                                return range2.intersection(this.f27275b);
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> headMap(Cut<Comparable<?>> cut, boolean z10) {
            return e(Range.upTo(cut, BoundType.e(z10)));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> subMap(Cut<Comparable<?>> cut, boolean z10, Cut<Comparable<?>> cut2, boolean z11) {
            return e(Range.range(cut, BoundType.e(z10), cut2, BoundType.e(z11)));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> tailMap(Cut<Comparable<?>> cut, boolean z10) {
            return e(Range.downTo(cut, BoundType.e(z10)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Range b(Range range) {
        Preconditions.checkNotNull(range);
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.lowerBound);
        if (entryFloorEntry == null || !entryFloorEntry.getValue().encloses(range)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    private void c(Range range) {
        if (range.isEmpty()) {
            this.rangesByLowerBound.remove(range.lowerBound);
        } else {
            this.rangesByLowerBound.put(range.lowerBound, range);
        }
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create() {
        return new TreeRangeSet<>(new TreeMap());
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public void add(Range<C> range) {
        Preconditions.checkNotNull(range);
        if (range.isEmpty()) {
            return;
        }
        Cut<C> cut = range.lowerBound;
        Cut<C> cut2 = range.upperBound;
        Map.Entry<Cut<C>, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(cut);
        if (entryLowerEntry != null) {
            Range<C> value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo((Cut) cut) >= 0) {
                if (value.upperBound.compareTo((Cut) cut2) >= 0) {
                    cut2 = value.upperBound;
                }
                cut = value.lowerBound;
            }
        }
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(cut2);
        if (entryFloorEntry != null) {
            Range<C> value2 = entryFloorEntry.getValue();
            if (value2.upperBound.compareTo((Cut) cut2) >= 0) {
                cut2 = value2.upperBound;
            }
        }
        this.rangesByLowerBound.subMap(cut, cut2).clear();
        c(Range.b(cut, cut2));
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ void addAll(x4 x4Var) {
        super.addAll(x4Var);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public Set<Range<C>> asDescendingSetOfRanges() {
        Set<Range<C>> set = this.f27253b;
        if (set != null) {
            return set;
        }
        b bVar = new b(this.rangesByLowerBound.descendingMap().values());
        this.f27253b = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public Set<Range<C>> asRanges() {
        Set<Range<C>> set = this.f27252a;
        if (set != null) {
            return set;
        }
        b bVar = new b(this.rangesByLowerBound.values());
        this.f27252a = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public x4 complement() {
        x4 x4Var = this.f27254c;
        if (x4Var != null) {
            return x4Var;
        }
        Complement complement = new Complement();
        this.f27254c = complement;
        return complement;
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public boolean encloses(Range<C> range) {
        Preconditions.checkNotNull(range);
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.lowerBound);
        return entryFloorEntry != null && entryFloorEntry.getValue().encloses(range);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ boolean enclosesAll(x4 x4Var) {
        return super.enclosesAll(x4Var);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public boolean intersects(Range<C> range) {
        Preconditions.checkNotNull(range);
        Map.Entry<Cut<C>, Range<C>> entryCeilingEntry = this.rangesByLowerBound.ceilingEntry(range.lowerBound);
        if (entryCeilingEntry != null && entryCeilingEntry.getValue().isConnected(range) && !entryCeilingEntry.getValue().intersection(range).isEmpty()) {
            return true;
        }
        Map.Entry<Cut<C>, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(range.lowerBound);
        return (entryLowerEntry == null || !entryLowerEntry.getValue().isConnected(range) || entryLowerEntry.getValue().intersection(range).isEmpty()) ? false : true;
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public Range<C> rangeContaining(C c10) {
        Preconditions.checkNotNull(c10);
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(Cut.h(c10));
        if (entryFloorEntry == null || !entryFloorEntry.getValue().contains(c10)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public void remove(Range<C> range) {
        Preconditions.checkNotNull(range);
        if (range.isEmpty()) {
            return;
        }
        Map.Entry<Cut<C>, Range<C>> entryLowerEntry = this.rangesByLowerBound.lowerEntry(range.lowerBound);
        if (entryLowerEntry != null) {
            Range<C> value = entryLowerEntry.getValue();
            if (value.upperBound.compareTo((Cut) range.lowerBound) >= 0) {
                if (range.hasUpperBound() && value.upperBound.compareTo((Cut) range.upperBound) >= 0) {
                    c(Range.b(range.upperBound, value.upperBound));
                }
                c(Range.b(value.lowerBound, range.lowerBound));
            }
        }
        Map.Entry<Cut<C>, Range<C>> entryFloorEntry = this.rangesByLowerBound.floorEntry(range.upperBound);
        if (entryFloorEntry != null) {
            Range<C> value2 = entryFloorEntry.getValue();
            if (range.hasUpperBound() && value2.upperBound.compareTo((Cut) range.upperBound) >= 0) {
                c(Range.b(range.upperBound, value2.upperBound));
            }
        }
        this.rangesByLowerBound.subMap(range.lowerBound, range.upperBound).clear();
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ void removeAll(x4 x4Var) {
        super.removeAll(x4Var);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public Range<C> span() {
        Map.Entry<Cut<C>, Range<C>> entryFirstEntry = this.rangesByLowerBound.firstEntry();
        Map.Entry<Cut<C>, Range<C>> entryLastEntry = this.rangesByLowerBound.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new NoSuchElementException();
        }
        return Range.b(entryFirstEntry.getValue().lowerBound, entryLastEntry.getValue().upperBound);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public x4 subRangeSet(Range<C> range) {
        return range.equals(Range.all()) ? this : new SubRangeSet(range);
    }

    private TreeRangeSet(NavigableMap navigableMap) {
        this.rangesByLowerBound = navigableMap;
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create(x4 x4Var) {
        TreeRangeSet<C> treeRangeSetCreate = create();
        treeRangeSetCreate.addAll(x4Var);
        return treeRangeSetCreate;
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ void addAll(Iterable iterable) {
        super.addAll((Iterable<Range<Comparable>>) iterable);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll((Iterable<Range<Comparable>>) iterable);
    }

    @Override // com.google.common.collect.f, com.google.common.collect.x4
    public /* bridge */ /* synthetic */ void removeAll(Iterable iterable) {
        super.removeAll((Iterable<Range<Comparable>>) iterable);
    }

    public static <C extends Comparable<?>> TreeRangeSet<C> create(Iterable<Range<C>> iterable) {
        TreeRangeSet<C> treeRangeSetCreate = create();
        treeRangeSetCreate.addAll(iterable);
        return treeRangeSetCreate;
    }
}
