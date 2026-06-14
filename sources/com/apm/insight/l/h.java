package com.apm.insight.l;

import com.facebook.internal.security.CertificateUtil;
import com.ironsource.C3411b4;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Writer f6499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f6500b = new ArrayList();

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f6501a = new a("EMPTY_ARRAY", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f6502b = new a("NONEMPTY_ARRAY", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f6503c = new a("EMPTY_OBJECT", 2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f6504d = new a("DANGLING_KEY", 3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f6505e = new a("NONEMPTY_OBJECT", 4);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f6506f = new a("NULL", 5);

        private a(String str, int i10) {
        }
    }

    private h(Writer writer) {
        this.f6499a = writer;
    }

    private h a() throws JSONException, IOException {
        return a(a.f6501a, C3411b4.j.f36700d);
    }

    private h b() throws JSONException, IOException {
        a aVar = a.f6501a;
        return a(C3411b4.j.f36702e);
    }

    private h c() throws JSONException, IOException {
        return a(a.f6503c, "{");
    }

    private h d() throws JSONException, IOException {
        a aVar = a.f6501a;
        return a("}");
    }

    private a e() throws JSONException {
        return this.f6500b.get(r0.size() - 1);
    }

    private void f() throws JSONException, IOException {
        if (this.f6500b.isEmpty()) {
            return;
        }
        a aVarE = e();
        if (aVarE == a.f6501a) {
            a(a.f6502b);
            return;
        }
        if (aVarE == a.f6502b) {
            this.f6499a.write(44);
        } else if (aVarE == a.f6504d) {
            this.f6499a.write(CertificateUtil.DELIMITER);
            a(a.f6505e);
        } else if (aVarE != a.f6506f) {
            throw new JSONException("Nesting problem");
        }
    }

    public final String toString() {
        return "";
    }

    private h a(a aVar, String str) throws JSONException, IOException {
        f();
        this.f6500b.add(aVar);
        this.f6499a.write(str);
        return this;
    }

    private void b(String str) throws IOException {
        this.f6499a.write("\"");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\f') {
                this.f6499a.write("\\f");
            } else if (cCharAt != '\r') {
                if (cCharAt != '\"' && cCharAt != '/' && cCharAt != '\\') {
                    switch (cCharAt) {
                        case '\b':
                            this.f6499a.write("\\b");
                            continue;
                        case '\t':
                            this.f6499a.write("\\t");
                            continue;
                        case '\n':
                            this.f6499a.write("\\n");
                            continue;
                        default:
                            if (cCharAt <= 31) {
                                this.f6499a.write(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                            }
                            break;
                    }
                } else {
                    this.f6499a.write(92);
                }
                this.f6499a.write(cCharAt);
            } else {
                this.f6499a.write("\\r");
            }
        }
        this.f6499a.write("\"");
    }

    private h c(String str) throws JSONException, IOException {
        a aVarE = e();
        if (aVarE == a.f6505e) {
            this.f6499a.write(44);
        } else if (aVarE != a.f6503c) {
            throw new JSONException("Nesting problem");
        }
        a(a.f6504d);
        b(str);
        return this;
    }

    private h a(String str) throws JSONException, IOException {
        e();
        this.f6500b.remove(r0.size() - 1);
        this.f6499a.write(str);
        return this;
    }

    private void a(a aVar) {
        this.f6500b.set(r0.size() - 1, aVar);
    }

    private h a(Object obj) throws JSONException, IOException {
        if (obj instanceof JSONArray) {
            a((JSONArray) obj);
            return this;
        }
        if (obj instanceof JSONObject) {
            a((JSONObject) obj);
            return this;
        }
        f();
        if (obj != null && obj != JSONObject.NULL) {
            if (obj instanceof Boolean) {
                this.f6499a.write(String.valueOf(obj));
            } else if (obj instanceof Number) {
                this.f6499a.write(JSONObject.numberToString((Number) obj));
            } else {
                b(obj.toString());
            }
        } else {
            this.f6499a.write("null");
        }
        return this;
    }

    public static void a(JSONObject jSONObject, Writer writer) throws Throwable {
        new h(writer).a(jSONObject);
        writer.flush();
    }

    public static void a(JSONArray jSONArray, Writer writer) throws Throwable {
        new h(writer).a(jSONArray);
        writer.flush();
    }

    private void a(JSONObject jSONObject) throws JSONException, IOException {
        c();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            c(next).a(jSONObject.get(next));
        }
        d();
    }

    private void a(JSONArray jSONArray) throws JSONException, IOException {
        a();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            a(jSONArray.get(i10));
        }
        b();
    }
}
