package com.tapjoy.internal;

import com.tapjoy.TJPurchases;

/* JADX INFO: loaded from: classes8.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Double f53298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f53299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Double f53300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f53301e;

    public f1() {
        this.f53297a = null;
        this.f53298b = null;
        this.f53299c = null;
        this.f53300d = null;
        this.f53301e = null;
        TJPurchases tJPurchases = TJPurchases.INSTANCE;
        this.f53297a = tJPurchases.getPurchaseCurrency();
        this.f53298b = tJPurchases.getPurchaseTotalPrice();
        this.f53299c = tJPurchases.getPurchaseLastTime();
        this.f53300d = tJPurchases.getPurchaseLastPrice();
        this.f53301e = tJPurchases.getPurchaseTotalCount();
    }
}
