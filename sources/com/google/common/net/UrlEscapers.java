package com.google.common.net;

import j3.b;
import k3.c;

/* JADX INFO: loaded from: classes.dex */
public final class UrlEscapers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f27995a = new c("-_.*", true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f27996b = new c("-._~!$'()*,;&=@:+", false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f27997c = new c("-._~!$'()*,;&=@:+/?", false);

    public static b urlFormParameterEscaper() {
        return f27995a;
    }

    public static b urlFragmentEscaper() {
        return f27997c;
    }

    public static b urlPathSegmentEscaper() {
        return f27996b;
    }
}
