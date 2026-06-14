package com.facebook.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public interface DialogFeature {

    public static final class DefaultImpls {
        public static /* synthetic */ void name$annotations() {
        }
    }

    @NotNull
    String getAction();

    int getMinVersion();

    @NotNull
    String name();
}
