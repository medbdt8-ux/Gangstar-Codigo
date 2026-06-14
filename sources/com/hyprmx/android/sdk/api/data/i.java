package com.hyprmx.android.sdk.api.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f31509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f31513e;

    public i(b requiredInfo, String hint, int i10, int i11, String invalidAnswerMsg) {
        Intrinsics.checkNotNullParameter(requiredInfo, "requiredInfo");
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(invalidAnswerMsg, "invalidAnswerMsg");
        this.f31509a = requiredInfo;
        this.f31510b = hint;
        this.f31511c = i10;
        this.f31512d = i11;
        this.f31513e = invalidAnswerMsg;
    }

    @Override // com.hyprmx.android.sdk.api.data.p
    public final String a() {
        return this.f31509a.a();
    }

    @Override // com.hyprmx.android.sdk.api.data.p
    public final String getName() {
        return this.f31509a.getName();
    }
}
