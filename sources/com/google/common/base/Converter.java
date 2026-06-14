package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Converter<A, B> implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Converter f26021a;
    private final boolean handleNullAutomatically;

    private static final class ConverterComposition<A, B, C> extends Converter<A, C> implements Serializable {
        private static final long serialVersionUID = 0;
        final Converter<A, B> first;
        final Converter<B, C> second;

        ConverterComposition(Converter converter, Converter converter2) {
            this.first = converter;
            this.second = converter2;
        }

        @Override // com.google.common.base.Converter
        Object a(Object obj) {
            return this.first.a(this.second.a(obj));
        }

        @Override // com.google.common.base.Converter
        Object b(Object obj) {
            return this.second.b(this.first.b(obj));
        }

        @Override // com.google.common.base.Converter
        protected Object d(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        protected Object e(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.d
        public boolean equals(Object obj) {
            if (!(obj instanceof ConverterComposition)) {
                return false;
            }
            ConverterComposition converterComposition = (ConverterComposition) obj;
            return this.first.equals(converterComposition.first) && this.second.equals(converterComposition.second);
        }

        public int hashCode() {
            return (this.first.hashCode() * 31) + this.second.hashCode();
        }

        public String toString() {
            return this.first + ".andThen(" + this.second + ")";
        }
    }

    private static final class FunctionBasedConverter<A, B> extends Converter<A, B> implements Serializable {
        private final d backwardFunction;
        private final d forwardFunction;

        /* synthetic */ FunctionBasedConverter(d dVar, d dVar2, a aVar) {
            this(dVar, dVar2);
        }

        @Override // com.google.common.base.Converter
        protected Object d(Object obj) {
            return this.backwardFunction.apply(obj);
        }

        @Override // com.google.common.base.Converter
        protected Object e(Object obj) {
            return this.forwardFunction.apply(obj);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.d
        public boolean equals(Object obj) {
            if (!(obj instanceof FunctionBasedConverter)) {
                return false;
            }
            FunctionBasedConverter functionBasedConverter = (FunctionBasedConverter) obj;
            return this.forwardFunction.equals(functionBasedConverter.forwardFunction) && this.backwardFunction.equals(functionBasedConverter.backwardFunction);
        }

        public int hashCode() {
            return (this.forwardFunction.hashCode() * 31) + this.backwardFunction.hashCode();
        }

        public String toString() {
            return "Converter.from(" + this.forwardFunction + ", " + this.backwardFunction + ")";
        }

        private FunctionBasedConverter(d dVar, d dVar2) {
            this.forwardFunction = (d) Preconditions.checkNotNull(dVar);
            this.backwardFunction = (d) Preconditions.checkNotNull(dVar2);
        }
    }

    private static final class IdentityConverter<T> extends Converter<T, T> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Converter f26022b = new IdentityConverter();
        private static final long serialVersionUID = 0;

        private IdentityConverter() {
        }

        private Object readResolve() {
            return f26022b;
        }

        @Override // com.google.common.base.Converter
        Converter c(Converter converter) {
            return (Converter) Preconditions.checkNotNull(converter, "otherConverter");
        }

        @Override // com.google.common.base.Converter
        protected Object d(Object obj) {
            return obj;
        }

        @Override // com.google.common.base.Converter
        protected Object e(Object obj) {
            return obj;
        }

        @Override // com.google.common.base.Converter
        public IdentityConverter<T> reverse() {
            return this;
        }

        public String toString() {
            return "Converter.identity()";
        }
    }

    private static final class ReverseConverter<A, B> extends Converter<B, A> implements Serializable {
        private static final long serialVersionUID = 0;
        final Converter<A, B> original;

        ReverseConverter(Converter converter) {
            this.original = converter;
        }

        @Override // com.google.common.base.Converter
        Object a(Object obj) {
            return this.original.b(obj);
        }

        @Override // com.google.common.base.Converter
        Object b(Object obj) {
            return this.original.a(obj);
        }

        @Override // com.google.common.base.Converter
        protected Object d(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        protected Object e(Object obj) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.d
        public boolean equals(Object obj) {
            if (obj instanceof ReverseConverter) {
                return this.original.equals(((ReverseConverter) obj).original);
            }
            return false;
        }

        public int hashCode() {
            return ~this.original.hashCode();
        }

        @Override // com.google.common.base.Converter
        public Converter<A, B> reverse() {
            return this.original;
        }

        public String toString() {
            return this.original + ".reverse()";
        }
    }

    class a implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f26023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Converter f26024b;

        /* JADX INFO: renamed from: com.google.common.base.Converter$a$a, reason: collision with other inner class name */
        class C0337a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator f26025a;

            C0337a() {
                this.f26025a = a.this.f26023a.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f26025a.hasNext();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Iterator
            public B next() {
                return (B) a.this.f26024b.convert(this.f26025a.next());
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f26025a.remove();
            }
        }

        a(Converter converter, Iterable iterable) {
            this.f26023a = iterable;
            this.f26024b = converter;
        }

        @Override // java.lang.Iterable
        public Iterator<B> iterator() {
            return new C0337a();
        }
    }

    protected Converter() {
        this(true);
    }

    private Object f(Object obj) {
        return d(f.a(obj));
    }

    public static <A, B> Converter<A, B> from(d dVar, d dVar2) {
        return new FunctionBasedConverter(dVar, dVar2, null);
    }

    private Object g(Object obj) {
        return e(f.a(obj));
    }

    public static <T> Converter<T, T> identity() {
        return (IdentityConverter) IdentityConverter.f26022b;
    }

    Object a(Object obj) {
        if (!this.handleNullAutomatically) {
            return f(obj);
        }
        if (obj == null) {
            return null;
        }
        return Preconditions.checkNotNull(d(obj));
    }

    public final <C> Converter<A, C> andThen(Converter<B, C> converter) {
        return c(converter);
    }

    @Override // com.google.common.base.d
    @Deprecated
    public final B apply(A a10) {
        return convert(a10);
    }

    Object b(Object obj) {
        if (!this.handleNullAutomatically) {
            return g(obj);
        }
        if (obj == null) {
            return null;
        }
        return Preconditions.checkNotNull(e(obj));
    }

    Converter c(Converter converter) {
        return new ConverterComposition(this, (Converter) Preconditions.checkNotNull(converter));
    }

    public final B convert(A a10) {
        return (B) b(a10);
    }

    public Iterable<B> convertAll(Iterable<? extends A> iterable) {
        Preconditions.checkNotNull(iterable, "fromIterable");
        return new a(this, iterable);
    }

    protected abstract Object d(Object obj);

    protected abstract Object e(Object obj);

    @Override // com.google.common.base.d
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Converter<B, A> reverse() {
        Converter<B, A> converter = this.f26021a;
        if (converter != null) {
            return converter;
        }
        ReverseConverter reverseConverter = new ReverseConverter(this);
        this.f26021a = reverseConverter;
        return reverseConverter;
    }

    Converter(boolean z10) {
        this.handleNullAutomatically = z10;
    }
}
