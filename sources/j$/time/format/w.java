package j$.time.format;

import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DateTimeFormatter f77140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f77141b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f77142c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f77143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f77144e;

    w(DateTimeFormatter dateTimeFormatter) {
        ArrayList arrayList = new ArrayList();
        this.f77143d = arrayList;
        this.f77144e = null;
        this.f77140a = dateTimeFormatter;
        arrayList.add(new E());
    }

    final w d() {
        w wVar = new w(this.f77140a);
        wVar.f77141b = this.f77141b;
        wVar.f77142c = this.f77142c;
        return wVar;
    }

    final Locale i() {
        return this.f77140a.d();
    }

    final D g() {
        return this.f77140a.c();
    }

    final j$.time.chrono.m h() {
        j$.time.chrono.m mVar = e().f77063c;
        if (mVar != null) {
            return mVar;
        }
        j$.time.chrono.m mVarB = this.f77140a.b();
        return mVarB == null ? j$.time.chrono.t.f77032d : mVarB;
    }

    final boolean b(char c10, char c11) {
        if (this.f77141b) {
            return c10 == c11;
        }
        return c(c10, c11);
    }

    final boolean k() {
        return this.f77141b;
    }

    final void m(boolean z10) {
        this.f77141b = z10;
    }

    final boolean s(CharSequence charSequence, int i10, CharSequence charSequence2, int i11, int i12) {
        if (i10 + i12 > charSequence.length() || i11 + i12 > charSequence2.length()) {
            return false;
        }
        if (this.f77141b) {
            for (int i13 = 0; i13 < i12; i13++) {
                if (charSequence.charAt(i10 + i13) != charSequence2.charAt(i11 + i13)) {
                    return false;
                }
            }
            return true;
        }
        for (int i14 = 0; i14 < i12; i14++) {
            char cCharAt = charSequence.charAt(i10 + i14);
            char cCharAt2 = charSequence2.charAt(i11 + i14);
            if (cCharAt != cCharAt2 && Character.toUpperCase(cCharAt) != Character.toUpperCase(cCharAt2) && Character.toLowerCase(cCharAt) != Character.toLowerCase(cCharAt2)) {
                return false;
            }
        }
        return true;
    }

    static boolean c(char c10, char c11) {
        return c10 == c11 || Character.toUpperCase(c10) == Character.toUpperCase(c11) || Character.toLowerCase(c10) == Character.toLowerCase(c11);
    }

    final boolean l() {
        return this.f77142c;
    }

    final void q(boolean z10) {
        this.f77142c = z10;
    }

    final void r() {
        ArrayList arrayList = this.f77143d;
        E e10 = e();
        e10.getClass();
        E e11 = new E();
        e11.f77061a.putAll(e10.f77061a);
        e11.f77062b = e10.f77062b;
        e11.f77063c = e10.f77063c;
        e11.f77064d = e10.f77064d;
        arrayList.add(e11);
    }

    final void f(boolean z10) {
        ArrayList arrayList = this.f77143d;
        if (z10) {
            arrayList.remove(arrayList.size() - 2);
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    private E e() {
        return (E) this.f77143d.get(r0.size() - 1);
    }

    final TemporalAccessor t(F f10) {
        E e10 = e();
        e10.f77063c = h();
        ZoneId zoneId = e10.f77062b;
        if (zoneId == null) {
            this.f77140a.getClass();
            zoneId = null;
        }
        e10.f77062b = zoneId;
        e10.r(f10);
        return e10;
    }

    final Long j(j$.time.temporal.a aVar) {
        return (Long) e().f77061a.get(aVar);
    }

    final int o(j$.time.temporal.q qVar, long j10, int i10, int i11) {
        Objects.requireNonNull(qVar, "field");
        Long l10 = (Long) e().f77061a.put(qVar, Long.valueOf(j10));
        return (l10 == null || l10.longValue() == j10) ? i11 : ~i10;
    }

    final void a(o oVar) {
        if (this.f77144e == null) {
            this.f77144e = new ArrayList();
        }
        this.f77144e.add(oVar);
    }

    final void n(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        e().f77062b = zoneId;
    }

    final void p() {
        e().f77064d = true;
    }

    public final String toString() {
        return e().toString();
    }
}
