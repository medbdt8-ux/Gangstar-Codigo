package com.unity3d.ads.core.data.model;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class OfferwallShowEvent {

    public static final class Show extends OfferwallShowEvent {

        @NotNull
        public static final Show INSTANCE = new Show();

        private Show() {
            super(null);
        }
    }

    public /* synthetic */ OfferwallShowEvent(l lVar) {
        this();
    }

    private OfferwallShowEvent() {
    }
}
