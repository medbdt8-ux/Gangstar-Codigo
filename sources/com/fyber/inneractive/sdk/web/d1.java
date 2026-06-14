package com.fyber.inneractive.sdk.web;

import android.webkit.WebResourceRequest;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f18877c;

    public d1(WebResourceRequest webResourceRequest) {
        this.f18875a = webResourceRequest.getUrl().toString();
        this.f18876b = webResourceRequest.getMethod();
        this.f18877c = new HashMap(webResourceRequest.getRequestHeaders() == null ? Collections.emptyMap() : webResourceRequest.getRequestHeaders());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d1.class != obj.getClass()) {
            return false;
        }
        d1 d1Var = (d1) obj;
        if (this.f18875a.equals(d1Var.f18875a) && this.f18876b.equals(d1Var.f18876b)) {
            return this.f18877c.equals(d1Var.f18877c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18877c.hashCode() + ((this.f18876b.hashCode() + (this.f18875a.hashCode() * 31)) * 31);
    }
}
