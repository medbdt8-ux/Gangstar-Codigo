package dagger.internal;

/* JADX INFO: loaded from: classes8.dex */
public final class Providers {

    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ gc.a f54367a;

        a(gc.a aVar) {
            this.f54367a = aVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // dagger.internal.c, gc.a
        public T get() {
            return this.f54367a.get();
        }
    }

    public static <T> c asDaggerProvider(gc.a aVar) {
        Preconditions.checkNotNull(aVar);
        return aVar instanceof c ? (c) aVar : new a(aVar);
    }
}
