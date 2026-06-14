package androidx.compose.foundation.interaction;

import androidx.compose.runtime.Stable;
import jc.c;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Stable
public interface MutableInteractionSource extends InteractionSource {
    @Nullable
    Object emit(@NotNull Interaction interaction, @NotNull c<? super m> cVar);

    boolean tryEmit(@NotNull Interaction interaction);
}
