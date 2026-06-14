package kotlinx.coroutines.flow;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface q extends e {
    @Override // kotlinx.coroutines.flow.e
    @Nullable
    Object collect(@NotNull f fVar, @NotNull jc.c<?> cVar);

    @NotNull
    List<Object> getReplayCache();
}
