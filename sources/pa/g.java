package pa;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g extends d implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f81608a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull d grammar) {
        super(null);
        Intrinsics.checkNotNullParameter(grammar, "grammar");
        this.f81608a = grammar;
    }

    @Override // pa.p
    @NotNull
    public d getGrammar() {
        return this.f81608a;
    }
}
