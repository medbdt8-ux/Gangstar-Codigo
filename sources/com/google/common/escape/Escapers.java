package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class Escapers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j3.b f27440a = new a();

    class a extends com.google.common.escape.b {
        a() {
        }

        @Override // com.google.common.escape.b
        protected char[] a(char c10) {
            return null;
        }

        @Override // com.google.common.escape.b, j3.b
        public String escape(String str) {
            return (String) Preconditions.checkNotNull(str);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f27441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private char f27442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private char f27443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f27444d;

        class a extends com.google.common.escape.a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final char[] f27445f;

            a(Map map, char c10, char c11) {
                super(map, c10, c11);
                this.f27445f = b.this.f27444d != null ? b.this.f27444d.toCharArray() : null;
            }

            @Override // com.google.common.escape.a
            protected char[] d(char c10) {
                return this.f27445f;
            }
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public b addEscape(char c10, String str) {
            Preconditions.checkNotNull(str);
            this.f27441a.put(Character.valueOf(c10), str);
            return this;
        }

        public j3.b build() {
            return new a(this.f27441a, this.f27442b, this.f27443c);
        }

        public b setSafeRange(char c10, char c11) {
            this.f27442b = c10;
            this.f27443c = c11;
            return this;
        }

        public b setUnsafeReplacement(String str) {
            this.f27444d = str;
            return this;
        }

        private b() {
            this.f27441a = new HashMap();
            this.f27442b = (char) 0;
            this.f27443c = (char) 65535;
            this.f27444d = null;
        }
    }

    private static String a(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        return new String(cArr);
    }

    public static b builder() {
        return new b(null);
    }

    public static String computeReplacement(com.google.common.escape.b bVar, char c10) {
        return a(bVar.a(c10));
    }

    public static j3.b nullEscaper() {
        return f27440a;
    }

    public static String computeReplacement(d dVar, int i10) {
        return a(dVar.b(i10));
    }
}
