package com.audiomob.sdk.utility;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.audiomob.sdk.interfaces.utility.ILifecycleOwner;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class LifecycleOwnerWrapperImpl implements ILifecycleOwner {
    @Override // com.audiomob.sdk.interfaces.utility.ILifecycleOwner
    @NotNull
    public Lifecycle.State getCurrentState() {
        return ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState();
    }
}
