package com.audiomob.sdk.interfaces.managers;

import java.util.List;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface IClickthroughManager {
    @NotNull
    List<l> getOnClickthroughPerformed();

    void setOnClickthroughPerformed(@NotNull List<l> list);
}
