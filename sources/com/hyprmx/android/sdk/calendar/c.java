package com.hyprmx.android.sdk.calendar;

import kotlin.jvm.internal.Lambda;
import oc.l;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends Lambda implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f31634a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar) {
        super(1);
        this.f31634a = fVar;
    }

    @Override // oc.l
    public final Object invoke(Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        this.f31634a.getClass();
        switch (sShortValue) {
            case 0:
                return "SU";
            case 1:
                return "MO";
            case 2:
                return "TU";
            case 3:
                return "WE";
            case 4:
                return "TH";
            case 5:
                return "FR";
            case 6:
                return "SA";
            default:
                throw new IllegalArgumentException("invalid day of the week: " + ((int) sShortValue));
        }
    }
}
