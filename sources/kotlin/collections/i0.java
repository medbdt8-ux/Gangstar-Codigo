package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class i0 implements Iterable, pc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.a f77660a;

    public i0(@NotNull oc.a iteratorFactory) {
        Intrinsics.checkNotNullParameter(iteratorFactory, "iteratorFactory");
        this.f77660a = iteratorFactory;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<IndexedValue<Object>> iterator() {
        return new j0((Iterator) this.f77660a.invoke());
    }
}
