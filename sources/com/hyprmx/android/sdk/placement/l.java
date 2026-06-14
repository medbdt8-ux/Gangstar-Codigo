package com.hyprmx.android.sdk.placement;

import com.ironsource.Df;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l extends FunctionReferenceImpl implements oc.l {
    public l(Object obj) {
        super(1, obj, HyprMXLoadAdListener.class, Df.f34663j, "onAdLoaded(Z)V", 0);
    }

    @Override // oc.l
    public final Object invoke(Object obj) {
        ((HyprMXLoadAdListener) this.receiver).onAdLoaded(((Boolean) obj).booleanValue());
        return kotlin.m.f77947a;
    }
}
