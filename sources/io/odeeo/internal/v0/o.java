package io.odeeo.internal.v0;

import com.ironsource.D5;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class o {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f75489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f75490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a f75491c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f75492d;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f75493a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Object f75494b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public a f75495c;

            public a() {
            }
        }

        public final a a() {
            a aVar = new a();
            this.f75491c.f75495c = aVar;
            this.f75491c = aVar;
            return aVar;
        }

        public b add(String str, Object obj) {
            return a(str, obj);
        }

        public b addValue(Object obj) {
            return a(obj);
        }

        public b omitNullValues() {
            this.f75492d = true;
            return this;
        }

        public String toString() {
            boolean z10 = this.f75492d;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f75489a);
            sb2.append('{');
            String str = "";
            for (a aVar = this.f75490b.f75495c; aVar != null; aVar = aVar.f75495c) {
                Object obj = aVar.f75494b;
                if (!z10 || obj != null) {
                    sb2.append(str);
                    String str2 = aVar.f75493a;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append(D5.T);
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        public b(String str) {
            a aVar = new a();
            this.f75490b = aVar;
            this.f75491c = aVar;
            this.f75492d = false;
            this.f75489a = (String) u.checkNotNull(str);
        }

        public b add(String str, boolean z10) {
            return a(str, String.valueOf(z10));
        }

        public b addValue(boolean z10) {
            return a(String.valueOf(z10));
        }

        public final b a(Object obj) {
            a().f75494b = obj;
            return this;
        }

        public b add(String str, char c10) {
            return a(str, String.valueOf(c10));
        }

        public b addValue(char c10) {
            return a(String.valueOf(c10));
        }

        public b add(String str, double d10) {
            return a(str, String.valueOf(d10));
        }

        public b addValue(double d10) {
            return a(String.valueOf(d10));
        }

        public final b a(String str, Object obj) {
            a aVarA = a();
            aVarA.f75494b = obj;
            aVarA.f75493a = (String) u.checkNotNull(str);
            return this;
        }

        public b add(String str, float f10) {
            return a(str, String.valueOf(f10));
        }

        public b addValue(float f10) {
            return a(String.valueOf(f10));
        }

        public b add(String str, int i10) {
            return a(str, String.valueOf(i10));
        }

        public b addValue(int i10) {
            return a(String.valueOf(i10));
        }

        public b add(String str, long j10) {
            return a(str, String.valueOf(j10));
        }

        public b addValue(long j10) {
            return a(String.valueOf(j10));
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
