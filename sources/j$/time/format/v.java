package j$.time.format;

import com.singular.sdk.internal.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final C4102a f77131h = new C4102a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final HashMap f77132i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private v f77133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f77134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f77135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f77136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f77137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private char f77138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f77139g;

    static {
        HashMap map = new HashMap();
        f77132i = map;
        map.put('G', j$.time.temporal.a.ERA);
        map.put('y', j$.time.temporal.a.YEAR_OF_ERA);
        map.put('u', j$.time.temporal.a.YEAR);
        j$.time.temporal.q qVar = j$.time.temporal.i.f77198a;
        map.put('Q', qVar);
        map.put('q', qVar);
        j$.time.temporal.a aVar = j$.time.temporal.a.MONTH_OF_YEAR;
        map.put('M', aVar);
        map.put('L', aVar);
        map.put('D', j$.time.temporal.a.DAY_OF_YEAR);
        map.put('d', j$.time.temporal.a.DAY_OF_MONTH);
        map.put('F', j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_WEEK;
        map.put('E', aVar2);
        map.put('c', aVar2);
        map.put('e', aVar2);
        map.put('a', j$.time.temporal.a.AMPM_OF_DAY);
        map.put('H', j$.time.temporal.a.HOUR_OF_DAY);
        map.put('k', j$.time.temporal.a.CLOCK_HOUR_OF_DAY);
        map.put('K', j$.time.temporal.a.HOUR_OF_AMPM);
        map.put('h', j$.time.temporal.a.CLOCK_HOUR_OF_AMPM);
        map.put('m', j$.time.temporal.a.MINUTE_OF_HOUR);
        map.put('s', j$.time.temporal.a.SECOND_OF_MINUTE);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.NANO_OF_SECOND;
        map.put('S', aVar3);
        map.put('A', j$.time.temporal.a.MILLI_OF_DAY);
        map.put('n', aVar3);
        map.put('N', j$.time.temporal.a.NANO_OF_DAY);
        map.put('g', j$.time.temporal.k.f77206a);
    }

    public v() {
        this.f77133a = this;
        this.f77135c = new ArrayList();
        this.f77139g = -1;
        this.f77134b = null;
        this.f77136d = false;
    }

    private v(v vVar) {
        this.f77133a = this;
        this.f77135c = new ArrayList();
        this.f77139g = -1;
        this.f77134b = vVar;
        this.f77136d = true;
    }

    public final void u() {
        d(q.SENSITIVE);
    }

    public final void t() {
        d(q.INSENSITIVE);
    }

    public final void w() {
        d(q.STRICT);
    }

    public final void v() {
        d(q.LENIENT);
    }

    public final void n(j$.time.temporal.q qVar) {
        m(new j(qVar, 1, 19, G.NORMAL));
    }

    public final void o(j$.time.temporal.q qVar, int i10) {
        Objects.requireNonNull(qVar, "field");
        if (i10 < 1 || i10 > 19) {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i10);
        }
        m(new j(qVar, i10, i10, G.NOT_NEGATIVE));
    }

    public final void p(j$.time.temporal.q qVar, int i10, int i11, G g10) {
        if (i10 == i11 && g10 == G.NOT_NEGATIVE) {
            o(qVar, i11);
            return;
        }
        Objects.requireNonNull(qVar, "field");
        Objects.requireNonNull(g10, "signStyle");
        if (i10 < 1 || i10 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i10);
        }
        if (i11 < 1 || i11 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i11);
        }
        if (i11 < i10) {
            throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i11 + " < " + i10);
        }
        m(new j(qVar, i10, i11, g10));
    }

    private void m(j jVar) {
        j jVarE;
        v vVar = this.f77133a;
        int i10 = vVar.f77139g;
        if (i10 >= 0) {
            j jVar2 = (j) vVar.f77135c.get(i10);
            int i11 = jVar.f77090b;
            int i12 = jVar.f77091c;
            if (i11 == i12 && jVar.f77092d == G.NOT_NEGATIVE) {
                jVarE = jVar2.f(i12);
                d(jVar.e());
                this.f77133a.f77139g = i10;
            } else {
                jVarE = jVar2.e();
                this.f77133a.f77139g = d(jVar);
            }
            this.f77133a.f77135c.set(i10, jVarE);
            return;
        }
        vVar.f77139g = d(jVar);
    }

    public final void b(j$.time.temporal.a aVar, int i10, int i11, boolean z10) {
        if (i10 == i11 && !z10) {
            m(new C4108g(aVar, i10, i11, z10));
        } else {
            d(new C4108g(aVar, i10, i11, z10));
        }
    }

    public final void l(j$.time.temporal.q qVar, H h10) {
        Objects.requireNonNull(h10, "textStyle");
        d(new r(qVar, h10, C.c()));
    }

    public final void k(j$.time.temporal.a aVar, HashMap map) {
        Objects.requireNonNull(aVar, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        H h10 = H.FULL;
        d(new r(aVar, h10, new C4103b(new B(Collections.singletonMap(h10, linkedHashMap)))));
    }

    public final void c() {
        d(new C4109h());
    }

    public final void i() {
        d(k.f77095e);
    }

    public final void h(String str, String str2) {
        d(new k(str, str2));
    }

    public final void g(H h10) {
        Objects.requireNonNull(h10, "style");
        if (h10 != H.FULL && h10 != H.SHORT) {
            throw new IllegalArgumentException("Style must be either full or short");
        }
        d(new C4110i(h10, 0));
    }

    public final void q() {
        d(new t(f77131h, "ZoneRegionId()"));
    }

    public final void e(char c10) {
        d(new C4105d(c10));
    }

    public final void f(String str) {
        Objects.requireNonNull(str, "literal");
        if (str.isEmpty()) {
            return;
        }
        if (str.length() == 1) {
            d(new C4105d(str.charAt(0)));
        } else {
            d(new C4110i(str, 1));
        }
    }

    public final void a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        d(dateTimeFormatter.g());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ad A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x046f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.v.j(java.lang.String):void");
    }

    public final void s() {
        v vVar = this.f77133a;
        vVar.f77139g = -1;
        this.f77133a = new v(vVar);
    }

    public final void r() {
        v vVar = this.f77133a;
        if (vVar.f77134b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (vVar.f77135c.size() > 0) {
            v vVar2 = this.f77133a;
            C4106e c4106e = new C4106e(vVar2.f77135c, vVar2.f77136d);
            this.f77133a = this.f77133a.f77134b;
            d(c4106e);
            return;
        }
        this.f77133a = this.f77133a.f77134b;
    }

    private int d(InterfaceC4107f interfaceC4107f) {
        Objects.requireNonNull(interfaceC4107f, Constants.REVENUE_PRODUCT_PRICE_KEY);
        v vVar = this.f77133a;
        int i10 = vVar.f77137e;
        if (i10 > 0) {
            l lVar = new l(interfaceC4107f, i10, vVar.f77138f);
            vVar.f77137e = 0;
            vVar.f77138f = (char) 0;
            interfaceC4107f = lVar;
        }
        vVar.f77135c.add(interfaceC4107f);
        this.f77133a.f77139g = -1;
        return r5.f77135c.size() - 1;
    }

    public final DateTimeFormatter y(Locale locale) {
        return z(locale, F.SMART, null);
    }

    final DateTimeFormatter x(F f10, j$.time.chrono.t tVar) {
        return z(Locale.getDefault(), f10, tVar);
    }

    private DateTimeFormatter z(Locale locale, F f10, j$.time.chrono.t tVar) {
        Objects.requireNonNull(locale, "locale");
        while (this.f77133a.f77134b != null) {
            r();
        }
        C4106e c4106e = new C4106e(this.f77135c, false);
        D d10 = D.f77054a;
        return new DateTimeFormatter(c4106e, locale, f10, tVar);
    }
}
