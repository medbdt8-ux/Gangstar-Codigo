package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f52350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f52351b;

    public k(@NotNull j resource, @Nullable v vVar) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.f52350a = resource;
        this.f52351b = vVar;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        v vVar = this.f52351b;
        if (vVar != null) {
            vVar.destroy();
        }
    }

    @NotNull
    public final j k() {
        return this.f52350a;
    }

    public /* synthetic */ k(j jVar, v vVar, int i10, kotlin.jvm.internal.l lVar) {
        this(jVar, (i10 & 2) != 0 ? null : vVar);
    }
}
