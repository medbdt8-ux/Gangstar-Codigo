package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.MolocoInitializationListener;
import kotlin.jvm.internal.Intrinsics;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class w {
    public static final void a(@NotNull final MolocoInitializationListener molocoInitializationListener, @NotNull final MolocoInitStatus initStatus) {
        Intrinsics.checkNotNullParameter(molocoInitializationListener, "<this>");
        Intrinsics.checkNotNullParameter(initStatus, "initStatus");
        com.moloco.sdk.internal.scheduling.d.a(new a() { // from class: com.moloco.sdk.internal.publisher.p0
            @Override // oc.a
            public final Object invoke() {
                return w.b(molocoInitializationListener, initStatus);
            }
        });
    }

    public static final kotlin.m b(MolocoInitializationListener molocoInitializationListener, MolocoInitStatus molocoInitStatus) {
        molocoInitializationListener.onMolocoInitializationStatus(molocoInitStatus);
        return kotlin.m.f77947a;
    }
}
