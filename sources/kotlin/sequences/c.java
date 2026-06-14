package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.l f78127b;

    public c(@NotNull f source, @NotNull oc.l keySelector) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        this.f78126a = source;
        this.f78127b = keySelector;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<Object> iterator() {
        return new b(this.f78126a.iterator(), this.f78127b);
    }
}
