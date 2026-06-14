package io.ktor.websocket;

import io.ktor.util.AttributeKey;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface l {
    @NotNull
    AttributeKey<k> getKey();

    boolean getRsv1();

    boolean getRsv2();

    boolean getRsv3();

    @NotNull
    k install(@NotNull oc.l lVar);
}
