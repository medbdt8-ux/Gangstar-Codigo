package com.google.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class Splitter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharMatcher f26066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f26067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f26068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f26069d;

    class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharMatcher f26070a;

        /* JADX INFO: renamed from: com.google.common.base.Splitter$a$a, reason: collision with other inner class name */
        class C0340a extends g {
            C0340a(Splitter splitter, CharSequence charSequence) {
                super(splitter, charSequence);
            }

            @Override // com.google.common.base.Splitter.g
            int separatorEnd(int i10) {
                return i10 + 1;
            }

            @Override // com.google.common.base.Splitter.g
            int separatorStart(int i10) {
                return a.this.f26070a.indexIn(this.f26083c, i10);
            }
        }

        a(CharMatcher charMatcher) {
            this.f26070a = charMatcher;
        }

        @Override // com.google.common.base.Splitter.h
        public g iterator(Splitter splitter, CharSequence charSequence) {
            return new C0340a(splitter, charSequence);
        }
    }

    class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26072a;

        class a extends g {
            a(Splitter splitter, CharSequence charSequence) {
                super(splitter, charSequence);
            }

            @Override // com.google.common.base.Splitter.g
            public int separatorEnd(int i10) {
                return i10 + b.this.f26072a.length();
            }

            /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
            
                r6 = r6 + 1;
             */
            @Override // com.google.common.base.Splitter.g
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public int separatorStart(int r6) {
                /*
                    r5 = this;
                    com.google.common.base.Splitter$b r0 = com.google.common.base.Splitter.b.this
                    java.lang.String r0 = r0.f26072a
                    int r0 = r0.length()
                    java.lang.CharSequence r1 = r5.f26083c
                    int r1 = r1.length()
                    int r1 = r1 - r0
                Lf:
                    if (r6 > r1) goto L2d
                    r2 = 0
                L12:
                    if (r2 >= r0) goto L2c
                    java.lang.CharSequence r3 = r5.f26083c
                    int r4 = r2 + r6
                    char r3 = r3.charAt(r4)
                    com.google.common.base.Splitter$b r4 = com.google.common.base.Splitter.b.this
                    java.lang.String r4 = r4.f26072a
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
                throw new UnsupportedOperationException("Method not decompiled: com.google.common.base.Splitter.b.a.separatorStart(int):int");
            }
        }

        b(String str) {
            this.f26072a = str;
        }

        @Override // com.google.common.base.Splitter.h
        public g iterator(Splitter splitter, CharSequence charSequence) {
            return new a(splitter, charSequence);
        }
    }

    class c implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommonPattern f26074a;

        class a extends g {

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ com.google.common.base.b f26075i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ c f26076j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, Splitter splitter, CharSequence charSequence, com.google.common.base.b bVar) {
                super(splitter, charSequence);
                this.f26075i = bVar;
                this.f26076j = cVar;
            }

            @Override // com.google.common.base.Splitter.g
            public int separatorEnd(int i10) {
                return this.f26075i.end();
            }

            @Override // com.google.common.base.Splitter.g
            public int separatorStart(int i10) {
                if (this.f26075i.find(i10)) {
                    return this.f26075i.start();
                }
                return -1;
            }
        }

        c(CommonPattern commonPattern) {
            this.f26074a = commonPattern;
        }

        @Override // com.google.common.base.Splitter.h
        public g iterator(Splitter splitter, CharSequence charSequence) {
            return new a(this, splitter, charSequence, this.f26074a.matcher(charSequence));
        }
    }

    class d implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f26077a;

        class a extends g {
            a(Splitter splitter, CharSequence charSequence) {
                super(splitter, charSequence);
            }

            @Override // com.google.common.base.Splitter.g
            public int separatorEnd(int i10) {
                return i10;
            }

            @Override // com.google.common.base.Splitter.g
            public int separatorStart(int i10) {
                int i11 = i10 + d.this.f26077a;
                if (i11 < this.f26083c.length()) {
                    return i11;
                }
                return -1;
            }
        }

        d(int i10) {
            this.f26077a = i10;
        }

        @Override // com.google.common.base.Splitter.h
        public g iterator(Splitter splitter, CharSequence charSequence) {
            return new a(splitter, charSequence);
        }
    }

    class e implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f26079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Splitter f26080b;

        e(Splitter splitter, CharSequence charSequence) {
            this.f26079a = charSequence;
            this.f26080b = splitter;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.f26080b.f(this.f26079a);
        }

        public String toString() {
            Joiner joinerOn = Joiner.on(", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            StringBuilder sbAppendTo = joinerOn.appendTo(sb2, (Iterable<? extends Object>) this);
            sbAppendTo.append(']');
            return sbAppendTo.toString();
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Splitter f26081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Splitter f26082b;

        /* synthetic */ f(Splitter splitter, Splitter splitter2, a aVar) {
            this(splitter, splitter2);
        }

        public Map<String, String> split(CharSequence charSequence) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : this.f26081a.split(charSequence)) {
                Iterator itF = this.f26082b.f(str);
                Preconditions.checkArgument(itF.hasNext(), "Chunk [%s] is not a valid entry", str);
                String str2 = (String) itF.next();
                Preconditions.checkArgument(!linkedHashMap.containsKey(str2), "Duplicate key [%s] found.", str2);
                Preconditions.checkArgument(itF.hasNext(), "Chunk [%s] is not a valid entry", str);
                linkedHashMap.put(str2, (String) itF.next());
                Preconditions.checkArgument(!itF.hasNext(), "Chunk [%s] is not a valid entry", str);
            }
            return Collections.unmodifiableMap(linkedHashMap);
        }

        private f(Splitter splitter, Splitter splitter2) {
            this.f26081a = splitter;
            this.f26082b = (Splitter) Preconditions.checkNotNull(splitter2);
        }
    }

    private static abstract class g extends AbstractIterator {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final CharSequence f26083c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final CharMatcher f26084e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final boolean f26085f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f26086g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f26087h;

        protected g(Splitter splitter, CharSequence charSequence) {
            this.f26084e = splitter.f26066a;
            this.f26085f = splitter.f26067b;
            this.f26087h = splitter.f26069d;
            this.f26083c = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.AbstractIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a() {
            int iSeparatorStart;
            int i10 = this.f26086g;
            while (true) {
                int i11 = this.f26086g;
                if (i11 == -1) {
                    return (String) b();
                }
                iSeparatorStart = separatorStart(i11);
                if (iSeparatorStart == -1) {
                    iSeparatorStart = this.f26083c.length();
                    this.f26086g = -1;
                } else {
                    this.f26086g = separatorEnd(iSeparatorStart);
                }
                int i12 = this.f26086g;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f26086g = i13;
                    if (i13 > this.f26083c.length()) {
                        this.f26086g = -1;
                    }
                } else {
                    while (i10 < iSeparatorStart && this.f26084e.matches(this.f26083c.charAt(i10))) {
                        i10++;
                    }
                    while (iSeparatorStart > i10 && this.f26084e.matches(this.f26083c.charAt(iSeparatorStart - 1))) {
                        iSeparatorStart--;
                    }
                    if (!this.f26085f || i10 != iSeparatorStart) {
                        break;
                    }
                    i10 = this.f26086g;
                }
            }
            int i14 = this.f26087h;
            if (i14 == 1) {
                iSeparatorStart = this.f26083c.length();
                this.f26086g = -1;
                while (iSeparatorStart > i10 && this.f26084e.matches(this.f26083c.charAt(iSeparatorStart - 1))) {
                    iSeparatorStart--;
                }
            } else {
                this.f26087h = i14 - 1;
            }
            return this.f26083c.subSequence(i10, iSeparatorStart).toString();
        }

        abstract int separatorEnd(int i10);

        abstract int separatorStart(int i10);
    }

    private interface h {
        Iterator<String> iterator(Splitter splitter, CharSequence charSequence);
    }

    private Splitter(h hVar) {
        this(hVar, false, CharMatcher.none(), Integer.MAX_VALUE);
    }

    static Splitter e(CommonPattern commonPattern) {
        Preconditions.checkArgument(!commonPattern.matcher("").matches(), "The pattern may not match the empty string: %s", commonPattern);
        return new Splitter(new c(commonPattern));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Iterator f(CharSequence charSequence) {
        return this.f26068c.iterator(this, charSequence);
    }

    public static Splitter fixedLength(int i10) {
        Preconditions.checkArgument(i10 > 0, "The length may not be less than 1");
        return new Splitter(new d(i10));
    }

    public static Splitter on(char c10) {
        return on(CharMatcher.is(c10));
    }

    public static Splitter onPattern(String str) {
        return e(com.google.common.base.h.a(str));
    }

    public Splitter limit(int i10) {
        Preconditions.checkArgument(i10 > 0, "must be greater than zero: %s", i10);
        return new Splitter(this.f26068c, this.f26067b, this.f26066a, i10);
    }

    public Splitter omitEmptyStrings() {
        return new Splitter(this.f26068c, true, this.f26066a, this.f26069d);
    }

    public Iterable<String> split(CharSequence charSequence) {
        Preconditions.checkNotNull(charSequence);
        return new e(this, charSequence);
    }

    public List<String> splitToList(CharSequence charSequence) {
        Preconditions.checkNotNull(charSequence);
        Iterator itF = f(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itF.hasNext()) {
            arrayList.add((String) itF.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public Splitter trimResults() {
        return trimResults(CharMatcher.whitespace());
    }

    public f withKeyValueSeparator(String str) {
        return withKeyValueSeparator(on(str));
    }

    private Splitter(h hVar, boolean z10, CharMatcher charMatcher, int i10) {
        this.f26068c = hVar;
        this.f26067b = z10;
        this.f26066a = charMatcher;
        this.f26069d = i10;
    }

    public static Splitter on(CharMatcher charMatcher) {
        Preconditions.checkNotNull(charMatcher);
        return new Splitter(new a(charMatcher));
    }

    public Splitter trimResults(CharMatcher charMatcher) {
        Preconditions.checkNotNull(charMatcher);
        return new Splitter(this.f26068c, this.f26067b, charMatcher, this.f26069d);
    }

    public f withKeyValueSeparator(char c10) {
        return withKeyValueSeparator(on(c10));
    }

    public f withKeyValueSeparator(Splitter splitter) {
        return new f(this, splitter, null);
    }

    public static Splitter on(String str) {
        Preconditions.checkArgument(str.length() != 0, "The separator may not be the empty string.");
        if (str.length() == 1) {
            return on(str.charAt(0));
        }
        return new Splitter(new b(str));
    }

    public static Splitter on(Pattern pattern) {
        return e(new JdkPattern(pattern));
    }
}
