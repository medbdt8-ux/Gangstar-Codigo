package io.odeeo.internal.v0;

import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f75500a = Logger.getLogger(t.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f75501b = a();

    public static final class b implements s {
        public b() {
        }

        @Override // io.odeeo.internal.v0.s
        public g compile(String str) {
            return new m(Pattern.compile(str));
        }

        @Override // io.odeeo.internal.v0.s
        public boolean isPcreLike() {
            return true;
        }
    }

    public static d a(d dVar) {
        return dVar.a();
    }

    public static String b(String str) {
        if (d(str)) {
            return null;
        }
        return str;
    }

    public static String c(String str) {
        return str == null ? "" : str;
    }

    public static boolean d(String str) {
        return str == null || str.isEmpty();
    }

    public static g a(String str) {
        u.checkNotNull(str);
        return f75501b.compile(str);
    }

    public static boolean b() {
        return f75501b.isPcreLike();
    }

    public static s a() {
        return new b();
    }
}
