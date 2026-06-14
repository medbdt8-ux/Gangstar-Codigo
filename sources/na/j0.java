package na;

import io.ktor.http.Parameters;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class j0 extends io.ktor.util.h0 implements Parameters {
    /* JADX WARN: Multi-variable type inference failed */
    public j0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // io.ktor.util.h0
    @NotNull
    public String toString() {
        return "Parameters " + entries();
    }

    public /* synthetic */ j0(Map map, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? kotlin.collections.o0.emptyMap() : map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(@NotNull Map<String, ? extends List<String>> values) {
        super(true, values);
        Intrinsics.checkNotNullParameter(values, "values");
    }
}
