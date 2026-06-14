package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class TreeTraverser<T> {

    class a extends TreeTraverser {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.d f27283a;

        a(com.google.common.base.d dVar) {
            this.f27283a = dVar;
        }

        @Override // com.google.common.collect.TreeTraverser
        public Iterable<T> children(T t10) {
            return (Iterable) this.f27283a.apply(t10);
        }
    }

    class b extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f27284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TreeTraverser f27285c;

        b(TreeTraverser treeTraverser, Object obj) {
            this.f27284b = obj;
            this.f27285c = treeTraverser;
        }

        @Override // java.lang.Iterable
        public z5 iterator() {
            return this.f27285c.b(this.f27284b);
        }
    }

    class c extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f27286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TreeTraverser f27287c;

        c(TreeTraverser treeTraverser, Object obj) {
            this.f27286b = obj;
            this.f27287c = treeTraverser;
        }

        @Override // java.lang.Iterable
        public z5 iterator() {
            return this.f27287c.a(this.f27286b);
        }
    }

    class d extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f27288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TreeTraverser f27289c;

        d(TreeTraverser treeTraverser, Object obj) {
            this.f27288b = obj;
            this.f27289c = treeTraverser;
        }

        @Override // java.lang.Iterable
        public z5 iterator() {
            return new e(this.f27288b);
        }
    }

    private final class e extends z5 implements u4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f27290a;

        e(Object obj) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f27290a = arrayDeque;
            arrayDeque.add(obj);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f27290a.isEmpty();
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
        @Override // java.util.Iterator, com.google.common.collect.u4
        public T next() {
            T t10 = (T) this.f27290a.remove();
            Iterables.addAll(this.f27290a, TreeTraverser.this.children(t10));
            return t10;
        }

        @Override // com.google.common.collect.u4
        public T peek() {
            return (T) this.f27290a.element();
        }
    }

    private final class f extends AbstractIterator {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayDeque f27292c;

        f(Object obj) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f27292c = arrayDeque;
            arrayDeque.addLast(c(obj));
        }

        private g c(Object obj) {
            return new g(obj, TreeTraverser.this.children(obj).iterator());
        }

        @Override // com.google.common.collect.AbstractIterator
        protected Object computeNext() {
            while (!this.f27292c.isEmpty()) {
                g gVar = (g) this.f27292c.getLast();
                if (!gVar.f27295b.hasNext()) {
                    this.f27292c.removeLast();
                    return gVar.f27294a;
                }
                this.f27292c.addLast(c(gVar.f27295b.next()));
            }
            return a();
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f27294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Iterator f27295b;

        g(Object obj, Iterator it) {
            this.f27294a = Preconditions.checkNotNull(obj);
            this.f27295b = (Iterator) Preconditions.checkNotNull(it);
        }
    }

    private final class h extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Deque f27296a;

        h(Object obj) {
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f27296a = arrayDeque;
            arrayDeque.addLast(Iterators.singletonIterator(Preconditions.checkNotNull(obj)));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f27296a.isEmpty();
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
        @Override // java.util.Iterator
        public T next() {
            Iterator it = (Iterator) this.f27296a.getLast();
            T t10 = (T) Preconditions.checkNotNull(it.next());
            if (!it.hasNext()) {
                this.f27296a.removeLast();
            }
            Iterator<T> it2 = TreeTraverser.this.children(t10).iterator();
            if (it2.hasNext()) {
                this.f27296a.addLast(it2);
            }
            return t10;
        }
    }

    @Deprecated
    public static <T> TreeTraverser<T> using(com.google.common.base.d dVar) {
        Preconditions.checkNotNull(dVar);
        return new a(dVar);
    }

    z5 a(Object obj) {
        return new f(obj);
    }

    z5 b(Object obj) {
        return new h(obj);
    }

    @Deprecated
    public final FluentIterable<T> breadthFirstTraversal(T t10) {
        Preconditions.checkNotNull(t10);
        return new d(this, t10);
    }

    public abstract Iterable<T> children(T t10);

    @Deprecated
    public final FluentIterable<T> postOrderTraversal(T t10) {
        Preconditions.checkNotNull(t10);
        return new c(this, t10);
    }

    @Deprecated
    public final FluentIterable<T> preOrderTraversal(T t10) {
        Preconditions.checkNotNull(t10);
        return new b(this, t10);
    }
}
