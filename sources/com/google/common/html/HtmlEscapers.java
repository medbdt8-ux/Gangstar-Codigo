package com.google.common.html;

import com.google.common.escape.Escapers;
import j3.b;

/* JADX INFO: loaded from: classes6.dex */
public final class HtmlEscapers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f27727a = Escapers.builder().addEscape('\"', "&quot;").addEscape('\'', "&#39;").addEscape('&', "&amp;").addEscape('<', "&lt;").addEscape('>', "&gt;").build();

    public static b htmlEscaper() {
        return f27727a;
    }
}
