package ma;

import io.ktor.util.internal.LockFreeLinkedListNode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.z;
import oc.l;
import org.jetbrains.annotations.NotNull;
import sa.d;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f79945a = new d();

    private static final class a extends LockFreeLinkedListNode implements z {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final l f79946e;

        public a(@NotNull l handler) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            this.f79946e = handler;
        }

        @Override // kotlinx.coroutines.z
        public void dispose() {
            remove();
        }

        @NotNull
        public final l getHandler() {
            return this.f79946e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final io.ktor.util.internal.c b(ma.a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new io.ktor.util.internal.c();
    }

    public final <T> void raise(@NotNull ma.a definition, T t10) {
        Intrinsics.checkNotNullParameter(definition, "definition");
        io.ktor.util.internal.c cVar = (io.ktor.util.internal.c) this.f79945a.get(definition);
        Throwable th = null;
        if (cVar != null) {
            Object next = cVar.getNext();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            for (LockFreeLinkedListNode nextNode = (LockFreeLinkedListNode) next; !Intrinsics.areEqual(nextNode, cVar); nextNode = nextNode.getNextNode()) {
                if (nextNode instanceof a) {
                    try {
                        l handler = ((a) nextNode).getHandler();
                        Intrinsics.checkNotNull(handler, "null cannot be cast to non-null type kotlin.Function1<T of io.ktor.events.Events.raise, kotlin.Unit>");
                        ((l) TypeIntrinsics.beforeCheckcastToFunctionOfArity(handler, 1)).invoke(t10);
                    } catch (Throwable th2) {
                        if (th != null) {
                            kotlin.c.addSuppressed(th, th2);
                        } else {
                            th = th2;
                        }
                    }
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    @NotNull
    public final <T> z subscribe(@NotNull ma.a definition, @NotNull l handler) {
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(handler, "handler");
        a aVar = new a(handler);
        ((io.ktor.util.internal.c) this.f79945a.computeIfAbsent(definition, new l() { // from class: ma.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return c.b((a) obj);
            }
        })).addLast(aVar);
        return aVar;
    }

    public final <T> void unsubscribe(@NotNull ma.a definition, @NotNull l handler) {
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(handler, "handler");
        io.ktor.util.internal.c cVar = (io.ktor.util.internal.c) this.f79945a.get(definition);
        if (cVar != null) {
            Object next = cVar.getNext();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type io.ktor.util.internal.LockFreeLinkedListNode");
            for (LockFreeLinkedListNode nextNode = (LockFreeLinkedListNode) next; !Intrinsics.areEqual(nextNode, cVar); nextNode = nextNode.getNextNode()) {
                if (nextNode instanceof a) {
                    a aVar = (a) nextNode;
                    if (Intrinsics.areEqual(aVar.getHandler(), handler)) {
                        aVar.remove();
                    }
                }
            }
        }
    }
}
