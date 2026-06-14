package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class p extends o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f79605c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(@NotNull a0 writer, boolean z10) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f79605c = z10;
    }

    @Override // kotlinx.serialization.json.internal.o
    public void printQuoted(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.f79605c) {
            super.printQuoted(value);
        } else {
            super.print(value);
        }
    }
}
