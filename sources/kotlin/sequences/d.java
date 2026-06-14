package kotlin.sequences;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface d extends f {
    @NotNull
    f drop(int i10);

    @Override // kotlin.sequences.f
    @NotNull
    /* synthetic */ Iterator iterator();

    @NotNull
    f take(int i10);
}
