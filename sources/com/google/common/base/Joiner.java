package com.google.common.base;

import java.io.IOException;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class Joiner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26039a;

    class a extends Joiner {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f26040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Joiner f26041c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Joiner joiner, Joiner joiner2, String str) {
            super(joiner2, null);
            this.f26040b = str;
            this.f26041c = joiner;
        }

        @Override // com.google.common.base.Joiner
        CharSequence c(Object obj) {
            return obj == null ? this.f26040b : this.f26041c.c(obj);
        }

        @Override // com.google.common.base.Joiner
        public Joiner skipNulls() {
            throw new UnsupportedOperationException("already specified useForNull");
        }

        @Override // com.google.common.base.Joiner
        public Joiner useForNull(String str) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    class b extends Joiner {
        b(Joiner joiner) {
            super(joiner, null);
        }

        @Override // com.google.common.base.Joiner
        public <A extends Appendable> A appendTo(A a10, Iterator<? extends Object> it) throws IOException {
            Preconditions.checkNotNull(a10, "appendable");
            Preconditions.checkNotNull(it, "parts");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (next != null) {
                    a10.append(Joiner.this.c(next));
                    break;
                }
            }
            while (it.hasNext()) {
                Object next2 = it.next();
                if (next2 != null) {
                    a10.append(Joiner.this.f26039a);
                    a10.append(Joiner.this.c(next2));
                }
            }
            return a10;
        }

        @Override // com.google.common.base.Joiner
        public Joiner useForNull(String str) {
            throw new UnsupportedOperationException("already specified skipNulls");
        }

        @Override // com.google.common.base.Joiner
        public d withKeyValueSeparator(String str) {
            throw new UnsupportedOperationException("can't use .skipNulls() with maps");
        }
    }

    class c extends AbstractList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f26043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f26044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f26045c;

        c(Object[] objArr, Object obj, Object obj2) {
            this.f26043a = objArr;
            this.f26044b = obj;
            this.f26045c = obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            return i10 != 0 ? i10 != 1 ? this.f26043a[i10 - 2] : this.f26045c : this.f26044b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f26043a.length + 2;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Joiner f26046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f26047b;

        /* synthetic */ d(Joiner joiner, String str, a aVar) {
            this(joiner, str);
        }

        public <A extends Appendable> A appendTo(A a10, Map<?, ?> map) throws IOException {
            return (A) appendTo(a10, map.entrySet());
        }

        public String join(Map<?, ?> map) {
            return join(map.entrySet());
        }

        public d useForNull(String str) {
            return new d(this.f26046a.useForNull(str), this.f26047b);
        }

        private d(Joiner joiner, String str) {
            this.f26046a = joiner;
            this.f26047b = (String) Preconditions.checkNotNull(str);
        }

        public StringBuilder appendTo(StringBuilder sb2, Map<?, ?> map) {
            return appendTo(sb2, (Iterable<? extends Map.Entry<?, ?>>) map.entrySet());
        }

        public String join(Iterable<? extends Map.Entry<?, ?>> iterable) {
            return join(iterable.iterator());
        }

        public <A extends Appendable> A appendTo(A a10, Iterable<? extends Map.Entry<?, ?>> iterable) throws IOException {
            return (A) appendTo(a10, iterable.iterator());
        }

        public String join(Iterator<? extends Map.Entry<?, ?>> it) {
            return appendTo(new StringBuilder(), it).toString();
        }

        public <A extends Appendable> A appendTo(A a10, Iterator<? extends Map.Entry<?, ?>> it) throws IOException {
            Preconditions.checkNotNull(a10);
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                a10.append(this.f26046a.c(next.getKey()));
                a10.append(this.f26047b);
                a10.append(this.f26046a.c(next.getValue()));
                while (it.hasNext()) {
                    a10.append(this.f26046a.f26039a);
                    Map.Entry<?, ?> next2 = it.next();
                    a10.append(this.f26046a.c(next2.getKey()));
                    a10.append(this.f26047b);
                    a10.append(this.f26046a.c(next2.getValue()));
                }
            }
            return a10;
        }

        public StringBuilder appendTo(StringBuilder sb2, Iterable<? extends Map.Entry<?, ?>> iterable) {
            return appendTo(sb2, iterable.iterator());
        }

        public StringBuilder appendTo(StringBuilder sb2, Iterator<? extends Map.Entry<?, ?>> it) {
            try {
                appendTo(sb2, it);
                return sb2;
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    /* synthetic */ Joiner(Joiner joiner, a aVar) {
        this(joiner);
    }

    private static Iterable b(Object obj, Object obj2, Object[] objArr) {
        Preconditions.checkNotNull(objArr);
        return new c(objArr, obj, obj2);
    }

    public static Joiner on(String str) {
        return new Joiner(str);
    }

    public <A extends Appendable> A appendTo(A a10, Iterable<? extends Object> iterable) throws IOException {
        return (A) appendTo(a10, iterable.iterator());
    }

    CharSequence c(Object obj) {
        java.util.Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final String join(Iterable<? extends Object> iterable) {
        return join(iterable.iterator());
    }

    public Joiner skipNulls() {
        return new b(this);
    }

    public Joiner useForNull(String str) {
        Preconditions.checkNotNull(str);
        return new a(this, this, str);
    }

    public d withKeyValueSeparator(char c10) {
        return withKeyValueSeparator(String.valueOf(c10));
    }

    private Joiner(String str) {
        this.f26039a = (String) Preconditions.checkNotNull(str);
    }

    public static Joiner on(char c10) {
        return new Joiner(String.valueOf(c10));
    }

    public <A extends Appendable> A appendTo(A a10, Iterator<? extends Object> it) throws IOException {
        Preconditions.checkNotNull(a10);
        if (it.hasNext()) {
            a10.append(c(it.next()));
            while (it.hasNext()) {
                a10.append(this.f26039a);
                a10.append(c(it.next()));
            }
        }
        return a10;
    }

    public final String join(Iterator<? extends Object> it) {
        return appendTo(new StringBuilder(), it).toString();
    }

    public d withKeyValueSeparator(String str) {
        return new d(this, str, null);
    }

    public final String join(Object[] objArr) {
        return join(Arrays.asList(objArr));
    }

    private Joiner(Joiner joiner) {
        this.f26039a = joiner.f26039a;
    }

    public final String join(Object obj, Object obj2, Object... objArr) {
        return join(b(obj, obj2, objArr));
    }

    public final <A extends Appendable> A appendTo(A a10, Object[] objArr) throws IOException {
        return (A) appendTo(a10, Arrays.asList(objArr));
    }

    public final <A extends Appendable> A appendTo(A a10, Object obj, Object obj2, Object... objArr) throws IOException {
        return (A) appendTo(a10, b(obj, obj2, objArr));
    }

    public final StringBuilder appendTo(StringBuilder sb2, Iterable<? extends Object> iterable) {
        return appendTo(sb2, iterable.iterator());
    }

    public final StringBuilder appendTo(StringBuilder sb2, Iterator<? extends Object> it) {
        try {
            appendTo(sb2, it);
            return sb2;
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final StringBuilder appendTo(StringBuilder sb2, Object[] objArr) {
        return appendTo(sb2, (Iterable<? extends Object>) Arrays.asList(objArr));
    }

    public final StringBuilder appendTo(StringBuilder sb2, Object obj, Object obj2, Object... objArr) {
        return appendTo(sb2, b(obj, obj2, objArr));
    }
}
