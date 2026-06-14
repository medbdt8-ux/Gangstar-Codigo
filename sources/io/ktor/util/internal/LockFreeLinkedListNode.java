package io.ktor.util.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class LockFreeLinkedListNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f69923a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f69924b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f69925c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "removedRef");

    @NotNull
    volatile /* synthetic */ Object _next = this;

    @NotNull
    volatile /* synthetic */ Object _prev = this;

    @NotNull
    private volatile /* synthetic */ Object removedRef = null;

    public static class RemoveFirstDesc<T> extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f69926b = AtomicReferenceFieldUpdater.newUpdater(RemoveFirstDesc.class, Object.class, "_affectedNode");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f69927c = AtomicReferenceFieldUpdater.newUpdater(RemoveFirstDesc.class, Object.class, "_originalNext");

        @NotNull
        private volatile /* synthetic */ Object _affectedNode;

        @NotNull
        private volatile /* synthetic */ Object _originalNext;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LockFreeLinkedListNode f69928a;

        public RemoveFirstDesc(@NotNull LockFreeLinkedListNode queue) {
            Intrinsics.checkNotNullParameter(queue, "queue");
            this.f69928a = queue;
            this._affectedNode = null;
            this._originalNext = null;
        }

        public static /* synthetic */ void getResult$annotations() {
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected Object a(LockFreeLinkedListNode affected, Object next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            if (affected == this.f69928a) {
                return LockFreeLinkedListKt.getLIST_EMPTY();
            }
            return null;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected final void b(LockFreeLinkedListNode affected, LockFreeLinkedListNode next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            affected.d(next);
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected final LockFreeLinkedListNode c() {
            return (LockFreeLinkedListNode) this._affectedNode;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected final LockFreeLinkedListNode d() {
            return (LockFreeLinkedListNode) this._originalNext;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected final Object e(LockFreeLinkedListNode affected, LockFreeLinkedListNode next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            if (affected instanceof io.ktor.util.internal.c) {
                throw new IllegalStateException("Check failed.");
            }
            if (!h(affected)) {
                return LockFreeLinkedListKt.f69921d;
            }
            androidx.concurrent.futures.a.a(f69926b, this, null, affected);
            androidx.concurrent.futures.a.a(f69927c, this, null, next);
            return null;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected final boolean f(LockFreeLinkedListNode affected, Object next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            if (!(next instanceof io.ktor.util.internal.e)) {
                return false;
            }
            affected.helpDelete();
            return true;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected final LockFreeLinkedListNode g(io.ktor.util.internal.d op) {
            Intrinsics.checkNotNullParameter(op, "op");
            Object next = this.f69928a.getNext();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            return (LockFreeLinkedListNode) next;
        }

        public final T getResult() {
            T t10 = (T) c();
            Intrinsics.checkNotNull(t10);
            return t10;
        }

        protected boolean h(Object obj) {
            return true;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected final Object updatedNext(LockFreeLinkedListNode affected, LockFreeLinkedListNode next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            return next.f();
        }
    }

    public static abstract class a extends io.ktor.util.internal.a {

        /* JADX INFO: renamed from: io.ktor.util.internal.LockFreeLinkedListNode$a$a, reason: collision with other inner class name */
        private static final class C0937a extends io.ktor.util.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final LockFreeLinkedListNode f69929a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final io.ktor.util.internal.b f69930b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final a f69931c;

            public C0937a(@NotNull LockFreeLinkedListNode next, @NotNull io.ktor.util.internal.b op, @NotNull a desc) {
                Intrinsics.checkNotNullParameter(next, "next");
                Intrinsics.checkNotNullParameter(op, "op");
                Intrinsics.checkNotNullParameter(desc, "desc");
                this.f69929a = next;
                this.f69930b = op;
                this.f69931c = desc;
            }

            @Override // io.ktor.util.internal.d
            @Nullable
            public Object perform(@Nullable Object obj) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
                LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
                Object objE = this.f69931c.e(lockFreeLinkedListNode, this.f69929a);
                if (objE == null) {
                    androidx.concurrent.futures.a.a(LockFreeLinkedListNode.f69923a, lockFreeLinkedListNode, this, this.f69930b.isDecided() ? this.f69929a : this.f69930b);
                    return null;
                }
                if (objE == LockFreeLinkedListKt.f69921d) {
                    if (androidx.concurrent.futures.a.a(LockFreeLinkedListNode.f69923a, lockFreeLinkedListNode, this, this.f69929a.f())) {
                        lockFreeLinkedListNode.helpDelete();
                    }
                } else {
                    this.f69930b.tryDecide(objE);
                    androidx.concurrent.futures.a.a(LockFreeLinkedListNode.f69923a, lockFreeLinkedListNode, this, this.f69929a);
                }
                return objE;
            }
        }

        protected Object a(LockFreeLinkedListNode affected, Object next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            return null;
        }

        protected abstract void b(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2);

        protected abstract LockFreeLinkedListNode c();

        @Override // io.ktor.util.internal.a
        public final void complete(@NotNull io.ktor.util.internal.b op, @Nullable Object obj) {
            Intrinsics.checkNotNullParameter(op, "op");
            boolean z10 = obj == null;
            LockFreeLinkedListNode lockFreeLinkedListNodeC = c();
            if (lockFreeLinkedListNodeC == null) {
                if (z10) {
                    throw new IllegalStateException("Check failed.");
                }
                return;
            }
            LockFreeLinkedListNode lockFreeLinkedListNodeD = d();
            if (lockFreeLinkedListNodeD == null) {
                if (z10) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                if (androidx.concurrent.futures.a.a(LockFreeLinkedListNode.f69923a, lockFreeLinkedListNodeC, op, z10 ? updatedNext(lockFreeLinkedListNodeC, lockFreeLinkedListNodeD) : lockFreeLinkedListNodeD) && z10) {
                    b(lockFreeLinkedListNodeC, lockFreeLinkedListNodeD);
                }
            }
        }

        protected abstract LockFreeLinkedListNode d();

        protected abstract Object e(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2);

        protected boolean f(LockFreeLinkedListNode affected, Object next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            return false;
        }

        protected LockFreeLinkedListNode g(io.ktor.util.internal.d op) {
            Intrinsics.checkNotNullParameter(op, "op");
            LockFreeLinkedListNode lockFreeLinkedListNodeC = c();
            Intrinsics.checkNotNull(lockFreeLinkedListNodeC);
            return lockFreeLinkedListNodeC;
        }

        @Override // io.ktor.util.internal.a
        @Nullable
        public final Object prepare(@NotNull io.ktor.util.internal.b op) {
            Object objPerform;
            Intrinsics.checkNotNullParameter(op, "op");
            while (true) {
                LockFreeLinkedListNode lockFreeLinkedListNodeG = g(op);
                Object obj = lockFreeLinkedListNodeG._next;
                if (obj == op || op.isDecided()) {
                    return null;
                }
                if (obj instanceof io.ktor.util.internal.d) {
                    ((io.ktor.util.internal.d) obj).perform(lockFreeLinkedListNodeG);
                } else {
                    Object objA = a(lockFreeLinkedListNodeG, obj);
                    if (objA != null) {
                        return objA;
                    }
                    if (f(lockFreeLinkedListNodeG, obj)) {
                        continue;
                    } else {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
                        C0937a c0937a = new C0937a((LockFreeLinkedListNode) obj, op, this);
                        if (androidx.concurrent.futures.a.a(LockFreeLinkedListNode.f69923a, lockFreeLinkedListNodeG, obj, c0937a) && (objPerform = c0937a.perform(lockFreeLinkedListNodeG)) != LockFreeLinkedListKt.f69921d) {
                            return objPerform;
                        }
                    }
                }
            }
        }

        protected abstract Object updatedNext(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2);
    }

    public static class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f69932c = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_affectedNode");

        @NotNull
        private volatile /* synthetic */ Object _affectedNode;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LockFreeLinkedListNode f69933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LockFreeLinkedListNode f69934b;

        public b(@NotNull LockFreeLinkedListNode queue, @NotNull LockFreeLinkedListNode node) {
            Intrinsics.checkNotNullParameter(queue, "queue");
            Intrinsics.checkNotNullParameter(node, "node");
            this.f69933a = queue;
            this.f69934b = node;
            if (node._next != node || node._prev != node) {
                throw new IllegalStateException("Check failed.");
            }
            this._affectedNode = null;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected void b(LockFreeLinkedListNode affected, LockFreeLinkedListNode next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            this.f69934b.c(this.f69933a);
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected final LockFreeLinkedListNode c() {
            return (LockFreeLinkedListNode) this._affectedNode;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected final LockFreeLinkedListNode d() {
            return this.f69933a;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected Object e(LockFreeLinkedListNode affected, LockFreeLinkedListNode next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            androidx.concurrent.futures.a.a(f69932c, this, null, affected);
            return null;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected boolean f(LockFreeLinkedListNode affected, Object next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            return next != this.f69933a;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected final LockFreeLinkedListNode g(io.ktor.util.internal.d op) {
            Intrinsics.checkNotNullParameter(op, "op");
            while (true) {
                Object obj = this.f69933a._prev;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
                LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
                Object obj2 = lockFreeLinkedListNode._next;
                LockFreeLinkedListNode lockFreeLinkedListNode2 = this.f69933a;
                if (obj2 == lockFreeLinkedListNode2) {
                    return lockFreeLinkedListNode;
                }
                if (obj2 == op) {
                    return lockFreeLinkedListNode;
                }
                if (obj2 instanceof io.ktor.util.internal.d) {
                    ((io.ktor.util.internal.d) obj2).perform(lockFreeLinkedListNode);
                } else {
                    LockFreeLinkedListNode lockFreeLinkedListNodeA = lockFreeLinkedListNode2.a(lockFreeLinkedListNode, op);
                    if (lockFreeLinkedListNodeA != null) {
                        return lockFreeLinkedListNodeA;
                    }
                }
            }
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected Object updatedNext(LockFreeLinkedListNode affected, LockFreeLinkedListNode next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            LockFreeLinkedListNode lockFreeLinkedListNode = this.f69934b;
            androidx.concurrent.futures.a.a(LockFreeLinkedListNode.f69924b, lockFreeLinkedListNode, lockFreeLinkedListNode, affected);
            LockFreeLinkedListNode lockFreeLinkedListNode2 = this.f69934b;
            androidx.concurrent.futures.a.a(LockFreeLinkedListNode.f69923a, lockFreeLinkedListNode2, lockFreeLinkedListNode2, this.f69933a);
            return this.f69934b;
        }
    }

    public static abstract class c extends io.ktor.util.internal.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LockFreeLinkedListNode f69935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public LockFreeLinkedListNode f69936c;

        public c(@NotNull LockFreeLinkedListNode newNode) {
            Intrinsics.checkNotNullParameter(newNode, "newNode");
            this.f69935b = newNode;
        }

        @Override // io.ktor.util.internal.b
        public void complete(@NotNull LockFreeLinkedListNode affected, @Nullable Object obj) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            boolean z10 = obj == null;
            LockFreeLinkedListNode lockFreeLinkedListNode = z10 ? this.f69935b : this.f69936c;
            if (lockFreeLinkedListNode != null && androidx.concurrent.futures.a.a(LockFreeLinkedListNode.f69923a, affected, this, lockFreeLinkedListNode) && z10) {
                LockFreeLinkedListNode lockFreeLinkedListNode2 = this.f69935b;
                LockFreeLinkedListNode lockFreeLinkedListNode3 = this.f69936c;
                Intrinsics.checkNotNull(lockFreeLinkedListNode3);
                lockFreeLinkedListNode2.c(lockFreeLinkedListNode3);
            }
        }
    }

    public static final class d extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f69937b = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_originalNext");
        private volatile /* synthetic */ Object _originalNext = null;

        d() {
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected Object a(LockFreeLinkedListNode affected, Object next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            if (next instanceof io.ktor.util.internal.e) {
                return LockFreeLinkedListKt.getALREADY_REMOVED();
            }
            return null;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected void b(LockFreeLinkedListNode affected, LockFreeLinkedListNode next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            LockFreeLinkedListNode.this.d(next);
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected LockFreeLinkedListNode c() {
            return LockFreeLinkedListNode.this;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected LockFreeLinkedListNode d() {
            return (LockFreeLinkedListNode) this._originalNext;
        }

        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        protected Object e(LockFreeLinkedListNode affected, LockFreeLinkedListNode next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            androidx.concurrent.futures.a.a(f69937b, this, null, next);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.util.internal.LockFreeLinkedListNode.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public io.ktor.util.internal.e updatedNext(LockFreeLinkedListNode affected, LockFreeLinkedListNode next) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            Intrinsics.checkNotNullParameter(next, "next");
            return next.f();
        }
    }

    public static final class e extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ oc.a f69939d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(LockFreeLinkedListNode lockFreeLinkedListNode, oc.a aVar) {
            super(lockFreeLinkedListNode);
            this.f69939d = aVar;
        }

        @Override // io.ktor.util.internal.b
        public Object prepare(LockFreeLinkedListNode affected) {
            Intrinsics.checkNotNullParameter(affected, "affected");
            if (((Boolean) this.f69939d.invoke()).booleanValue()) {
                return null;
            }
            return LockFreeLinkedListKt.getCONDITION_FALSE();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LockFreeLinkedListNode a(LockFreeLinkedListNode lockFreeLinkedListNode, io.ktor.util.internal.d dVar) {
        Object obj;
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode2 = null;
            while (true) {
                obj = lockFreeLinkedListNode._next;
                if (obj == dVar) {
                    return lockFreeLinkedListNode;
                }
                if (obj instanceof io.ktor.util.internal.d) {
                    ((io.ktor.util.internal.d) obj).perform(lockFreeLinkedListNode);
                } else if (!(obj instanceof io.ktor.util.internal.e)) {
                    Object obj2 = this._prev;
                    if (obj2 instanceof io.ktor.util.internal.e) {
                        return null;
                    }
                    if (obj != this) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
                        lockFreeLinkedListNode2 = lockFreeLinkedListNode;
                        lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
                    } else {
                        if (obj2 == lockFreeLinkedListNode) {
                            return null;
                        }
                        if (androidx.concurrent.futures.a.a(f69924b, this, obj2, lockFreeLinkedListNode) && !(lockFreeLinkedListNode._prev instanceof io.ktor.util.internal.e)) {
                            return null;
                        }
                    }
                } else {
                    if (lockFreeLinkedListNode2 != null) {
                        break;
                    }
                    lockFreeLinkedListNode = LockFreeLinkedListKt.unwrap(lockFreeLinkedListNode._prev);
                }
            }
            lockFreeLinkedListNode.e();
            androidx.concurrent.futures.a.a(f69923a, lockFreeLinkedListNode2, lockFreeLinkedListNode, ((io.ktor.util.internal.e) obj).f69941a);
            lockFreeLinkedListNode = lockFreeLinkedListNode2;
        }
    }

    private final LockFreeLinkedListNode b() {
        LockFreeLinkedListNode nextNode = this;
        while (!(nextNode instanceof io.ktor.util.internal.c)) {
            nextNode = nextNode.getNextNode();
            if (nextNode == this) {
                throw new IllegalStateException("Cannot loop to this while looking for list head");
            }
        }
        return nextNode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(LockFreeLinkedListNode lockFreeLinkedListNode) {
        Object obj;
        do {
            obj = lockFreeLinkedListNode._prev;
            if ((obj instanceof io.ktor.util.internal.e) || getNext() != lockFreeLinkedListNode) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(f69924b, lockFreeLinkedListNode, obj, this));
        if (getNext() instanceof io.ktor.util.internal.e) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            lockFreeLinkedListNode.a((LockFreeLinkedListNode) obj, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(LockFreeLinkedListNode lockFreeLinkedListNode) {
        helpDelete();
        lockFreeLinkedListNode.a(LockFreeLinkedListKt.unwrap(this._prev), null);
    }

    private final LockFreeLinkedListNode e() {
        Object obj;
        LockFreeLinkedListNode lockFreeLinkedListNodeB;
        do {
            obj = this._prev;
            if (obj instanceof io.ktor.util.internal.e) {
                return ((io.ktor.util.internal.e) obj).f69941a;
            }
            if (obj == this) {
                lockFreeLinkedListNodeB = b();
            } else {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
                lockFreeLinkedListNodeB = (LockFreeLinkedListNode) obj;
            }
        } while (!androidx.concurrent.futures.a.a(f69924b, this, obj, lockFreeLinkedListNodeB.f()));
        return (LockFreeLinkedListNode) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.ktor.util.internal.e f() {
        io.ktor.util.internal.e eVar = (io.ktor.util.internal.e) this.removedRef;
        if (eVar != null) {
            return eVar;
        }
        io.ktor.util.internal.e eVar2 = new io.ktor.util.internal.e(this);
        f69925c.lazySet(this, eVar2);
        return eVar2;
    }

    public final void addLast(@NotNull LockFreeLinkedListNode node) {
        Object prev;
        Intrinsics.checkNotNullParameter(node, "node");
        do {
            prev = getPrev();
            Intrinsics.checkNotNull(prev, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
        } while (!((LockFreeLinkedListNode) prev).addNext(node, this));
    }

    public final boolean addLastIf(@NotNull LockFreeLinkedListNode node, @NotNull oc.a condition) {
        int iTryCondAddNext;
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(condition, "condition");
        e eVar = new e(node, condition);
        do {
            Object prev = getPrev();
            Intrinsics.checkNotNull(prev, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            iTryCondAddNext = ((LockFreeLinkedListNode) prev).tryCondAddNext(node, this, eVar);
            if (iTryCondAddNext == 1) {
                return true;
            }
        } while (iTryCondAddNext != 2);
        return false;
    }

    public final boolean addLastIfPrev(@NotNull LockFreeLinkedListNode node, @NotNull l predicate) {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        do {
            Object prev = getPrev();
            Intrinsics.checkNotNull(prev, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            lockFreeLinkedListNode = (LockFreeLinkedListNode) prev;
            if (!((Boolean) predicate.invoke(lockFreeLinkedListNode)).booleanValue()) {
                return false;
            }
        } while (!lockFreeLinkedListNode.addNext(node, this));
        return true;
    }

    public final boolean addLastIfPrevAndIf(@NotNull LockFreeLinkedListNode node, @NotNull l predicate, @NotNull oc.a condition) {
        int iTryCondAddNext;
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Intrinsics.checkNotNullParameter(condition, "condition");
        e eVar = new e(node, condition);
        do {
            Object prev = getPrev();
            Intrinsics.checkNotNull(prev, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) prev;
            if (!((Boolean) predicate.invoke(lockFreeLinkedListNode)).booleanValue()) {
                return false;
            }
            iTryCondAddNext = lockFreeLinkedListNode.tryCondAddNext(node, this, eVar);
            if (iTryCondAddNext == 1) {
                return true;
            }
        } while (iTryCondAddNext != 2);
        return false;
    }

    public final boolean addNext(@NotNull LockFreeLinkedListNode node, @NotNull LockFreeLinkedListNode next) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(next, "next");
        f69924b.lazySet(node, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f69923a;
        atomicReferenceFieldUpdater.lazySet(node, next);
        if (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, next, node)) {
            return false;
        }
        node.c(next);
        return true;
    }

    public final boolean addOneIfEmpty(@NotNull LockFreeLinkedListNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        f69924b.lazySet(node, this);
        f69923a.lazySet(node, this);
        while (getNext() == this) {
            if (androidx.concurrent.futures.a.a(f69923a, this, this, node)) {
                node.c(this);
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final <T extends LockFreeLinkedListNode> b describeAddLast(@NotNull T node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return new b(this, node);
    }

    @Nullable
    public io.ktor.util.internal.a describeRemove() {
        if (isRemoved()) {
            return null;
        }
        return new d();
    }

    @NotNull
    public final RemoveFirstDesc<LockFreeLinkedListNode> describeRemoveFirst() {
        return new RemoveFirstDesc<>(this);
    }

    @NotNull
    public final Object getNext() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof io.ktor.util.internal.d)) {
                return obj;
            }
            ((io.ktor.util.internal.d) obj).perform(this);
        }
    }

    @NotNull
    public final LockFreeLinkedListNode getNextNode() {
        return LockFreeLinkedListKt.unwrap(getNext());
    }

    @NotNull
    public final Object getPrev() {
        while (true) {
            Object obj = this._prev;
            if (obj instanceof io.ktor.util.internal.e) {
                return obj;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
            if (lockFreeLinkedListNode.getNext() == this) {
                return obj;
            }
            a(lockFreeLinkedListNode, null);
        }
    }

    @NotNull
    public final LockFreeLinkedListNode getPrevNode() {
        return LockFreeLinkedListKt.unwrap(getPrev());
    }

    public final void helpDelete() {
        Object next;
        LockFreeLinkedListNode lockFreeLinkedListNodeE = e();
        Object obj = this._next;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.ktor.util.internal.Removed");
        LockFreeLinkedListNode lockFreeLinkedListNode = ((io.ktor.util.internal.e) obj).f69941a;
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode2 = null;
            while (true) {
                Object next2 = lockFreeLinkedListNode.getNext();
                if (next2 instanceof io.ktor.util.internal.e) {
                    lockFreeLinkedListNode.e();
                    lockFreeLinkedListNode = ((io.ktor.util.internal.e) next2).f69941a;
                } else {
                    next = lockFreeLinkedListNodeE.getNext();
                    if (next instanceof io.ktor.util.internal.e) {
                        if (lockFreeLinkedListNode2 != null) {
                            break;
                        } else {
                            lockFreeLinkedListNodeE = LockFreeLinkedListKt.unwrap(lockFreeLinkedListNodeE._prev);
                        }
                    } else if (next != this) {
                        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
                        LockFreeLinkedListNode lockFreeLinkedListNode3 = (LockFreeLinkedListNode) next;
                        if (lockFreeLinkedListNode3 == lockFreeLinkedListNode) {
                            return;
                        }
                        lockFreeLinkedListNode2 = lockFreeLinkedListNodeE;
                        lockFreeLinkedListNodeE = lockFreeLinkedListNode3;
                    } else if (androidx.concurrent.futures.a.a(f69923a, lockFreeLinkedListNodeE, this, lockFreeLinkedListNode)) {
                        return;
                    }
                }
            }
            lockFreeLinkedListNodeE.e();
            androidx.concurrent.futures.a.a(f69923a, lockFreeLinkedListNode2, lockFreeLinkedListNodeE, ((io.ktor.util.internal.e) next).f69941a);
            lockFreeLinkedListNodeE = lockFreeLinkedListNode2;
        }
    }

    public final void helpRemove() {
        Object next = getNext();
        io.ktor.util.internal.e eVar = next instanceof io.ktor.util.internal.e ? (io.ktor.util.internal.e) next : null;
        if (eVar == null) {
            throw new IllegalStateException("Must be invoked on a removed node");
        }
        d(eVar.f69941a);
    }

    public final boolean isRemoved() {
        return getNext() instanceof io.ktor.util.internal.e;
    }

    @NotNull
    public final c makeCondAddOp(@NotNull LockFreeLinkedListNode node, @NotNull oc.a condition) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(condition, "condition");
        return new e(node, condition);
    }

    public boolean remove() {
        Object next;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        do {
            next = getNext();
            if ((next instanceof io.ktor.util.internal.e) || next == this) {
                return false;
            }
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            lockFreeLinkedListNode = (LockFreeLinkedListNode) next;
        } while (!androidx.concurrent.futures.a.a(f69923a, this, next, lockFreeLinkedListNode.f()));
        d(lockFreeLinkedListNode);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, io.ktor.util.internal.LockFreeLinkedListNode] */
    public final /* synthetic */ <T> T removeFirstIfIsInstanceOf() {
        while (true) {
            Object next = getNext();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            ?? r02 = (T) ((LockFreeLinkedListNode) next);
            if (r02 == this) {
                return null;
            }
            Intrinsics.reifiedOperationMarker(3, "T");
            if (r02 == 0) {
                return null;
            }
            if (r02.remove()) {
                return r02;
            }
            r02.helpDelete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, io.ktor.util.internal.LockFreeLinkedListNode, java.lang.Object] */
    public final /* synthetic */ <T> T removeFirstIfIsInstanceOfOrPeekIf(l predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        while (true) {
            Object next = getNext();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            ?? r02 = (T) ((LockFreeLinkedListNode) next);
            if (r02 == this) {
                return null;
            }
            Intrinsics.reifiedOperationMarker(3, "T");
            if (r02 == 0) {
                return null;
            }
            if (((Boolean) predicate.invoke(r02)).booleanValue()) {
                return r02;
            }
            if (r02.remove()) {
                return r02;
            }
            r02.helpDelete();
        }
    }

    @Nullable
    public final LockFreeLinkedListNode removeFirstOrNull() {
        while (true) {
            Object next = getNext();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) next;
            if (lockFreeLinkedListNode == this) {
                return null;
            }
            if (lockFreeLinkedListNode.remove()) {
                return lockFreeLinkedListNode;
            }
            lockFreeLinkedListNode.helpDelete();
        }
    }

    @NotNull
    public String toString() {
        return Reflection.getOrCreateKotlinClass(getClass()).getSimpleName() + '@' + hashCode();
    }

    public final int tryCondAddNext(@NotNull LockFreeLinkedListNode node, @NotNull LockFreeLinkedListNode next, @NotNull c condAdd) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(condAdd, "condAdd");
        f69924b.lazySet(node, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f69923a;
        atomicReferenceFieldUpdater.lazySet(node, next);
        condAdd.f69936c = next;
        if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, next, condAdd)) {
            return condAdd.perform(this) == null ? 1 : 2;
        }
        return 0;
    }

    public final void validateNode$ktor_utils(@NotNull LockFreeLinkedListNode prev, @NotNull LockFreeLinkedListNode next) {
        Intrinsics.checkNotNullParameter(prev, "prev");
        Intrinsics.checkNotNullParameter(next, "next");
        if (prev != this._prev) {
            throw new IllegalStateException("Check failed.");
        }
        if (next != this._next) {
            throw new IllegalStateException("Check failed.");
        }
    }
}
