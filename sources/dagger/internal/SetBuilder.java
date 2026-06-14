package dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class SetBuilder<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f54368a;

    private SetBuilder(int i10) {
        this.f54368a = new ArrayList(i10);
    }

    public static <T> SetBuilder<T> newSetBuilder(int i10) {
        return new SetBuilder<>(i10);
    }

    public SetBuilder<T> add(T t10) {
        this.f54368a.add(Preconditions.checkNotNull(t10, "Set contributions cannot be null"));
        return this;
    }

    public SetBuilder<T> addAll(Collection<? extends T> collection) {
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            Preconditions.checkNotNull(it.next(), "Set contributions cannot be null");
        }
        this.f54368a.addAll(collection);
        return this;
    }

    public Set<T> build() {
        return this.f54368a.isEmpty() ? Collections.emptySet() : this.f54368a.size() == 1 ? Collections.singleton(this.f54368a.get(0)) : Collections.unmodifiableSet(new HashSet(this.f54368a));
    }
}
