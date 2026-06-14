package com.hyprmx.android.sdk.calendar;

import kotlin.jvm.internal.Lambda;
import oc.l;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends Lambda implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f31633a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar) {
        super(1);
        this.f31633a = fVar;
    }

    @Override // oc.l
    public final Object invoke(Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        this.f31633a.getClass();
        if (sShortValue != 0 && sShortValue > -31 && sShortValue <= 31) {
            return String.valueOf((int) sShortValue);
        }
        throw new IllegalArgumentException("invalid day of the month: " + ((int) sShortValue));
    }
}
