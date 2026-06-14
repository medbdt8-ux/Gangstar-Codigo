package com.moloco.sdk.internal.services;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.webkit.WebViewCompat;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49446a;

    public o(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f49446a = context;
    }

    @NotNull
    public final Object a() {
        PackageInfo currentWebViewPackage = WebViewCompat.getCurrentWebViewPackage(this.f49446a);
        if (currentWebViewPackage == null) {
            Result.a aVar = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("No current WebView package exists")));
        }
        int applicationEnabledSetting = this.f49446a.getPackageManager().getApplicationEnabledSetting(currentWebViewPackage.packageName);
        if (applicationEnabledSetting == 2) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("WebView component is disabled by system")));
        }
        if (applicationEnabledSetting == 3) {
            Result.a aVar3 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("WebView component is disabled by user")));
        }
        if (applicationEnabledSetting != 4) {
            Result.a aVar4 = Result.f77513a;
            return Result.m8231constructorimpl(kotlin.m.f77947a);
        }
        Result.a aVar5 = Result.f77513a;
        return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("WebView component is disabled until used")));
    }
}
