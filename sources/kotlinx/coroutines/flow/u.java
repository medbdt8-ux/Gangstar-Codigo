package kotlinx.coroutines.flow;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface u extends q {
    @Override // kotlinx.coroutines.flow.q, kotlinx.coroutines.flow.e
    @Nullable
    /* synthetic */ Object collect(@NotNull f fVar, @NotNull jc.c cVar);

    @Override // kotlinx.coroutines.flow.q
    @NotNull
    /* synthetic */ List getReplayCache();

    Object getValue();
}
