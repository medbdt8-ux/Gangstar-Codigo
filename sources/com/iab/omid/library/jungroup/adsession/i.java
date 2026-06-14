package com.iab.omid.library.jungroup.adsession;

import com.ironsource.C3411b4;

/* JADX INFO: loaded from: classes7.dex */
public enum i {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    /* JADX INFO: Fake field, exist only in values array */
    UNSPECIFIED("unspecified"),
    /* JADX INFO: Fake field, exist only in values array */
    LOADED(C3411b4.i.f36676r),
    /* JADX INFO: Fake field, exist only in values array */
    BEGIN_TO_RENDER("beginToRender"),
    ONE_PIXEL("onePixel"),
    /* JADX INFO: Fake field, exist only in values array */
    VIEWABLE("viewable"),
    /* JADX INFO: Fake field, exist only in values array */
    AUDIBLE("audible"),
    /* JADX INFO: Fake field, exist only in values array */
    OTHER("other");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33334a;

    i(String str) {
        this.f33334a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f33334a;
    }
}
