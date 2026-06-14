package com.google.common.base;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class MoreObjects {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f26048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0338b f26049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0338b f26050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26051d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f26052e;

        private static final class a extends C0338b {
            private a() {
            }
        }

        /* JADX INFO: renamed from: com.google.common.base.MoreObjects$b$b, reason: collision with other inner class name */
        static class C0338b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f26053a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f26054b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            C0338b f26055c;

            C0338b() {
            }
        }

        private C0338b a() {
            C0338b c0338b = new C0338b();
            this.f26050c.f26055c = c0338b;
            this.f26050c = c0338b;
            return c0338b;
        }

        private b b(Object obj) {
            a().f26054b = obj;
            return this;
        }

        private b c(String str, Object obj) {
            C0338b c0338bA = a();
            c0338bA.f26054b = obj;
            c0338bA.f26053a = (String) Preconditions.checkNotNull(str);
            return this;
        }

        private a d() {
            a aVar = new a();
            this.f26050c.f26055c = aVar;
            this.f26050c = aVar;
            return aVar;
        }

        private b e(Object obj) {
            d().f26054b = obj;
            return this;
        }

        private b f(String str, Object obj) {
            a aVarD = d();
            aVarD.f26054b = obj;
            aVarD.f26053a = (String) Preconditions.checkNotNull(str);
            return this;
        }

        private static boolean g(Object obj) {
            return obj instanceof CharSequence ? ((CharSequence) obj).length() == 0 : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj instanceof Optional ? !((Optional) obj).isPresent() : obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        public b add(String str, Object obj) {
            return c(str, obj);
        }

        public b addValue(Object obj) {
            return b(obj);
        }

        public b omitNullValues() {
            this.f26051d = true;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r7 = this;
                boolean r0 = r7.f26051d
                boolean r1 = r7.f26052e
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r3 = 32
                r2.<init>(r3)
                java.lang.String r3 = r7.f26048a
                r2.append(r3)
                r3 = 123(0x7b, float:1.72E-43)
                r2.append(r3)
                com.google.common.base.MoreObjects$b$b r3 = r7.f26049b
                com.google.common.base.MoreObjects$b$b r3 = r3.f26055c
                java.lang.String r4 = ""
            L1b:
                if (r3 == 0) goto L65
                java.lang.Object r5 = r3.f26054b
                boolean r6 = r3 instanceof com.google.common.base.MoreObjects.b.a
                if (r6 != 0) goto L30
                if (r5 != 0) goto L28
                if (r0 != 0) goto L62
                goto L30
            L28:
                if (r1 == 0) goto L30
                boolean r6 = g(r5)
                if (r6 != 0) goto L62
            L30:
                r2.append(r4)
                java.lang.String r4 = r3.f26053a
                if (r4 == 0) goto L3f
                r2.append(r4)
                r4 = 61
                r2.append(r4)
            L3f:
                if (r5 == 0) goto L5d
                java.lang.Class r4 = r5.getClass()
                boolean r4 = r4.isArray()
                if (r4 == 0) goto L5d
                java.lang.Object[] r4 = new java.lang.Object[]{r5}
                java.lang.String r4 = java.util.Arrays.deepToString(r4)
                int r5 = r4.length()
                r6 = 1
                int r5 = r5 - r6
                r2.append(r4, r6, r5)
                goto L60
            L5d:
                r2.append(r5)
            L60:
                java.lang.String r4 = ", "
            L62:
                com.google.common.base.MoreObjects$b$b r3 = r3.f26055c
                goto L1b
            L65:
                r0 = 125(0x7d, float:1.75E-43)
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.base.MoreObjects.b.toString():java.lang.String");
        }

        private b(String str) {
            C0338b c0338b = new C0338b();
            this.f26049b = c0338b;
            this.f26050c = c0338b;
            this.f26051d = false;
            this.f26052e = false;
            this.f26048a = (String) Preconditions.checkNotNull(str);
        }

        public b add(String str, boolean z10) {
            return f(str, String.valueOf(z10));
        }

        public b addValue(boolean z10) {
            return e(String.valueOf(z10));
        }

        public b add(String str, char c10) {
            return f(str, String.valueOf(c10));
        }

        public b addValue(char c10) {
            return e(String.valueOf(c10));
        }

        public b add(String str, double d10) {
            return f(str, String.valueOf(d10));
        }

        public b addValue(double d10) {
            return e(String.valueOf(d10));
        }

        public b add(String str, float f10) {
            return f(str, String.valueOf(f10));
        }

        public b addValue(float f10) {
            return e(String.valueOf(f10));
        }

        public b add(String str, int i10) {
            return f(str, String.valueOf(i10));
        }

        public b addValue(int i10) {
            return e(String.valueOf(i10));
        }

        public b add(String str, long j10) {
            return f(str, String.valueOf(j10));
        }

        public b addValue(long j10) {
            return e(String.valueOf(j10));
        }
    }

    public static <T> T firstNonNull(T t10, T t11) {
        if (t10 != null) {
            return t10;
        }
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b toStringHelper(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }

    public static b toStringHelper(Class<?> cls) {
        return new b(cls.getSimpleName());
    }

    public static b toStringHelper(String str) {
        return new b(str);
    }
}
