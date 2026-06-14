package j$.time.format;

import java.lang.ref.SoftReference;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
final class u extends t {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ConcurrentHashMap f77126i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final H f77127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f77128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap f77129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap f77130h;

    u(H h10, boolean z10) {
        super(j$.time.temporal.r.f(), "ZoneText(" + h10 + ")");
        this.f77129g = new HashMap();
        this.f77130h = new HashMap();
        Objects.requireNonNull(h10, "textStyle");
        this.f77127e = h10;
        this.f77128f = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0102  */
    @Override // j$.time.format.t, j$.time.format.InterfaceC4107f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p(j$.time.format.z r14, java.lang.StringBuilder r15) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.u.p(j$.time.format.z, java.lang.StringBuilder):boolean");
    }

    @Override // j$.time.format.t
    protected final n a(w wVar) {
        n nVarF;
        H h10 = H.NARROW;
        H h11 = this.f77127e;
        if (h11 == h10) {
            return super.a(wVar);
        }
        Locale localeI = wVar.i();
        boolean zK = wVar.k();
        Set setA = j$.time.zone.j.a();
        int size = setA.size();
        HashMap map = zK ? this.f77129g : this.f77130h;
        Map.Entry entry = (Map.Entry) map.get(localeI);
        if (entry == null || ((Integer) entry.getKey()).intValue() != size || (nVarF = (n) ((SoftReference) entry.getValue()).get()) == null) {
            nVarF = n.f(wVar);
            String[][] zoneStrings = DateFormatSymbols.getInstance(localeI).getZoneStrings();
            int length = zoneStrings.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                String[] strArr = zoneStrings[i10];
                String str = strArr[0];
                if (setA.contains(str)) {
                    nVarF.a(str, str);
                    String strA = I.a(str, localeI);
                    for (int i11 = h11 != H.FULL ? 2 : 1; i11 < strArr.length; i11 += 2) {
                        nVarF.a(strArr[i11], strA);
                    }
                }
                i10++;
            }
            map.put(localeI, new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), new SoftReference(nVarF)));
        }
        return nVarF;
    }
}
