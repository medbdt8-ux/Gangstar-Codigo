package androidx.compose.foundation.interaction;

import androidx.compose.runtime.Stable;
import jc.c;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Stable
final class MutableInteractionSourceImpl implements MutableInteractionSource {

    @NotNull
    private final l interactions = SharedFlowKt.MutableSharedFlow$default(0, 16, BufferOverflow.f78472b, 1, null);

    @Override // androidx.compose.foundation.interaction.MutableInteractionSource
    @Nullable
    public Object emit(@NotNull Interaction interaction, @NotNull c<? super m> cVar) {
        Object objEmit = getInteractions().emit(interaction, cVar);
        return objEmit == a.getCOROUTINE_SUSPENDED() ? objEmit : m.f77947a;
    }

    @Override // androidx.compose.foundation.interaction.MutableInteractionSource
    public boolean tryEmit(@NotNull Interaction interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        return getInteractions().tryEmit(interaction);
    }

    @Override // androidx.compose.foundation.interaction.InteractionSource
    @NotNull
    public l getInteractions() {
        return this.interactions;
    }
}
