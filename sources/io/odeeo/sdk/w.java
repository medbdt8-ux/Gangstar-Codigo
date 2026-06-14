package io.odeeo.sdk;

import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class w<T extends w<T>> {
    public w() {
    }

    public abstract float getActionButtonDelayMillis();

    @NotNull
    public abstract AdUnit.ActionButtonType getActionType();

    public abstract int getColor();

    @NotNull
    public abstract AdPosition getPos();

    public abstract boolean getShouldUsePopup();

    public abstract int getSize();

    public abstract int getWindowFlags();

    public abstract int getX();

    public abstract int getY();

    @NotNull
    public abstract T withUpdatedPosition(@NotNull AdPosition adPosition, int i10, int i11);

    public /* synthetic */ w(kotlin.jvm.internal.l lVar) {
        this();
    }
}
