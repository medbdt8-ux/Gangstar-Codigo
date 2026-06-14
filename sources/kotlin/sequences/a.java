package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f78119a;

    public a(@NotNull f sequence) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f78119a = new AtomicReference(sequence);
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<Object> iterator() {
        f fVar = (f) this.f78119a.getAndSet(null);
        if (fVar != null) {
            return fVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
