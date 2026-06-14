package io.odeeo.internal.l2;

import io.odeeo.sdk.v;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class f {
    public static final void setAudioOnlySize(@NotNull v vVar, @NotNull a size) {
        Intrinsics.checkNotNullParameter(vVar, "<this>");
        Intrinsics.checkNotNullParameter(size, "size");
        vVar.getAudioOnlyVisualizer$odeeoSdk_release().setLength(size.getLength());
        vVar.getAudioOnlyVisualizer$odeeoSdk_release().setSpace(size.getSpace());
        vVar.getAudioOnlyVisualizer$odeeoSdk_release().setWidth(size.getWidth());
    }
}
