package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class b extends kotlin.collections.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Iterator f78122c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final oc.l f78123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet f78124f;

    public b(@NotNull Iterator<Object> source, @NotNull oc.l keySelector) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        this.f78122c = source;
        this.f78123e = keySelector;
        this.f78124f = new HashSet();
    }

    @Override // kotlin.collections.c
    protected void a() {
        while (this.f78122c.hasNext()) {
            Object next = this.f78122c.next();
            if (this.f78124f.add(this.f78123e.invoke(next))) {
                c(next);
                return;
            }
        }
        b();
    }
}
