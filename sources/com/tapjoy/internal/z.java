package com.tapjoy.internal;

import com.facebook.internal.security.CertificateUtil;
import com.ironsource.C3411b4;
import com.tapjoy.TJAdUnitConstants;
import java.io.Closeable;
import java.io.IOException;
import java.io.StringWriter;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringWriter f53489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f53490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53491c;

    public z(StringWriter stringWriter) {
        ArrayList arrayList = new ArrayList();
        this.f53490b = arrayList;
        arrayList.add(w.f53459f);
        this.f53491c = CertificateUtil.DELIMITER;
        this.f53489a = stringWriter;
    }

    public final void a(boolean z10) throws IOException {
        ArrayList arrayList = this.f53490b;
        int iOrdinal = ((w) arrayList.get(arrayList.size() - 1)).ordinal();
        if (iOrdinal == 0) {
            w wVar = w.f53455b;
            ArrayList arrayList2 = this.f53490b;
            arrayList2.set(arrayList2.size() - 1, wVar);
            return;
        }
        if (iOrdinal == 1) {
            this.f53489a.append(',');
            return;
        }
        if (iOrdinal == 3) {
            this.f53489a.append((CharSequence) this.f53491c);
            w wVar2 = w.f53458e;
            ArrayList arrayList3 = this.f53490b;
            arrayList3.set(arrayList3.size() - 1, wVar2);
            return;
        }
        if (iOrdinal != 5) {
            if (iOrdinal == 6) {
                throw new IllegalStateException("JSON must have only one top-level value.");
            }
            throw new IllegalStateException("Nesting problem: " + this.f53490b);
        }
        if (!z10) {
            throw new IllegalStateException("JSON must start with an array or an object.");
        }
        w wVar3 = w.f53460g;
        ArrayList arrayList4 = this.f53490b;
        arrayList4.set(arrayList4.size() - 1, wVar3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f53489a.close();
        if (((w) this.f53490b.get(r0.size() - 1)) != w.f53460g) {
            throw new IOException("Incomplete document");
        }
    }

    public final z a(w wVar, w wVar2, String str) throws IOException {
        w wVar3 = (w) this.f53490b.get(r0.size() - 1);
        if (wVar3 != wVar2 && wVar3 != wVar) {
            throw new IllegalStateException("Nesting problem: " + this.f53490b);
        }
        this.f53490b.remove(r3.size() - 1);
        this.f53489a.write(str);
        return this;
    }

    public final void a(Object obj) throws IOException {
        if (obj == null) {
            a(false);
            this.f53489a.write("null");
            return;
        }
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            a(false);
            this.f53489a.write(zBooleanValue ? "true" : TJAdUnitConstants.String.FALSE);
            return;
        }
        if (obj instanceof Number) {
            if (obj instanceof Long) {
                long jLongValue = ((Number) obj).longValue();
                a(false);
                this.f53489a.write(Long.toString(jLongValue));
                return;
            }
            if (obj instanceof Double) {
                double dDoubleValue = ((Number) obj).doubleValue();
                if (!Double.isNaN(dDoubleValue) && !Double.isInfinite(dDoubleValue)) {
                    a(false);
                    this.f53489a.append((CharSequence) Double.toString(dDoubleValue));
                    return;
                }
                throw new IllegalArgumentException("Numeric values must be finite, but was " + dDoubleValue);
            }
            Number number = (Number) obj;
            String string = number.toString();
            if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
                a(false);
                this.f53489a.append((CharSequence) string);
                return;
            }
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        if (obj instanceof String) {
            a(false);
            a((String) obj);
            return;
        }
        if (!(obj instanceof r)) {
            if (obj instanceof Collection) {
                w wVar = w.f53454a;
                a(true);
                this.f53490b.add(wVar);
                this.f53489a.write(C3411b4.j.f36700d);
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
                a(w.f53454a, w.f53455b, C3411b4.j.f36702e);
                return;
            }
            if (obj instanceof Map) {
                w wVar2 = w.f53456c;
                a(true);
                this.f53490b.add(wVar2);
                this.f53489a.write("{");
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    String strValueOf = String.valueOf(entry.getKey());
                    ArrayList arrayList = this.f53490b;
                    w wVar3 = (w) arrayList.get(arrayList.size() - 1);
                    if (wVar3 == w.f53458e) {
                        this.f53489a.write(44);
                    } else if (wVar3 != w.f53456c) {
                        throw new IllegalStateException("Nesting problem: " + this.f53490b);
                    }
                    w wVar4 = w.f53457d;
                    ArrayList arrayList2 = this.f53490b;
                    arrayList2.set(arrayList2.size() - 1, wVar4);
                    a(strValueOf);
                    a(entry.getValue());
                }
                a(w.f53456c, w.f53458e, "}");
                return;
            }
            if (obj instanceof Date) {
                String str = ((DateFormat) l.f53363a.get()).format((Date) obj);
                if (str == null) {
                    a(false);
                    this.f53489a.write("null");
                    return;
                } else {
                    a(false);
                    a(str);
                    return;
                }
            }
            if (obj instanceof Object[]) {
                w wVar5 = w.f53454a;
                a(true);
                this.f53490b.add(wVar5);
                this.f53489a.write(C3411b4.j.f36700d);
                for (Object obj2 : (Object[]) obj) {
                    a(obj2);
                }
                a(w.f53454a, w.f53455b, C3411b4.j.f36702e);
                return;
            }
            throw new IllegalArgumentException("Unknown type: ".concat(obj.getClass().getName()));
        }
        a(false);
        throw null;
    }

    public final void a(String str) throws IOException {
        this.f53489a.write("\"");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\f') {
                this.f53489a.write("\\f");
            } else if (cCharAt == '\r') {
                this.f53489a.write("\\r");
            } else if (cCharAt == '\"' || cCharAt == '\\') {
                this.f53489a.write(92);
                this.f53489a.write(cCharAt);
            } else if (cCharAt != 8232 && cCharAt != 8233) {
                switch (cCharAt) {
                    case '\b':
                        this.f53489a.write("\\b");
                        break;
                    case '\t':
                        this.f53489a.write("\\t");
                        break;
                    case '\n':
                        this.f53489a.write("\\n");
                        break;
                    default:
                        if (cCharAt <= 31) {
                            this.f53489a.write(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                        } else {
                            this.f53489a.write(cCharAt);
                        }
                        break;
                }
            } else {
                this.f53489a.write(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            }
        }
        this.f53489a.write("\"");
    }
}
