package com.hyprmx.android.sdk.calendar;

import kotlin.jvm.internal.Lambda;
import oc.l;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends Lambda implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f31636a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(1);
        this.f31636a = fVar;
    }

    @Override // oc.l
    public final Object invoke(Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        this.f31636a.getClass();
        if (sShortValue != 0 && sShortValue <= 12) {
            return String.valueOf((int) sShortValue);
        }
        throw new IllegalArgumentException("invalid month of the year: " + ((int) sShortValue));
    }
}
