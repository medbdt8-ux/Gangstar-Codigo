package androidx.compose.runtime;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
abstract class SourceInformationGroupPath {
    public /* synthetic */ SourceInformationGroupPath(l lVar) {
        this();
    }

    @NotNull
    public abstract Object getIdentity(@NotNull SlotTable slotTable);

    private SourceInformationGroupPath() {
    }
}
