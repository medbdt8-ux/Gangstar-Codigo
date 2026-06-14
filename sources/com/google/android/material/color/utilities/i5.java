package com.google.android.material.color.utilities;

import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i5 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialDynamicColors f25738a;

    public /* synthetic */ i5(MaterialDynamicColors materialDynamicColors) {
        this.f25738a = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return this.f25738a.highestSurface((DynamicScheme) obj);
    }
}
