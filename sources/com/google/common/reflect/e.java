package com.google.common.reflect;

import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.common.reflect.Types;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f28121a;

    class a extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f28122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Type f28123c;

        a(Map map, Type type) {
            this.f28122b = map;
            this.f28123c = type;
        }

        @Override // com.google.common.reflect.h
        void a(Class cls) {
            if (this.f28123c instanceof WildcardType) {
                return;
            }
            throw new IllegalArgumentException("No type mapping from " + cls + " to " + this.f28123c);
        }

        @Override // com.google.common.reflect.h
        void b(GenericArrayType genericArrayType) {
            Type type = this.f28123c;
            if (type instanceof WildcardType) {
                return;
            }
            Type typeI = Types.i(type);
            Preconditions.checkArgument(typeI != null, "%s is not an array type.", this.f28123c);
            e.g(this.f28122b, genericArrayType.getGenericComponentType(), typeI);
        }

        @Override // com.google.common.reflect.h
        void c(ParameterizedType parameterizedType) {
            Type type = this.f28123c;
            if (type instanceof WildcardType) {
                return;
            }
            ParameterizedType parameterizedType2 = (ParameterizedType) e.e(ParameterizedType.class, type);
            if (parameterizedType.getOwnerType() != null && parameterizedType2.getOwnerType() != null) {
                e.g(this.f28122b, parameterizedType.getOwnerType(), parameterizedType2.getOwnerType());
            }
            Preconditions.checkArgument(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, this.f28123c);
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
            Preconditions.checkArgument(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
            for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
                e.g(this.f28122b, actualTypeArguments[i10], actualTypeArguments2[i10]);
            }
        }

        @Override // com.google.common.reflect.h
        void d(TypeVariable typeVariable) {
            this.f28122b.put(new d(typeVariable), this.f28123c);
        }

        @Override // com.google.common.reflect.h
        void e(WildcardType wildcardType) {
            Type type = this.f28123c;
            if (type instanceof WildcardType) {
                WildcardType wildcardType2 = (WildcardType) type;
                Type[] upperBounds = wildcardType.getUpperBounds();
                Type[] upperBounds2 = wildcardType2.getUpperBounds();
                Type[] lowerBounds = wildcardType.getLowerBounds();
                Type[] lowerBounds2 = wildcardType2.getLowerBounds();
                Preconditions.checkArgument(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, this.f28123c);
                for (int i10 = 0; i10 < upperBounds.length; i10++) {
                    e.g(this.f28122b, upperBounds[i10], upperBounds2[i10]);
                }
                for (int i11 = 0; i11 < lowerBounds.length; i11++) {
                    e.g(this.f28122b, lowerBounds[i11], lowerBounds2[i11]);
                }
            }
        }
    }

    private static final class b extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f28124b = Maps.newHashMap();

        private b() {
        }

        static ImmutableMap f(Type type) {
            Preconditions.checkNotNull(type);
            b bVar = new b();
            bVar.visit(type);
            return ImmutableMap.copyOf(bVar.f28124b);
        }

        private void g(d dVar, Type type) {
            if (this.f28124b.containsKey(dVar)) {
                return;
            }
            Type type2 = type;
            while (type2 != null) {
                if (dVar.a(type2)) {
                    while (type != null) {
                        type = (Type) this.f28124b.remove(d.c(type));
                    }
                    return;
                }
                type2 = (Type) this.f28124b.get(d.c(type2));
            }
            this.f28124b.put(dVar, type);
        }

        @Override // com.google.common.reflect.h
        void a(Class cls) {
            visit(cls.getGenericSuperclass());
            visit(cls.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.h
        void c(ParameterizedType parameterizedType) {
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Preconditions.checkState(typeParameters.length == actualTypeArguments.length);
            for (int i10 = 0; i10 < typeParameters.length; i10++) {
                g(new d(typeParameters[i10]), actualTypeArguments[i10]);
            }
            visit(cls);
            visit(parameterizedType.getOwnerType());
        }

        @Override // com.google.common.reflect.h
        void d(TypeVariable typeVariable) {
            visit(typeVariable.getBounds());
        }

        @Override // com.google.common.reflect.h
        void e(WildcardType wildcardType) {
            visit(wildcardType.getUpperBounds());
        }
    }

    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TypeVariable f28129a;

        d(TypeVariable typeVariable) {
            this.f28129a = (TypeVariable) Preconditions.checkNotNull(typeVariable);
        }

        private boolean b(TypeVariable typeVariable) {
            return this.f28129a.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && this.f28129a.getName().equals(typeVariable.getName());
        }

        static d c(Type type) {
            if (type instanceof TypeVariable) {
                return new d((TypeVariable) type);
            }
            return null;
        }

        boolean a(Type type) {
            if (type instanceof TypeVariable) {
                return b((TypeVariable) type);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return b(((d) obj).f28129a);
            }
            return false;
        }

        public int hashCode() {
            return Objects.hashCode(this.f28129a.getGenericDeclaration(), this.f28129a.getName());
        }

        public String toString() {
            return this.f28129a.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.e$e, reason: collision with other inner class name */
    private static class C0367e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final C0367e f28130b = new C0367e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f28131a;

        /* JADX INFO: renamed from: com.google.common.reflect.e$e$a */
        class a extends C0367e {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ TypeVariable f28132c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C0367e f28133d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C0367e c0367e, AtomicInteger atomicInteger, TypeVariable typeVariable) {
                super(atomicInteger, null);
                this.f28132c = typeVariable;
                this.f28133d = c0367e;
            }

            @Override // com.google.common.reflect.e.C0367e
            TypeVariable b(Type[] typeArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(typeArr));
                linkedHashSet.addAll(Arrays.asList(this.f28132c.getBounds()));
                if (linkedHashSet.size() > 1) {
                    linkedHashSet.remove(Object.class);
                }
                return super.b((Type[]) linkedHashSet.toArray(new Type[0]));
            }
        }

        /* synthetic */ C0367e(AtomicInteger atomicInteger, a aVar) {
            this(atomicInteger);
        }

        private Type c(Type type) {
            if (type == null) {
                return null;
            }
            return a(type);
        }

        private C0367e d(TypeVariable typeVariable) {
            return new a(this, this.f28131a, typeVariable);
        }

        private C0367e e() {
            return new C0367e(this.f28131a);
        }

        final Type a(Type type) {
            Preconditions.checkNotNull(type);
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return type;
            }
            if (type instanceof GenericArrayType) {
                return Types.j(e().a(((GenericArrayType) type).getGenericComponentType()));
            }
            if (!(type instanceof ParameterizedType)) {
                if (!(type instanceof WildcardType)) {
                    throw new AssertionError("must have been one of the known types");
                }
                WildcardType wildcardType = (WildcardType) type;
                return wildcardType.getLowerBounds().length == 0 ? b(wildcardType.getUpperBounds()) : type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
                actualTypeArguments[i10] = d(typeParameters[i10]).a(actualTypeArguments[i10]);
            }
            return Types.m(e().c(parameterizedType.getOwnerType()), cls, actualTypeArguments);
        }

        TypeVariable b(Type[] typeArr) {
            return Types.k(C0367e.class, "capture#" + this.f28131a.incrementAndGet() + "-of ? extends " + Joiner.on('&').join(typeArr), typeArr);
        }

        private C0367e() {
            this(new AtomicInteger());
        }

        private C0367e(AtomicInteger atomicInteger) {
            this.f28131a = atomicInteger;
        }
    }

    /* synthetic */ e(c cVar, a aVar) {
        this(cVar);
    }

    static e d(Type type) {
        return new e().m(b.f(type));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object e(Class cls, Object obj) {
        try {
            return cls.cast(obj);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException(obj + " is not a " + cls.getSimpleName());
        }
    }

    static e f(Type type) {
        return new e().m(b.f(C0367e.f28130b.a(type)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(Map map, Type type, Type type2) {
        if (type.equals(type2)) {
            return;
        }
        new a(map, type2).visit(type);
    }

    private Type h(GenericArrayType genericArrayType) {
        return Types.j(resolveType(genericArrayType.getGenericComponentType()));
    }

    private ParameterizedType i(ParameterizedType parameterizedType) {
        Type ownerType = parameterizedType.getOwnerType();
        return Types.m(ownerType == null ? null : resolveType(ownerType), (Class) resolveType(parameterizedType.getRawType()), j(parameterizedType.getActualTypeArguments()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Type[] j(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i10 = 0; i10 < typeArr.length; i10++) {
            typeArr2[i10] = resolveType(typeArr[i10]);
        }
        return typeArr2;
    }

    private WildcardType l(WildcardType wildcardType) {
        return new Types.WildcardTypeImpl(j(wildcardType.getLowerBounds()), j(wildcardType.getUpperBounds()));
    }

    Type[] k(Type[] typeArr) {
        for (int i10 = 0; i10 < typeArr.length; i10++) {
            typeArr[i10] = resolveType(typeArr[i10]);
        }
        return typeArr;
    }

    e m(Map map) {
        return new e(this.f28121a.b(map));
    }

    public Type resolveType(Type type) {
        Preconditions.checkNotNull(type);
        return type instanceof TypeVariable ? this.f28121a.a((TypeVariable) type) : type instanceof ParameterizedType ? i((ParameterizedType) type) : type instanceof GenericArrayType ? h((GenericArrayType) type) : type instanceof WildcardType ? l((WildcardType) type) : type;
    }

    public e where(Type type, Type type2) {
        HashMap mapNewHashMap = Maps.newHashMap();
        g(mapNewHashMap, (Type) Preconditions.checkNotNull(type), (Type) Preconditions.checkNotNull(type2));
        return m(mapNewHashMap);
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableMap f28125a;

        class a extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ TypeVariable f28126b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c f28127c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ c f28128d;

            a(c cVar, TypeVariable typeVariable, c cVar2) {
                this.f28126b = typeVariable;
                this.f28127c = cVar2;
                this.f28128d = cVar;
            }

            @Override // com.google.common.reflect.e.c
            public Type resolveInternal(TypeVariable<?> typeVariable, c cVar) {
                return typeVariable.getGenericDeclaration().equals(this.f28126b.getGenericDeclaration()) ? typeVariable : this.f28127c.resolveInternal(typeVariable, cVar);
            }
        }

        c() {
            this.f28125a = ImmutableMap.of();
        }

        final Type a(TypeVariable typeVariable) {
            return resolveInternal(typeVariable, new a(this, typeVariable, this));
        }

        final c b(Map map) {
            ImmutableMap.b bVarBuilder = ImmutableMap.builder();
            bVarBuilder.putAll(this.f28125a);
            for (Map.Entry entry : map.entrySet()) {
                d dVar = (d) entry.getKey();
                Type type = (Type) entry.getValue();
                Preconditions.checkArgument(!dVar.a(type), "Type variable %s bound to itself", dVar);
                bVarBuilder.put(dVar, type);
            }
            return new c(bVarBuilder.buildOrThrow());
        }

        Type resolveInternal(TypeVariable typeVariable, c cVar) {
            Type type = (Type) this.f28125a.get(new d(typeVariable));
            a aVar = null;
            if (type != null) {
                return new e(cVar, aVar).resolveType(type);
            }
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length == 0) {
                return typeVariable;
            }
            Type[] typeArrJ = new e(cVar, aVar).j(bounds);
            return (Types.b.f28110a && Arrays.equals(bounds, typeArrJ)) ? typeVariable : Types.k(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrJ);
        }

        private c(ImmutableMap immutableMap) {
            this.f28125a = immutableMap;
        }
    }

    public e() {
        this.f28121a = new c();
    }

    private e(c cVar) {
        this.f28121a = cVar;
    }
}
