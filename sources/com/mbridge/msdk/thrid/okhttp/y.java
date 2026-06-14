package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.r;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final s f45568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f45569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final r f45570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final z f45571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Map<Class<?>, Object> f45572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile c f45573f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        s f45574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f45575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        r.a f45576c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        z f45577d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Map<Class<?>, Object> f45578e;

        public a() {
            this.f45578e = Collections.emptyMap();
            this.f45575b = "GET";
            this.f45576c = new r.a();
        }

        public a a(s sVar) {
            if (sVar == null) {
                throw new NullPointerException("url == null");
            }
            this.f45574a = sVar;
            return this;
        }

        public a b(String str) {
            if (str == null) {
                throw new NullPointerException("url == null");
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str = "https:" + str.substring(4);
            }
            return a(s.b(str));
        }

        public a c() {
            return a("GET", (z) null);
        }

        public a d() {
            return a("HEAD", (z) null);
        }

        public a c(z zVar) {
            return a("POST", zVar);
        }

        public a d(z zVar) {
            return a("PUT", zVar);
        }

        public a a(String str, String str2) {
            this.f45576c.a(str, str2);
            return this;
        }

        public a a(String str) {
            this.f45576c.b(str);
            return this;
        }

        a(y yVar) {
            this.f45578e = Collections.emptyMap();
            this.f45574a = yVar.f45568a;
            this.f45575b = yVar.f45569b;
            this.f45577d = yVar.f45571d;
            this.f45578e = yVar.f45572e.isEmpty() ? Collections.emptyMap() : new LinkedHashMap<>(yVar.f45572e);
            this.f45576c = yVar.f45570c.a();
        }

        public a a(r rVar) {
            this.f45576c = rVar.a();
            return this;
        }

        public a a(c cVar) {
            String string = cVar.toString();
            return string.isEmpty() ? a("Cache-Control") : b("Cache-Control", string);
        }

        public a b(String str, String str2) {
            this.f45576c.c(str, str2);
            return this;
        }

        public a b() {
            return a(com.mbridge.msdk.thrid.okhttp.internal.c.f45068d);
        }

        public a a(z zVar) {
            return a("DELETE", zVar);
        }

        public a b(z zVar) {
            return a("PATCH", zVar);
        }

        public a a(String str, z zVar) {
            if (str != null) {
                if (str.length() != 0) {
                    if (zVar != null && !com.mbridge.msdk.thrid.okhttp.internal.http.f.a(str)) {
                        throw new IllegalArgumentException("method " + str + " must not have a request body.");
                    }
                    if (zVar == null && com.mbridge.msdk.thrid.okhttp.internal.http.f.d(str)) {
                        throw new IllegalArgumentException("method " + str + " must have a request body.");
                    }
                    this.f45575b = str;
                    this.f45577d = zVar;
                    return this;
                }
                throw new IllegalArgumentException("method.length() == 0");
            }
            throw new NullPointerException("method == null");
        }

        public y a() {
            if (this.f45574a != null) {
                return new y(this);
            }
            throw new IllegalStateException("url == null");
        }
    }

    y(a aVar) {
        this.f45568a = aVar.f45574a;
        this.f45569b = aVar.f45575b;
        this.f45570c = aVar.f45576c.a();
        this.f45571d = aVar.f45577d;
        this.f45572e = com.mbridge.msdk.thrid.okhttp.internal.c.a(aVar.f45578e);
    }

    public String a(String str) {
        return this.f45570c.b(str);
    }

    public c b() {
        c cVar = this.f45573f;
        if (cVar != null) {
            return cVar;
        }
        c cVarA = c.a(this.f45570c);
        this.f45573f = cVarA;
        return cVarA;
    }

    public r c() {
        return this.f45570c;
    }

    public boolean d() {
        return this.f45568a.h();
    }

    public String e() {
        return this.f45569b;
    }

    public a f() {
        return new a(this);
    }

    public s g() {
        return this.f45568a;
    }

    public String toString() {
        return "Request{method=" + this.f45569b + ", url=" + this.f45568a + ", tags=" + this.f45572e + '}';
    }

    public z a() {
        return this.f45571d;
    }
}
