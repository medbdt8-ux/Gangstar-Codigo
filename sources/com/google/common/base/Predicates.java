package com.google.common.base;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class Predicates {

    private static class AndPredicate<T> implements i, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends i> components;

        @Override // com.google.common.base.i
        public boolean apply(T t10) {
            for (int i10 = 0; i10 < this.components.size(); i10++) {
                if (!this.components.get(i10).apply(t10)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.base.i
        public boolean equals(Object obj) {
            if (obj instanceof AndPredicate) {
                return this.components.equals(((AndPredicate) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 306654252;
        }

        public String toString() {
            return Predicates.e("and", this.components);
        }

        private AndPredicate(List list) {
            this.components = list;
        }
    }

    private static class CompositionPredicate<A, B> implements i, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final d f26059f;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final i f26060p;

        @Override // com.google.common.base.i
        public boolean apply(A a10) {
            return this.f26060p.apply(this.f26059f.apply(a10));
        }

        @Override // com.google.common.base.i
        public boolean equals(Object obj) {
            if (!(obj instanceof CompositionPredicate)) {
                return false;
            }
            CompositionPredicate compositionPredicate = (CompositionPredicate) obj;
            return this.f26059f.equals(compositionPredicate.f26059f) && this.f26060p.equals(compositionPredicate.f26060p);
        }

        public int hashCode() {
            return this.f26059f.hashCode() ^ this.f26060p.hashCode();
        }

        public String toString() {
            return this.f26060p + "(" + this.f26059f + ")";
        }

        private CompositionPredicate(i iVar, d dVar) {
            this.f26060p = (i) Preconditions.checkNotNull(iVar);
            this.f26059f = (d) Preconditions.checkNotNull(dVar);
        }
    }

    private static class ContainsPatternFromStringPredicate extends ContainsPatternPredicate {
        private static final long serialVersionUID = 0;

        ContainsPatternFromStringPredicate(String str) {
            super(h.a(str));
        }

        @Override // com.google.common.base.Predicates.ContainsPatternPredicate
        public String toString() {
            return "Predicates.containsPattern(" + this.pattern.pattern() + ")";
        }
    }

    private static class ContainsPatternPredicate implements i, Serializable {
        private static final long serialVersionUID = 0;
        final CommonPattern pattern;

        ContainsPatternPredicate(CommonPattern commonPattern) {
            this.pattern = (CommonPattern) Preconditions.checkNotNull(commonPattern);
        }

        @Override // com.google.common.base.i
        public boolean equals(Object obj) {
            if (!(obj instanceof ContainsPatternPredicate)) {
                return false;
            }
            ContainsPatternPredicate containsPatternPredicate = (ContainsPatternPredicate) obj;
            return Objects.equal(this.pattern.pattern(), containsPatternPredicate.pattern.pattern()) && this.pattern.flags() == containsPatternPredicate.pattern.flags();
        }

        public int hashCode() {
            return Objects.hashCode(this.pattern.pattern(), Integer.valueOf(this.pattern.flags()));
        }

        public String toString() {
            return "Predicates.contains(" + MoreObjects.toStringHelper(this.pattern).add("pattern", this.pattern.pattern()).add("pattern.flags", this.pattern.flags()).toString() + ")";
        }

        @Override // com.google.common.base.i
        public boolean apply(CharSequence charSequence) {
            return this.pattern.matcher(charSequence).find();
        }
    }

    private static class InPredicate<T> implements i, Serializable {
        private static final long serialVersionUID = 0;
        private final Collection<?> target;

        @Override // com.google.common.base.i
        public boolean apply(T t10) {
            try {
                return this.target.contains(t10);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // com.google.common.base.i
        public boolean equals(Object obj) {
            if (obj instanceof InPredicate) {
                return this.target.equals(((InPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.target + ")";
        }

        private InPredicate(Collection collection) {
            this.target = (Collection) Preconditions.checkNotNull(collection);
        }
    }

    private static class InstanceOfPredicate<T> implements i, Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> clazz;

        @Override // com.google.common.base.i
        public boolean apply(T t10) {
            return this.clazz.isInstance(t10);
        }

        @Override // com.google.common.base.i
        public boolean equals(Object obj) {
            return (obj instanceof InstanceOfPredicate) && this.clazz == ((InstanceOfPredicate) obj).clazz;
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        public String toString() {
            return "Predicates.instanceOf(" + this.clazz.getName() + ")";
        }

        private InstanceOfPredicate(Class cls) {
            this.clazz = (Class) Preconditions.checkNotNull(cls);
        }
    }

    private static class IsEqualToPredicate implements i, Serializable {
        private static final long serialVersionUID = 0;
        private final Object target;

        @Override // com.google.common.base.i
        public boolean apply(Object obj) {
            return this.target.equals(obj);
        }

        i d() {
            return this;
        }

        @Override // com.google.common.base.i
        public boolean equals(Object obj) {
            if (obj instanceof IsEqualToPredicate) {
                return this.target.equals(((IsEqualToPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.target + ")";
        }

        private IsEqualToPredicate(Object obj) {
            this.target = obj;
        }
    }

    private static class NotPredicate<T> implements i, Serializable {
        private static final long serialVersionUID = 0;
        final i predicate;

        NotPredicate(i iVar) {
            this.predicate = (i) Preconditions.checkNotNull(iVar);
        }

        @Override // com.google.common.base.i
        public boolean apply(T t10) {
            return !this.predicate.apply(t10);
        }

        @Override // com.google.common.base.i
        public boolean equals(Object obj) {
            if (obj instanceof NotPredicate) {
                return this.predicate.equals(((NotPredicate) obj).predicate);
            }
            return false;
        }

        public int hashCode() {
            return ~this.predicate.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.predicate + ")";
        }
    }

    enum ObjectPredicate implements i {
        ALWAYS_TRUE { // from class: com.google.common.base.Predicates.ObjectPredicate.1
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.i
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        },
        ALWAYS_FALSE { // from class: com.google.common.base.Predicates.ObjectPredicate.2
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.i
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        },
        IS_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.3
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.i
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        },
        NOT_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.4
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.i
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        };

        @Override // com.google.common.base.i
        public abstract /* synthetic */ boolean apply(Object obj);

        i g() {
            return this;
        }
    }

    private static class OrPredicate<T> implements i, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends i> components;

        @Override // com.google.common.base.i
        public boolean apply(T t10) {
            for (int i10 = 0; i10 < this.components.size(); i10++) {
                if (this.components.get(i10).apply(t10)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.base.i
        public boolean equals(Object obj) {
            if (obj instanceof OrPredicate) {
                return this.components.equals(((OrPredicate) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 87855567;
        }

        public String toString() {
            return Predicates.e("or", this.components);
        }

        private OrPredicate(List list) {
            this.components = list;
        }
    }

    private static class SubtypeOfPredicate implements i, Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> clazz;

        @Override // com.google.common.base.i
        public boolean equals(Object obj) {
            return (obj instanceof SubtypeOfPredicate) && this.clazz == ((SubtypeOfPredicate) obj).clazz;
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        public String toString() {
            return "Predicates.subtypeOf(" + this.clazz.getName() + ")";
        }

        private SubtypeOfPredicate(Class cls) {
            this.clazz = (Class) Preconditions.checkNotNull(cls);
        }

        @Override // com.google.common.base.i
        public boolean apply(Class<?> cls) {
            return this.clazz.isAssignableFrom(cls);
        }
    }

    public static <T> i alwaysFalse() {
        return ObjectPredicate.ALWAYS_FALSE.g();
    }

    public static <T> i alwaysTrue() {
        return ObjectPredicate.ALWAYS_TRUE.g();
    }

    public static <T> i and(Iterable<? extends i> iterable) {
        return new AndPredicate(c(iterable));
    }

    private static List b(i iVar, i iVar2) {
        return Arrays.asList(iVar, iVar2);
    }

    static List c(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Preconditions.checkNotNull(it.next()));
        }
        return arrayList;
    }

    public static <A, B> i compose(i iVar, d dVar) {
        return new CompositionPredicate(iVar, dVar);
    }

    public static i contains(Pattern pattern) {
        return new ContainsPatternPredicate(new JdkPattern(pattern));
    }

    public static i containsPattern(String str) {
        return new ContainsPatternFromStringPredicate(str);
    }

    private static List d(Object... objArr) {
        return c(Arrays.asList(objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(String str, Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(str);
        sb2.append('(');
        boolean z10 = true;
        for (Object obj : iterable) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static <T> i equalTo(T t10) {
        return t10 == null ? isNull() : new IsEqualToPredicate(t10).d();
    }

    public static <T> i in(Collection<? extends T> collection) {
        return new InPredicate(collection);
    }

    public static <T> i instanceOf(Class<?> cls) {
        return new InstanceOfPredicate(cls);
    }

    public static <T> i isNull() {
        return ObjectPredicate.IS_NULL.g();
    }

    public static <T> i not(i iVar) {
        return new NotPredicate(iVar);
    }

    public static <T> i notNull() {
        return ObjectPredicate.NOT_NULL.g();
    }

    public static <T> i or(Iterable<? extends i> iterable) {
        return new OrPredicate(c(iterable));
    }

    public static i subtypeOf(Class<?> cls) {
        return new SubtypeOfPredicate(cls);
    }

    @SafeVarargs
    public static <T> i and(i... iVarArr) {
        return new AndPredicate(d(iVarArr));
    }

    @SafeVarargs
    public static <T> i or(i... iVarArr) {
        return new OrPredicate(d(iVarArr));
    }

    public static <T> i and(i iVar, i iVar2) {
        return new AndPredicate(b((i) Preconditions.checkNotNull(iVar), (i) Preconditions.checkNotNull(iVar2)));
    }

    public static <T> i or(i iVar, i iVar2) {
        return new OrPredicate(b((i) Preconditions.checkNotNull(iVar), (i) Preconditions.checkNotNull(iVar2)));
    }
}
