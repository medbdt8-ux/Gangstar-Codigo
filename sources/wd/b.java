package wd;

import com.ironsource.D5;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import org.slf4j.Marker;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes4.dex */
public class b implements c, wd.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f83172c = "wd.b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected org.slf4j.event.a f83173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected vd.c f83174b;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f83175a;

        static {
            int[] iArr = new int[Level.values().length];
            f83175a = iArr;
            try {
                iArr[Level.TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f83175a[Level.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f83175a[Level.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f83175a[Level.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f83175a[Level.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public b(vd.c cVar, Level level) {
        this.f83174b = cVar;
        this.f83173a = new org.slf4j.event.a(level, cVar);
    }

    private void b(org.slf4j.event.c cVar) {
        Object[] argumentArray = cVar.getArgumentArray();
        int length = argumentArray == null ? 0 : argumentArray.length;
        Throwable throwable = cVar.getThrowable();
        Object[] objArr = new Object[(throwable == null ? 0 : 1) + length];
        if (argumentArray != null) {
            System.arraycopy(argumentArray, 0, objArr, 0, length);
        }
        if (throwable != null) {
            objArr[length] = throwable;
        }
        String strE = e(cVar);
        int i10 = a.f83175a[cVar.getLevel().ordinal()];
        if (i10 == 1) {
            this.f83174b.trace(strE, objArr);
            return;
        }
        if (i10 == 2) {
            this.f83174b.debug(strE, objArr);
            return;
        }
        if (i10 == 3) {
            this.f83174b.info(strE, objArr);
        } else if (i10 == 4) {
            this.f83174b.warn(strE, objArr);
        } else {
            if (i10 != 5) {
                return;
            }
            this.f83174b.error(strE, objArr);
        }
    }

    private StringBuilder c(List list, StringBuilder sb2) {
        if (list != null && !list.isEmpty()) {
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                org.slf4j.event.b bVar = (org.slf4j.event.b) it.next();
                sb2.append(bVar.f81457a);
                sb2.append(D5.T);
                sb2.append(bVar.f81458b);
                sb2.append(' ');
            }
        }
        return sb2;
    }

    private StringBuilder d(List list, StringBuilder sb2) {
        if (list != null && !list.isEmpty()) {
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb2.append((Marker) it.next());
                sb2.append(' ');
            }
        }
        return sb2;
    }

    private String e(org.slf4j.event.c cVar) {
        return f(cVar.getMessage(), c(cVar.getKeyValuePairs(), d(cVar.getMarkers(), null)));
    }

    private String f(String str, StringBuilder sb2) {
        if (sb2 == null) {
            return str;
        }
        sb2.append(str);
        return sb2.toString();
    }

    protected void a(org.slf4j.event.c cVar) {
        if (cVar.getCallerBoundary() == null) {
            setCallerBoundary(f83172c);
        }
        b(cVar);
    }

    @Override // wd.c
    public c addArgument(Object obj) {
        this.f83173a.addArgument(obj);
        return this;
    }

    @Override // wd.c
    public c addKeyValue(String str, Object obj) {
        this.f83173a.addKeyValue(str, obj);
        return this;
    }

    @Override // wd.c
    public c addMarker(Marker marker) {
        this.f83173a.addMarker(marker);
        return this;
    }

    @Override // wd.c
    public void log() {
        a(this.f83173a);
    }

    @Override // wd.a
    public void setCallerBoundary(String str) {
        this.f83173a.setCallerBoundary(str);
    }

    @Override // wd.c
    public c setCause(Throwable th) {
        this.f83173a.setThrowable(th);
        return this;
    }

    @Override // wd.c
    public c setMessage(String str) {
        this.f83173a.setMessage(str);
        return this;
    }

    @Override // wd.c
    public c addArgument(Supplier<?> supplier) {
        this.f83173a.addArgument(supplier.get());
        return this;
    }

    @Override // wd.c
    public c addKeyValue(String str, Supplier<Object> supplier) {
        this.f83173a.addKeyValue(str, supplier.get());
        return this;
    }

    @Override // wd.c
    public void log(String str) {
        this.f83173a.setMessage(str);
        a(this.f83173a);
    }

    @Override // wd.c
    public c setMessage(Supplier<String> supplier) {
        this.f83173a.setMessage(supplier.get());
        return this;
    }

    @Override // wd.c
    public void log(String str, Object obj) {
        this.f83173a.setMessage(str);
        this.f83173a.addArgument(obj);
        a(this.f83173a);
    }

    @Override // wd.c
    public void log(String str, Object obj, Object obj2) {
        this.f83173a.setMessage(str);
        this.f83173a.addArgument(obj);
        this.f83173a.addArgument(obj2);
        a(this.f83173a);
    }

    @Override // wd.c
    public void log(String str, Object... objArr) {
        this.f83173a.setMessage(str);
        this.f83173a.addArguments(objArr);
        a(this.f83173a);
    }

    @Override // wd.c
    public void log(Supplier<String> supplier) {
        if (supplier == null) {
            log((String) null);
        } else {
            log(supplier.get());
        }
    }
}
