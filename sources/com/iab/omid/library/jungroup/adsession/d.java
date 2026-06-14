package com.iab.omid.library.jungroup.adsession;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f33313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f33314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f33315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f33316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f33318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f33319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f33320h;

    public d(k kVar, WebView webView, String str, String str2) {
        e eVar = e.HTML;
        this.f33315c = new ArrayList();
        this.f33316d = new HashMap();
        this.f33313a = kVar;
        this.f33314b = webView;
        this.f33317e = null;
        this.f33320h = eVar;
        this.f33319g = str;
        this.f33318f = str2;
    }

    public final e a() {
        return this.f33320h;
    }

    public final Map b() {
        return Collections.unmodifiableMap(this.f33316d);
    }

    public final String c() {
        return this.f33317e;
    }

    public final WebView d() {
        return this.f33314b;
    }
}
