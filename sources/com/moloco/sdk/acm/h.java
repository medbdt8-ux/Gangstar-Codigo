package com.moloco.sdk.acm;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface h {
    @NotNull
    List<EventTag> getEventTags();

    @NotNull
    String getName();

    @NotNull
    h withTag(@NotNull String str, @NotNull String str2);
}
