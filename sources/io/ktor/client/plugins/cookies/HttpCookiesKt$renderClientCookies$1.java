package io.ktor.client.plugins.cookies;

import io.ktor.http.Cookie;
import io.ktor.http.CookieKt;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import oc.l;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class HttpCookiesKt$renderClientCookies$1 extends FunctionReferenceImpl implements l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HttpCookiesKt$renderClientCookies$1 f68955e = new HttpCookiesKt$renderClientCookies$1();

    HttpCookiesKt$renderClientCookies$1() {
        super(1, CookieKt.class, "renderCookieHeader", "renderCookieHeader(Lio/ktor/http/Cookie;)Ljava/lang/String;", 1);
    }

    @Override // oc.l
    public final String invoke(Cookie p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return CookieKt.renderCookieHeader(p02);
    }
}
