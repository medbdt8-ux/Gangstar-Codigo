package androidx.work;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class InputMerger {
    @NotNull
    public abstract Data merge(@NotNull List<Data> list);
}
