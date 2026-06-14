package pa;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f81606a = new ArrayList();

    @NotNull
    public final d build() {
        return this.f81606a.size() == 1 ? (d) b0.first(this.f81606a) : new o(this.f81606a);
    }

    @NotNull
    public final e then(@NotNull d grammar) {
        Intrinsics.checkNotNullParameter(grammar, "grammar");
        this.f81606a.add(grammar);
        return this;
    }

    public final void unaryPlus(@NotNull oc.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        this.f81606a.add(aVar.invoke());
    }

    @NotNull
    public final e then(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f81606a.add(new q(value));
        return this;
    }

    public final void unaryPlus(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        this.f81606a.add(dVar);
    }

    public final void unaryPlus(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        this.f81606a.add(new q(str));
    }
}
