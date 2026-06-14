package com.hyprmx.android.sdk.core;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends Lambda implements oc.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f31692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f31693b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, f fVar) {
        super(1);
        this.f31692a = str;
        this.f31693b = fVar;
    }

    @Override // oc.l
    public final Object invoke(Object obj) {
        HyprMXLog.d("asyncEvaluateScriptForResponse cancelled for Id: " + this.f31692a);
        this.f31693b.resumeWithError(this.f31692a, (Throwable) obj);
        return kotlin.m.f77947a;
    }
}
