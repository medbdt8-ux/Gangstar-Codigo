package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f50087a;

    public m0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f50087a = context;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0
    public boolean a(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return C3857t.b(this.f50087a, uri);
    }
}
