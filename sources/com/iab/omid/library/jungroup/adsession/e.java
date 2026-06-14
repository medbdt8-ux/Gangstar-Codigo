package com.iab.omid.library.jungroup.adsession;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes7.dex */
public enum e {
    HTML(TJAdUnitConstants.String.HTML),
    /* JADX INFO: Fake field, exist only in values array */
    NATIVE("native"),
    JAVASCRIPT("javascript");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33324a;

    e(String str) {
        this.f33324a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f33324a;
    }
}
