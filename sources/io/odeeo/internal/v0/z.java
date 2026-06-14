package io.odeeo.internal.v0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.v0.d f75521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f75522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f75523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75524d;

    public static class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ io.odeeo.internal.v0.d f75525a;

        /* JADX INFO: renamed from: io.odeeo.internal.v0.z$a$a, reason: collision with other inner class name */
        public class C1024a extends g {
            public C1024a(z zVar, CharSequence charSequence) {
                super(zVar, charSequence);
            }

            @Override // io.odeeo.internal.v0.z.g
            public int separatorEnd(int i10) {
                return i10 + 1;
            }

            @Override // io.odeeo.internal.v0.z.g
            public int separatorStart(int i10) {
                return a.this.f75525a.indexIn(this.f75538c, i10);
            }
        }

        public a(io.odeeo.internal.v0.d dVar) {
            this.f75525a = dVar;
        }

        @Override // io.odeeo.internal.v0.z.h
        public g iterator(z zVar, CharSequence charSequence) {
            return new C1024a(zVar, charSequence);
        }
    }

    public static class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f75527a;

        public class a extends g {
            public a(z zVar, CharSequence charSequence) {
                super(zVar, charSequence);
            }

            @Override // io.odeeo.internal.v0.z.g
            public int separatorEnd(int i10) {
                return i10 + b.this.f75527a.length();
            }

            /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
            
                r6 = r6 + 1;
             */
            @Override // io.odeeo.internal.v0.z.g
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public int separatorStart(int r6) {
                /*
                    r5 = this;
                    io.odeeo.internal.v0.z$b r0 = io.odeeo.internal.v0.z.b.this
                    java.lang.String r0 = r0.f75527a
                    int r0 = r0.length()
                    java.lang.CharSequence r1 = r5.f75538c
                    int r1 = r1.length()
                    int r1 = r1 - r0
                Lf:
                    if (r6 > r1) goto L2d
                    r2 = 0
                L12:
                    if (r2 >= r0) goto L2c
                    java.lang.CharSequence r3 = r5.f75538c
                    int r4 = r2 + r6
                    char r3 = r3.charAt(r4)
                    io.odeeo.internal.v0.z$b r4 = io.odeeo.internal.v0.z.b.this
                    java.lang.String r4 = r4.f75527a
                    char r4 = r4.charAt(r2)
                    if (r3 == r4) goto L29
                    int r6 = r6 + 1
                    goto Lf
                L29:
                    int r2 = r2 + 1
                    goto L12
                L2c:
                    return r6
                L2d:
                    r6 = -1
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.v0.z.b.a.separatorStart(int):int");
            }
        }

        public b(String str) {
            this.f75527a = str;
        }

        @Override // io.odeeo.internal.v0.z.h
        public g iterator(z zVar, CharSequence charSequence) {
            return new a(zVar, charSequence);
        }
    }

    public static class c implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ io.odeeo.internal.v0.g f75529a;

        public class a extends g {

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ io.odeeo.internal.v0.f f75530h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(z zVar, CharSequence charSequence, io.odeeo.internal.v0.f fVar) {
                super(zVar, charSequence);
                this.f75530h = fVar;
            }

            @Override // io.odeeo.internal.v0.z.g
            public int separatorEnd(int i10) {
                return this.f75530h.end();
            }

            @Override // io.odeeo.internal.v0.z.g
            public int separatorStart(int i10) {
                if (this.f75530h.find(i10)) {
                    return this.f75530h.start();
                }
                return -1;
            }
        }

        public c(io.odeeo.internal.v0.g gVar) {
            this.f75529a = gVar;
        }

        @Override // io.odeeo.internal.v0.z.h
        public g iterator(z zVar, CharSequence charSequence) {
            return new a(zVar, charSequence, this.f75529a.matcher(charSequence));
        }
    }

    public static class d implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f75532a;

        public class a extends g {
            public a(z zVar, CharSequence charSequence) {
                super(zVar, charSequence);
            }

            @Override // io.odeeo.internal.v0.z.g
            public int separatorEnd(int i10) {
                return i10;
            }

            @Override // io.odeeo.internal.v0.z.g
            public int separatorStart(int i10) {
                int i11 = i10 + d.this.f75532a;
                if (i11 < this.f75538c.length()) {
                    return i11;
                }
                return -1;
            }
        }

        public d(int i10) {
            this.f75532a = i10;
        }

        @Override // io.odeeo.internal.v0.z.h
        public g iterator(z zVar, CharSequence charSequence) {
            return new a(zVar, charSequence);
        }
    }

    public class e implements Iterable<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CharSequence f75534a;

        public e(CharSequence charSequence) {
            this.f75534a = charSequence;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return z.this.a(this.f75534a);
        }

        public String toString() {
            n nVarOn = n.on(", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            StringBuilder sbAppendTo = nVarOn.appendTo(sb2, (Iterable<?>) this);
            sbAppendTo.append(']');
            return sbAppendTo.toString();
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z f75536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z f75537b;

        public /* synthetic */ f(z zVar, z zVar2, a aVar) {
            this(zVar, zVar2);
        }

        public Map<String, String> split(CharSequence charSequence) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : this.f75536a.split(charSequence)) {
                Iterator itA = this.f75537b.a(str);
                u.checkArgument(itA.hasNext(), "Chunk [%s] is not a valid entry", str);
                String str2 = (String) itA.next();
                u.checkArgument(!linkedHashMap.containsKey(str2), "Duplicate key [%s] found.", str2);
                u.checkArgument(itA.hasNext(), "Chunk [%s] is not a valid entry", str);
                linkedHashMap.put(str2, (String) itA.next());
                u.checkArgument(!itA.hasNext(), "Chunk [%s] is not a valid entry", str);
            }
            return Collections.unmodifiableMap(linkedHashMap);
        }

        public f(z zVar, z zVar2) {
            this.f75536a = zVar;
            this.f75537b = (z) u.checkNotNull(zVar2);
        }
    }

    public static abstract class g extends io.odeeo.internal.v0.b<String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CharSequence f75538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final io.odeeo.internal.v0.d f75539d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f75540e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f75541f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f75542g;

        public g(z zVar, CharSequence charSequence) {
            this.f75539d = zVar.f75521a;
            this.f75540e = zVar.f75522b;
            this.f75542g = zVar.f75524d;
            this.f75538c = charSequence;
        }

        @Override // io.odeeo.internal.v0.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a() {
            int iSeparatorStart;
            int i10 = this.f75541f;
            while (true) {
                int i11 = this.f75541f;
                if (i11 == -1) {
                    return b();
                }
                iSeparatorStart = separatorStart(i11);
                if (iSeparatorStart == -1) {
                    iSeparatorStart = this.f75538c.length();
                    this.f75541f = -1;
                } else {
                    this.f75541f = separatorEnd(iSeparatorStart);
                }
                int i12 = this.f75541f;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f75541f = i13;
                    if (i13 > this.f75538c.length()) {
                        this.f75541f = -1;
                    }
                } else {
                    while (i10 < iSeparatorStart && this.f75539d.matches(this.f75538c.charAt(i10))) {
                        i10++;
                    }
                    while (iSeparatorStart > i10 && this.f75539d.matches(this.f75538c.charAt(iSeparatorStart - 1))) {
                        iSeparatorStart--;
                    }
                    if (!this.f75540e || i10 != iSeparatorStart) {
                        break;
                    }
                    i10 = this.f75541f;
                }
            }
            int i14 = this.f75542g;
            if (i14 == 1) {
                iSeparatorStart = this.f75538c.length();
                this.f75541f = -1;
                while (iSeparatorStart > i10 && this.f75539d.matches(this.f75538c.charAt(iSeparatorStart - 1))) {
                    iSeparatorStart--;
                }
            } else {
                this.f75542g = i14 - 1;
            }
            return this.f75538c.subSequence(i10, iSeparatorStart).toString();
        }

        public abstract int separatorEnd(int i10);

        public abstract int separatorStart(int i10);
    }

    public interface h {
        Iterator<String> iterator(z zVar, CharSequence charSequence);
    }

    public z(h hVar) {
        this(hVar, false, io.odeeo.internal.v0.d.none(), Integer.MAX_VALUE);
    }

    public static z fixedLength(int i10) {
        u.checkArgument(i10 > 0, "The length may not be less than 1");
        return new z(new d(i10));
    }

    public static z on(char c10) {
        return on(io.odeeo.internal.v0.d.is(c10));
    }

    public static z onPattern(String str) {
        return a(t.a(str));
    }

    public z limit(int i10) {
        u.checkArgument(i10 > 0, "must be greater than zero: %s", i10);
        return new z(this.f75523c, this.f75522b, this.f75521a, i10);
    }

    public z omitEmptyStrings() {
        return new z(this.f75523c, true, this.f75521a, this.f75524d);
    }

    public Iterable<String> split(CharSequence charSequence) {
        u.checkNotNull(charSequence);
        return new e(charSequence);
    }

    public List<String> splitToList(CharSequence charSequence) {
        u.checkNotNull(charSequence);
        Iterator<String> itA = a(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itA.hasNext()) {
            arrayList.add(itA.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public z trimResults() {
        return trimResults(io.odeeo.internal.v0.d.whitespace());
    }

    public f withKeyValueSeparator(String str) {
        return withKeyValueSeparator(on(str));
    }

    public z(h hVar, boolean z10, io.odeeo.internal.v0.d dVar, int i10) {
        this.f75523c = hVar;
        this.f75522b = z10;
        this.f75521a = dVar;
        this.f75524d = i10;
    }

    public static z on(io.odeeo.internal.v0.d dVar) {
        u.checkNotNull(dVar);
        return new z(new a(dVar));
    }

    public z trimResults(io.odeeo.internal.v0.d dVar) {
        u.checkNotNull(dVar);
        return new z(this.f75523c, this.f75522b, dVar, this.f75524d);
    }

    public f withKeyValueSeparator(char c10) {
        return withKeyValueSeparator(on(c10));
    }

    public static z a(io.odeeo.internal.v0.g gVar) {
        u.checkArgument(!gVar.matcher("").matches(), "The pattern may not match the empty string: %s", gVar);
        return new z(new c(gVar));
    }

    public f withKeyValueSeparator(z zVar) {
        return new f(this, zVar, null);
    }

    public static z on(String str) {
        u.checkArgument(str.length() != 0, "The separator may not be the empty string.");
        if (str.length() == 1) {
            return on(str.charAt(0));
        }
        return new z(new b(str));
    }

    public final Iterator<String> a(CharSequence charSequence) {
        return this.f75523c.iterator(this, charSequence);
    }

    public static z on(Pattern pattern) {
        return a(new m(pattern));
    }
}
