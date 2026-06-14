package com.apm.insight.f;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.entity.c;
import com.apm.insight.k.g;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.m;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f6321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f6324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f6326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<String> f6327h;

    public final JSONObject b() {
        return this.f6321b;
    }

    public final String c() {
        return this.f6322c;
    }

    public final String d() {
        return this.f6324e;
    }

    public final String e() {
        return this.f6325f;
    }

    public final String f() {
        return this.f6326g;
    }

    public final List<String> g() {
        return this.f6327h;
    }

    public static void a(final Throwable th, final String str, @NonNull final String str2) {
        try {
            m.a().a(new Runnable() { // from class: com.apm.insight.f.b.1

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private /* synthetic */ boolean f6330c = true;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private /* synthetic */ Map f6331d = null;

                @Override // java.lang.Runnable
                public final void run() {
                    b.a(null, th, str, this.f6330c, null, "EnsureNotReachHere", str2);
                }
            });
        } catch (Throwable unused) {
        }
    }

    public final void b(String str) {
        this.f6322c = str;
    }

    public final void c(String str) {
        this.f6324e = str;
    }

    public final void d(String str) {
        this.f6325f = str;
    }

    public final void e(String str) {
        this.f6326g = str;
    }

    public static void a(final Object obj, final Throwable th, final String str, final String str2, @NonNull final String str3) {
        try {
            m.a().a(new Runnable() { // from class: com.apm.insight.f.b.2

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private /* synthetic */ boolean f6336d = true;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private /* synthetic */ Map f6337e = null;

                @Override // java.lang.Runnable
                public final void run() {
                    b.a(obj, th, str, this.f6336d, null, str2, str3);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Object obj, Throwable th, String str, boolean z10, Map<String, String> map, String str2, @NonNull String str3) {
        if (th == null) {
            return;
        }
        try {
            StackTraceElement[] stackTrace = th.getStackTrace();
            StackTraceElement stackTraceElement = stackTrace[0];
            if (stackTraceElement == null) {
                return;
            }
            String strA = com.apm.insight.l.m.a(th);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            c cVarA = c.a(stackTraceElement, strA, str, Thread.currentThread().getName(), z10, str2, str3);
            if (obj != null) {
                cVarA.a("exception_line_num", (Object) com.apm.insight.entity.b.a(obj, th, stackTrace));
            }
            a(null, cVarA);
            f.a().a(CrashType.ENSURE, cVarA);
            g.a(obj, cVarA);
            com.apm.insight.a.b((Object) "[reportException] ".concat(String.valueOf(str)));
        } catch (Throwable th2) {
            com.apm.insight.a.b(th2);
        }
    }

    public static void a(final StackTraceElement[] stackTraceElementArr, @Nullable final String str, final String str2) {
        try {
            m.a().a(new Runnable() { // from class: com.apm.insight.f.b.3

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private /* synthetic */ int f6341b = 5;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private /* synthetic */ Map f6344e = null;

                @Override // java.lang.Runnable
                public final void run() {
                    b.a(stackTraceElementArr, this.f6341b, str, str2, "core_exception_monitor", (Map) null);
                }
            });
        } catch (Throwable unused) {
        }
    }

    private static void a(Map<String, String> map, c cVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
                cVar.a("custom", jSONObject);
            }
        } catch (Throwable unused) {
        }
    }

    static /* synthetic */ void a(StackTraceElement[] stackTraceElementArr, int i10, String str, String str2, String str3, Map map) {
        StackTraceElement stackTraceElement;
        String string;
        if (stackTraceElementArr != null) {
            try {
                if (stackTraceElementArr.length > i10 + 1 && (stackTraceElement = stackTraceElementArr[i10]) != null) {
                    if (stackTraceElementArr.length <= 0) {
                        string = null;
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        while (i10 < stackTraceElementArr.length) {
                            com.apm.insight.l.m.a(stackTraceElementArr[i10], sb2);
                            i10++;
                        }
                        string = sb2.toString();
                    }
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    c cVarA = c.a(stackTraceElement, string, str, Thread.currentThread().getName(), true, str2, str3);
                    a(null, cVarA);
                    f.a().a(CrashType.ENSURE, cVarA);
                    g.a(cVarA);
                    com.apm.insight.a.b((Object) "[report] ".concat(String.valueOf(str)));
                }
            } catch (Throwable th) {
                com.apm.insight.a.b(th);
            }
        }
    }

    public final String a() {
        return this.f6320a;
    }

    public final void a(String str) {
        this.f6320a = str;
    }

    public final void a(JSONObject jSONObject) {
        this.f6321b = jSONObject;
    }

    public final void a(boolean z10) {
        this.f6323d = z10;
    }

    public final void a(List<String> list) {
        this.f6327h = list;
    }
}
