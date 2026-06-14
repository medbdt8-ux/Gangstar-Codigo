package androidx.core.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TreeIterator<T> implements Iterator<T>, pc.a {

    @NotNull
    private final oc.l getChildIterator;

    @NotNull
    private Iterator<? extends T> iterator;

    @NotNull
    private final List<Iterator<T>> stack = new ArrayList();

    public TreeIterator(@NotNull Iterator<? extends T> it, @NotNull oc.l lVar) {
        this.getChildIterator = lVar;
        this.iterator = it;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void prepareNextIterator(T t10) {
        Iterator<? extends T> it = (Iterator) this.getChildIterator.invoke(t10);
        if (it != null && it.hasNext()) {
            this.stack.add((Iterator<T>) this.iterator);
            this.iterator = it;
        } else {
            while (!this.iterator.hasNext() && !this.stack.isEmpty()) {
                this.iterator = (Iterator) kotlin.collections.b0.last((List) this.stack);
                kotlin.collections.b0.removeLast(this.stack);
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iterator.hasNext();
    }

    @Override // java.util.Iterator
    public T next() {
        T next = this.iterator.next();
        prepareNextIterator(next);
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
