package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.z5;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Traverser<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d1 f27482a;

    private enum InsertionOrder {
        FRONT { // from class: com.google.common.graph.Traverser.InsertionOrder.1
            @Override // com.google.common.graph.Traverser.InsertionOrder
            void e(Deque deque, Object obj) {
                deque.addFirst(obj);
            }
        },
        BACK { // from class: com.google.common.graph.Traverser.InsertionOrder.2
            @Override // com.google.common.graph.Traverser.InsertionOrder
            void e(Deque deque, Object obj) {
                deque.addLast(obj);
            }
        };

        abstract void e(Deque deque, Object obj);

        /* synthetic */ InsertionOrder(a aVar) {
            this();
        }
    }

    class a extends Traverser {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d1 f27486b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d1 d1Var, d1 d1Var2) {
            super(d1Var, null);
            this.f27486b = d1Var2;
        }

        @Override // com.google.common.graph.Traverser
        f a() {
            return f.b(this.f27486b);
        }
    }

    class b extends Traverser {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d1 f27487b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d1 d1Var, d1 d1Var2) {
            super(d1Var, null);
            this.f27487b = d1Var2;
        }

        @Override // com.google.common.graph.Traverser
        f a() {
            return f.c(this.f27487b);
        }
    }

    class c implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImmutableSet f27488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Traverser f27489b;

        c(Traverser traverser, ImmutableSet immutableSet) {
            this.f27488a = immutableSet;
            this.f27489b = traverser;
        }

        @Override // java.lang.Iterable
        public Iterator<N> iterator() {
            return this.f27489b.a().a(this.f27488a.iterator());
        }
    }

    class d implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImmutableSet f27490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Traverser f27491b;

        d(Traverser traverser, ImmutableSet immutableSet) {
            this.f27490a = immutableSet;
            this.f27491b = traverser;
        }

        @Override // java.lang.Iterable
        public Iterator<N> iterator() {
            return this.f27491b.a().e(this.f27490a.iterator());
        }
    }

    class e implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImmutableSet f27492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Traverser f27493b;

        e(Traverser traverser, ImmutableSet immutableSet) {
            this.f27492a = immutableSet;
            this.f27493b = traverser;
        }

        @Override // java.lang.Iterable
        public Iterator<N> iterator() {
            return this.f27493b.a().d(this.f27492a.iterator());
        }
    }

    private static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d1 f27494a;

        class a extends f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Set f27495b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d1 d1Var, Set set) {
                super(d1Var);
                this.f27495b = set;
            }

            @Override // com.google.common.graph.Traverser.f
            Object g(Deque deque) {
                Iterator it = (Iterator) deque.getFirst();
                while (it.hasNext()) {
                    Object next = it.next();
                    Objects.requireNonNull(next);
                    if (this.f27495b.add(next)) {
                        return next;
                    }
                }
                deque.removeFirst();
                return null;
            }
        }

        class b extends f {
            b(d1 d1Var) {
                super(d1Var);
            }

            @Override // com.google.common.graph.Traverser.f
            Object g(Deque deque) {
                Iterator it = (Iterator) deque.getFirst();
                if (it.hasNext()) {
                    return Preconditions.checkNotNull(it.next());
                }
                deque.removeFirst();
                return null;
            }
        }

        class c extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Deque f27496c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ InsertionOrder f27497e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ f f27498f;

            c(f fVar, Deque deque, InsertionOrder insertionOrder) {
                this.f27496c = deque;
                this.f27497e = insertionOrder;
                this.f27498f = fVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            protected Object computeNext() {
                do {
                    Object objG = this.f27498f.g(this.f27496c);
                    if (objG != null) {
                        Iterator<Object> it = this.f27498f.f27494a.successors(objG).iterator();
                        if (it.hasNext()) {
                            this.f27497e.e(this.f27496c, it);
                        }
                        return objG;
                    }
                } while (!this.f27496c.isEmpty());
                return a();
            }
        }

        class d extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Deque f27499c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Deque f27500e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ f f27501f;

            d(f fVar, Deque deque, Deque deque2) {
                this.f27499c = deque;
                this.f27500e = deque2;
                this.f27501f = fVar;
            }

            @Override // com.google.common.collect.AbstractIterator
            protected Object computeNext() {
                while (true) {
                    Object objG = this.f27501f.g(this.f27499c);
                    if (objG == null) {
                        return !this.f27500e.isEmpty() ? this.f27500e.pop() : a();
                    }
                    Iterator<Object> it = this.f27501f.f27494a.successors(objG).iterator();
                    if (!it.hasNext()) {
                        return objG;
                    }
                    this.f27499c.addFirst(it);
                    this.f27500e.push(objG);
                }
            }
        }

        f(d1 d1Var) {
            this.f27494a = d1Var;
        }

        static f b(d1 d1Var) {
            return new a(d1Var, new HashSet());
        }

        static f c(d1 d1Var) {
            return new b(d1Var);
        }

        private Iterator f(Iterator it, InsertionOrder insertionOrder) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(it);
            return new c(this, arrayDeque, insertionOrder);
        }

        final Iterator a(Iterator it) {
            return f(it, InsertionOrder.BACK);
        }

        final Iterator d(Iterator it) {
            ArrayDeque arrayDeque = new ArrayDeque();
            ArrayDeque arrayDeque2 = new ArrayDeque();
            arrayDeque2.add(it);
            return new d(this, arrayDeque2, arrayDeque);
        }

        final Iterator e(Iterator it) {
            return f(it, InsertionOrder.FRONT);
        }

        abstract Object g(Deque deque);
    }

    /* synthetic */ Traverser(d1 d1Var, a aVar) {
        this(d1Var);
    }

    private ImmutableSet b(Iterable iterable) {
        ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf(iterable);
        z5 it = immutableSetCopyOf.iterator();
        while (it.hasNext()) {
            this.f27482a.successors(it.next());
        }
        return immutableSetCopyOf;
    }

    public static <N> Traverser<N> forGraph(d1 d1Var) {
        return new a(d1Var, d1Var);
    }

    public static <N> Traverser<N> forTree(d1 d1Var) {
        if (d1Var instanceof v) {
            Preconditions.checkArgument(((v) d1Var).isDirected(), "Undirected graphs can never be trees.");
        }
        if (d1Var instanceof v0) {
            Preconditions.checkArgument(((v0) d1Var).isDirected(), "Undirected networks can never be trees.");
        }
        return new b(d1Var, d1Var);
    }

    abstract f a();

    public final Iterable<N> breadthFirst(N n10) {
        return breadthFirst((Iterable) ImmutableSet.of(n10));
    }

    public final Iterable<N> depthFirstPostOrder(N n10) {
        return depthFirstPostOrder((Iterable) ImmutableSet.of(n10));
    }

    public final Iterable<N> depthFirstPreOrder(N n10) {
        return depthFirstPreOrder((Iterable) ImmutableSet.of(n10));
    }

    private Traverser(d1 d1Var) {
        this.f27482a = (d1) Preconditions.checkNotNull(d1Var);
    }

    public final Iterable<N> breadthFirst(Iterable<? extends N> iterable) {
        return new c(this, b(iterable));
    }

    public final Iterable<N> depthFirstPostOrder(Iterable<? extends N> iterable) {
        return new e(this, b(iterable));
    }

    public final Iterable<N> depthFirstPreOrder(Iterable<? extends N> iterable) {
        return new d(this, b(iterable));
    }
}
