package pa;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends d implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f81605a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull d grammar) {
        super(null);
        Intrinsics.checkNotNullParameter(grammar, "grammar");
        this.f81605a = grammar;
    }

    @Override // pa.p
    @NotNull
    public d getGrammar() {
        return this.f81605a;
    }
}
