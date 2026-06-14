package com.audiomob.sdk.interfaces.utility;

import androidx.lifecycle.Lifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface ILifecycleOwner {
    @NotNull
    Lifecycle.State getCurrentState();
}
