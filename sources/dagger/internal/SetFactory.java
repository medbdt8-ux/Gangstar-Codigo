package dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class SetFactory<T> implements dagger.internal.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final dagger.internal.b f54369c = InstanceFactory.create(Collections.emptySet());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f54370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f54371b;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f54372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f54373b;

        public b addCollectionProvider(c cVar) {
            this.f54373b.add(cVar);
            return this;
        }

        public b addProvider(c cVar) {
            this.f54372a.add(cVar);
            return this;
        }

        public SetFactory<Object> build() {
            return new SetFactory<>(this.f54372a, this.f54373b);
        }

        private b(int i10, int i11) {
            this.f54372a = DaggerCollections.presizedList(i10);
            this.f54373b = DaggerCollections.presizedList(i11);
        }

        @Deprecated
        public b addCollectionProvider(gc.a aVar) {
            return addCollectionProvider(Providers.asDaggerProvider(aVar));
        }

        @Deprecated
        public b addProvider(gc.a aVar) {
            return addProvider(Providers.asDaggerProvider(aVar));
        }
    }

    public static <T> b builder(int i10, int i11) {
        return new b(i10, i11);
    }

    public static <T> dagger.internal.b empty() {
        return f54369c;
    }

    private SetFactory(List list, List list2) {
        this.f54370a = list;
        this.f54371b = list2;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    public Set<T> get() {
        int size = this.f54370a.size();
        ArrayList arrayList = new ArrayList(this.f54371b.size());
        int size2 = this.f54371b.size();
        for (int i10 = 0; i10 < size2; i10++) {
            Collection collection = (Collection) ((c) this.f54371b.get(i10)).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetB = DaggerCollections.b(size);
        int size3 = this.f54370a.size();
        for (int i11 = 0; i11 < size3; i11++) {
            hashSetB.add(Preconditions.checkNotNull(((c) this.f54370a.get(i11)).get()));
        }
        int size4 = arrayList.size();
        for (int i12 = 0; i12 < size4; i12++) {
            Iterator it = ((Collection) arrayList.get(i12)).iterator();
            while (it.hasNext()) {
                hashSetB.add(Preconditions.checkNotNull(it.next()));
            }
        }
        return Collections.unmodifiableSet(hashSetB);
    }
}
