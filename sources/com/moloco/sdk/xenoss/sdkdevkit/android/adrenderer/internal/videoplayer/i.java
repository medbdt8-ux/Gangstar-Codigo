package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.view.View;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v;
import kotlin.m;
import kotlinx.coroutines.flow.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface i extends v {
    boolean C();

    @Nullable
    View M();

    @Nullable
    Object a(@NotNull jc.c<? super m> cVar);

    void a(@Nullable String str);

    void b(boolean z10);

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    /* synthetic */ void destroy();

    @NotNull
    u f();

    @NotNull
    u isPlaying();

    @Nullable
    String m();

    @NotNull
    u o();

    void pause();

    void play();

    void seekTo(long j10);
}
