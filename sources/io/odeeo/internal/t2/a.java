package io.odeeo.internal.t2;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c[] f75272a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile c[] f75274c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List<c> f75273b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f75275d = new C1016a();

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadLocal<String> f75277a = new ThreadLocal<>();

        public abstract void a(int i10, @Nullable String str, @NotNull String str2, @Nullable Throwable th);

        @Deprecated
        public boolean a(int i10) {
            return true;
        }

        public void d(String str, Object... objArr) {
            a(3, (Throwable) null, str, objArr);
        }

        public void e(String str, Object... objArr) {
            a(6, (Throwable) null, str, objArr);
        }

        public void i(String str, Object... objArr) {
            a(4, (Throwable) null, str, objArr);
        }

        public void log(int i10, String str, Object... objArr) {
            a(i10, (Throwable) null, str, objArr);
        }

        public void v(String str, Object... objArr) {
            a(2, (Throwable) null, str, objArr);
        }

        public void w(String str, Object... objArr) {
            a(5, (Throwable) null, str, objArr);
        }

        public void wtf(String str, Object... objArr) {
            a(7, (Throwable) null, str, objArr);
        }

        @Nullable
        public String a() {
            String str = this.f75277a.get();
            if (str != null) {
                this.f75277a.remove();
            }
            return str;
        }

        public void d(Throwable th, String str, Object... objArr) {
            a(3, th, str, objArr);
        }

        public void e(Throwable th, String str, Object... objArr) {
            a(6, th, str, objArr);
        }

        public void i(Throwable th, String str, Object... objArr) {
            a(4, th, str, objArr);
        }

        public void log(int i10, Throwable th, String str, Object... objArr) {
            a(i10, th, str, objArr);
        }

        public void v(Throwable th, String str, Object... objArr) {
            a(2, th, str, objArr);
        }

        public void w(Throwable th, String str, Object... objArr) {
            a(5, th, str, objArr);
        }

        public void wtf(Throwable th, String str, Object... objArr) {
            a(7, th, str, objArr);
        }

        public void d(Throwable th) {
            a(3, th, (String) null, new Object[0]);
        }

        public void e(Throwable th) {
            a(6, th, (String) null, new Object[0]);
        }

        public void i(Throwable th) {
            a(4, th, (String) null, new Object[0]);
        }

        public void log(int i10, Throwable th) {
            a(i10, th, (String) null, new Object[0]);
        }

        public void v(Throwable th) {
            a(2, th, (String) null, new Object[0]);
        }

        public void w(Throwable th) {
            a(5, th, (String) null, new Object[0]);
        }

        public void wtf(Throwable th) {
            a(7, th, (String) null, new Object[0]);
        }

        public boolean a(@Nullable String str, int i10) {
            return a(i10);
        }

        public final void a(int i10, Throwable th, String str, Object... objArr) {
            String strA = a();
            if (a(strA, i10)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    if (objArr != null && objArr.length > 0) {
                        str = a(str, objArr);
                    }
                    if (th != null) {
                        str = str + "\n" + a(th);
                    }
                } else if (th == null) {
                    return;
                } else {
                    str = a(th);
                }
                a(i10, strA, str, th);
            }
        }

        public String a(@NotNull String str, @NotNull Object[] objArr) {
            return String.format(str, objArr);
        }

        public final String a(Throwable th) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }
    }

    static {
        c[] cVarArr = new c[0];
        f75272a = cVarArr;
        f75274c = cVarArr;
    }

    @NotNull
    public static c asTree() {
        return f75275d;
    }

    public static void d(@NonNls String str, Object... objArr) {
        f75275d.d(str, objArr);
    }

    public static void e(@NonNls String str, Object... objArr) {
        f75275d.e(str, objArr);
    }

    @NotNull
    public static List<c> forest() {
        List<c> listUnmodifiableList;
        List<c> list = f75273b;
        synchronized (list) {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        }
        return listUnmodifiableList;
    }

    public static void i(@NonNls String str, Object... objArr) {
        f75275d.i(str, objArr);
    }

    public static void log(int i10, @NonNls String str, Object... objArr) {
        f75275d.log(i10, str, objArr);
    }

    public static void plant(@NotNull c cVar) {
        if (cVar == null) {
            throw new NullPointerException("tree == null");
        }
        if (cVar == f75275d) {
            throw new IllegalArgumentException("Cannot plant Timber into itself.");
        }
        List<c> list = f75273b;
        synchronized (list) {
            list.add(cVar);
            f75274c = (c[]) list.toArray(new c[list.size()]);
        }
    }

    @NotNull
    public static c tag(String str) {
        for (c cVar : f75274c) {
            cVar.f75277a.set(str);
        }
        return f75275d;
    }

    public static int treeCount() {
        int size;
        List<c> list = f75273b;
        synchronized (list) {
            size = list.size();
        }
        return size;
    }

    public static void uproot(@NotNull c cVar) {
        List<c> list = f75273b;
        synchronized (list) {
            try {
                if (!list.remove(cVar)) {
                    throw new IllegalArgumentException("Cannot uproot tree which is not planted: " + cVar);
                }
                f75274c = (c[]) list.toArray(new c[list.size()]);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void uprootAll() {
        List<c> list = f75273b;
        synchronized (list) {
            list.clear();
            f75274c = f75272a;
        }
    }

    public static void v(@NonNls String str, Object... objArr) {
        f75275d.v(str, objArr);
    }

    public static void w(@NonNls String str, Object... objArr) {
        f75275d.w(str, objArr);
    }

    public static void wtf(@NonNls String str, Object... objArr) {
        f75275d.wtf(str, objArr);
    }

    public static void d(Throwable th, @NonNls String str, Object... objArr) {
        f75275d.d(th, str, objArr);
    }

    public static void e(Throwable th, @NonNls String str, Object... objArr) {
        f75275d.e(th, str, objArr);
    }

    public static void i(Throwable th, @NonNls String str, Object... objArr) {
        f75275d.i(th, str, objArr);
    }

    public static void log(int i10, Throwable th, @NonNls String str, Object... objArr) {
        f75275d.log(i10, th, str, objArr);
    }

    public static void v(Throwable th, @NonNls String str, Object... objArr) {
        f75275d.v(th, str, objArr);
    }

    public static void w(Throwable th, @NonNls String str, Object... objArr) {
        f75275d.w(th, str, objArr);
    }

    public static void wtf(Throwable th, @NonNls String str, Object... objArr) {
        f75275d.wtf(th, str, objArr);
    }

    /* JADX INFO: renamed from: io.odeeo.internal.t2.a$a, reason: collision with other inner class name */
    public static class C1016a extends c {
        @Override // io.odeeo.internal.t2.a.c
        public void a(int i10, String str, @NotNull String str2, Throwable th) {
            throw new AssertionError("Missing override for log method.");
        }

        @Override // io.odeeo.internal.t2.a.c
        public void d(String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.d(str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void e(String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.e(str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void i(String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.i(str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void log(int i10, String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.log(i10, str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void v(String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.v(str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void w(String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.w(str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void wtf(String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.wtf(str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void d(Throwable th, String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.d(th, str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void e(Throwable th, String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.e(th, str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void i(Throwable th, String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.i(th, str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void log(int i10, Throwable th, String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.log(i10, th, str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void v(Throwable th, String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.v(th, str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void w(Throwable th, String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.w(th, str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void wtf(Throwable th, String str, Object... objArr) {
            for (c cVar : a.f75274c) {
                cVar.wtf(th, str, objArr);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void d(Throwable th) {
            for (c cVar : a.f75274c) {
                cVar.d(th);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void e(Throwable th) {
            for (c cVar : a.f75274c) {
                cVar.e(th);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void i(Throwable th) {
            for (c cVar : a.f75274c) {
                cVar.i(th);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void log(int i10, Throwable th) {
            for (c cVar : a.f75274c) {
                cVar.log(i10, th);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void v(Throwable th) {
            for (c cVar : a.f75274c) {
                cVar.v(th);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void w(Throwable th) {
            for (c cVar : a.f75274c) {
                cVar.w(th);
            }
        }

        @Override // io.odeeo.internal.t2.a.c
        public void wtf(Throwable th) {
            for (c cVar : a.f75274c) {
                cVar.wtf(th);
            }
        }
    }

    public static void d(Throwable th) {
        f75275d.d(th);
    }

    public static void e(Throwable th) {
        f75275d.e(th);
    }

    public static void i(Throwable th) {
        f75275d.i(th);
    }

    public static void log(int i10, Throwable th) {
        f75275d.log(i10, th);
    }

    public static void v(Throwable th) {
        f75275d.v(th);
    }

    public static void w(Throwable th) {
        f75275d.w(th);
    }

    public static void wtf(Throwable th) {
        f75275d.wtf(th);
    }

    public static class b extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Pattern f75276b = Pattern.compile("(\\$\\d+)+$");

        @Nullable
        public String a(@NotNull StackTraceElement stackTraceElement) {
            String className = stackTraceElement.getClassName();
            Matcher matcher = f75276b.matcher(className);
            if (matcher.find()) {
                className = matcher.replaceAll("");
            }
            String strSubstring = className.substring(className.lastIndexOf(46) + 1);
            strSubstring.length();
            return strSubstring;
        }

        @Override // io.odeeo.internal.t2.a.c
        public final String a() {
            String strA = super.a();
            if (strA != null) {
                return strA;
            }
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length > 5) {
                return a(stackTrace[5]);
            }
            throw new IllegalStateException("Synthetic stacktrace didn't have enough elements: are you using proguard?");
        }

        @Override // io.odeeo.internal.t2.a.c
        public void a(int i10, String str, @NotNull String str2, Throwable th) {
            int iMin;
            if (str2.length() < 4000) {
                if (i10 == 7) {
                    Log.wtf(str, str2);
                    return;
                } else {
                    Log.println(i10, str, str2);
                    return;
                }
            }
            int length = str2.length();
            int i11 = 0;
            while (i11 < length) {
                int iIndexOf = str2.indexOf(10, i11);
                if (iIndexOf == -1) {
                    iIndexOf = length;
                }
                while (true) {
                    iMin = Math.min(iIndexOf, i11 + 4000);
                    String strSubstring = str2.substring(i11, iMin);
                    if (i10 == 7) {
                        Log.wtf(str, strSubstring);
                    } else {
                        Log.println(i10, str, strSubstring);
                    }
                    if (iMin >= iIndexOf) {
                        break;
                    } else {
                        i11 = iMin;
                    }
                }
                i11 = iMin + 1;
            }
        }
    }

    public static void plant(@NotNull c... cVarArr) {
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                if (cVar != null) {
                    if (cVar == f75275d) {
                        throw new IllegalArgumentException("Cannot plant Timber into itself.");
                    }
                } else {
                    throw new NullPointerException("trees contains null");
                }
            }
            List<c> list = f75273b;
            synchronized (list) {
                Collections.addAll(list, cVarArr);
                f75274c = (c[]) list.toArray(new c[list.size()]);
            }
            return;
        }
        throw new NullPointerException("trees == null");
    }
}
