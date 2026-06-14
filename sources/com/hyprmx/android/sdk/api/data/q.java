package com.hyprmx.android.sdk.api.data;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f31525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f31526b;

    public q(b requiredInfo, ArrayList values) {
        Intrinsics.checkNotNullParameter(requiredInfo, "requiredInfo");
        Intrinsics.checkNotNullParameter(values, "values");
        this.f31525a = requiredInfo;
        this.f31526b = values;
    }

    @Override // com.hyprmx.android.sdk.api.data.p
    public final String a() {
        return this.f31525a.a();
    }

    @Override // com.hyprmx.android.sdk.api.data.p
    public final String getName() {
        return this.f31525a.getName();
    }
}
