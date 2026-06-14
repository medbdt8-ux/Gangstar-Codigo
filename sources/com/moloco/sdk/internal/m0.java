package com.moloco.sdk.internal;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m f48191a;

    public m0(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m persistentHttpRequest) {
        Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
        this.f48191a = persistentHttpRequest;
    }

    @Override // com.moloco.sdk.internal.w
    public boolean a(@NotNull String url, long j10, @Nullable s sVar) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVarD;
        Intrinsics.checkNotNullParameter(url, "url");
        if (sVar != null) {
            try {
                cVarD = sVar.d();
            } catch (Exception e10) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "SdkEventUrlTrackerImpl", e10.toString(), null, false, 12, null);
                return false;
            }
        } else {
            cVarD = null;
        }
        Uri uriBuild = Uri.parse(a(url, j10, cVarD)).buildUpon().build();
        com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m mVar = this.f48191a;
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        mVar.a(string);
        return true;
    }

    public final String a(String str, long j10, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar) {
        String strA;
        if (cVar != null && (strA = com.moloco.sdk.internal.utils.b.a(str, cVar.a())) != null) {
            str = strA;
        }
        return com.moloco.sdk.internal.utils.b.a(str, j10);
    }
}
