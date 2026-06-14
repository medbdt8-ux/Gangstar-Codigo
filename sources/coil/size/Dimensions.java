package coil.size;

import androidx.annotation.Px;
import coil.size.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: coil.size.-Dimensions, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class Dimensions {
    @NotNull
    public static final a.C0125a Dimension(@Px int i10) {
        return new a.C0125a(i10);
    }

    public static final int pxOrElse(@NotNull a aVar, @NotNull oc.a aVar2) {
        return aVar instanceof a.C0125a ? ((a.C0125a) aVar).f5820a : ((Number) aVar2.invoke()).intValue();
    }
}
