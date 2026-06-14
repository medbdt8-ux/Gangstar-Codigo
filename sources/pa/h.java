package pa;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f81610b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull String name, @NotNull d grammar) {
        super(null);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(grammar, "grammar");
        this.f81609a = name;
        this.f81610b = grammar;
    }

    @NotNull
    public final d getGrammar() {
        return this.f81610b;
    }

    @NotNull
    public final String getName() {
        return this.f81609a;
    }
}
