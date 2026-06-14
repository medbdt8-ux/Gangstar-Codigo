package io.bidmachine.iab.vast.processor;

import io.bidmachine.iab.vast.tags.VastXmlTag;

/* JADX INFO: loaded from: classes9.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f56994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f56995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f56996c;

    c() {
        this(true, true, true);
    }

    boolean a() {
        return this.f56995b;
    }

    boolean b() {
        return this.f56996c;
    }

    boolean c() {
        return this.f56994a;
    }

    c(VastXmlTag vastXmlTag) {
        this(vastXmlTag.getBooleanAttributeValueByName("followAdditionalWrappers", true), vastXmlTag.getBooleanAttributeValueByName("allowMultipleAds", true), vastXmlTag.getBooleanAttributeValueByName("fallbackOnNoAd", true));
    }

    private c(boolean z10, boolean z11, boolean z12) {
        this.f56994a = z10;
        this.f56995b = z11;
        this.f56996c = z12;
    }
}
