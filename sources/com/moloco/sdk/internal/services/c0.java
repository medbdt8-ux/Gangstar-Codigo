package com.moloco.sdk.internal.services;

import android.content.Context;
import android.content.pm.PackageInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a0 f49293b;

    public c0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f49292a = context;
    }

    @Override // com.moloco.sdk.internal.services.b0
    @NotNull
    public a0 invoke() {
        Object objM8231constructorimpl;
        a0 a0Var = this.f49293b;
        if (a0Var != null) {
            return a0Var;
        }
        try {
            Result.a aVar = Result.f77513a;
            Context context = this.f49292a;
            String string = context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
            PackageInfo packageInfoA = m.a(this.f49292a);
            String packageName = packageInfoA.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            String versionName = packageInfoA.versionName;
            Intrinsics.checkNotNullExpressionValue(versionName, "versionName");
            a0 a0Var2 = new a0(string, packageName, versionName);
            this.f49293b = a0Var2;
            objM8231constructorimpl = Result.m8231constructorimpl(a0Var2);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8236isFailureimpl(objM8231constructorimpl)) {
            objM8231constructorimpl = null;
        }
        a0 a0Var3 = (a0) objM8231constructorimpl;
        return a0Var3 == null ? new a0("", "", "") : a0Var3;
    }
}
