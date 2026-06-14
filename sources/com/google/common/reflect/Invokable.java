package com.google.common.reflect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Invokable<T, R> implements AnnotatedElement, Member {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f28073c = e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibleObject f28074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Member f28075b;

    static class a extends Invokable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Constructor f28076d;

        a(Constructor constructor) {
            super(constructor);
            this.f28076d = constructor;
        }

        private boolean g() {
            Class<T> declaringClass = this.f28076d.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() != null) {
                return true;
            }
            return declaringClass.getEnclosingMethod() != null ? !Modifier.isStatic(r1.getModifiers()) : (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) ? false : true;
        }

        @Override // com.google.common.reflect.Invokable
        Type[] a() {
            return this.f28076d.getGenericExceptionTypes();
        }

        @Override // com.google.common.reflect.Invokable
        Type[] b() {
            Type[] genericParameterTypes = this.f28076d.getGenericParameterTypes();
            if (genericParameterTypes.length <= 0 || !g()) {
                return genericParameterTypes;
            }
            Class<?>[] parameterTypes = this.f28076d.getParameterTypes();
            return (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == getDeclaringClass().getEnclosingClass()) ? (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length) : genericParameterTypes;
        }

        @Override // com.google.common.reflect.Invokable
        Type c() {
            Class<? super T> declaringClass = getDeclaringClass();
            TypeVariable<Class<? super T>>[] typeParameters = declaringClass.getTypeParameters();
            return typeParameters.length > 0 ? Types.l(declaringClass, typeParameters) : declaringClass;
        }

        @Override // com.google.common.reflect.Invokable
        final Annotation[][] d() {
            return this.f28076d.getParameterAnnotations();
        }

        @Override // com.google.common.reflect.Invokable
        final Object f(Object obj, Object[] objArr) {
            try {
                return this.f28076d.newInstance(objArr);
            } catch (InstantiationException e10) {
                throw new RuntimeException(this.f28076d + " failed.", e10);
            }
        }

        @Override // com.google.common.reflect.Invokable
        public final TypeVariable<?>[] getTypeParameters() {
            TypeVariable<Class<? super T>>[] typeParameters = getDeclaringClass().getTypeParameters();
            TypeVariable<Constructor<T>>[] typeParameters2 = this.f28076d.getTypeParameters();
            TypeVariable<?>[] typeVariableArr = new TypeVariable[typeParameters.length + typeParameters2.length];
            System.arraycopy(typeParameters, 0, typeVariableArr, 0, typeParameters.length);
            System.arraycopy(typeParameters2, 0, typeVariableArr, typeParameters.length, typeParameters2.length);
            return typeVariableArr;
        }

        @Override // com.google.common.reflect.Invokable
        public final boolean isOverridable() {
            return false;
        }

        @Override // com.google.common.reflect.Invokable
        public final boolean isVarArgs() {
            return this.f28076d.isVarArgs();
        }
    }

    static class b extends Invokable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Method f28077d;

        b(Method method) {
            super(method);
            this.f28077d = method;
        }

        @Override // com.google.common.reflect.Invokable
        Type[] a() {
            return this.f28077d.getGenericExceptionTypes();
        }

        @Override // com.google.common.reflect.Invokable
        Type[] b() {
            return this.f28077d.getGenericParameterTypes();
        }

        @Override // com.google.common.reflect.Invokable
        Type c() {
            return this.f28077d.getGenericReturnType();
        }

        @Override // com.google.common.reflect.Invokable
        final Annotation[][] d() {
            return this.f28077d.getParameterAnnotations();
        }

        @Override // com.google.common.reflect.Invokable
        final Object f(Object obj, Object[] objArr) {
            return this.f28077d.invoke(obj, objArr);
        }

        @Override // com.google.common.reflect.Invokable
        public final TypeVariable<?>[] getTypeParameters() {
            return this.f28077d.getTypeParameters();
        }

        @Override // com.google.common.reflect.Invokable
        public final boolean isOverridable() {
            return (isFinal() || isPrivate() || isStatic() || Modifier.isFinal(getDeclaringClass().getModifiers())) ? false : true;
        }

        @Override // com.google.common.reflect.Invokable
        public final boolean isVarArgs() {
            return this.f28077d.isVarArgs();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    Invokable(AccessibleObject accessibleObject) {
        Preconditions.checkNotNull(accessibleObject);
        this.f28074a = accessibleObject;
        this.f28075b = (Member) accessibleObject;
    }

    private static boolean e() {
        try {
            Class.forName("java.lang.reflect.AnnotatedType");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static Invokable<?, Object> from(Method method) {
        return new b(method);
    }

    abstract Type[] a();

    abstract Type[] b();

    abstract Type c();

    abstract Annotation[][] d();

    public boolean equals(Object obj) {
        if (!(obj instanceof Invokable)) {
            return false;
        }
        Invokable invokable = (Invokable) obj;
        return getOwnerType().equals(invokable.getOwnerType()) && this.f28075b.equals(invokable.f28075b);
    }

    abstract Object f(Object obj, Object[] objArr);

    @Override // java.lang.reflect.AnnotatedElement
    public final <A extends Annotation> A getAnnotation(Class<A> cls) {
        return (A) this.f28074a.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.f28074a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.f28074a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class<? super T> getDeclaringClass() {
        return (Class<? super T>) this.f28075b.getDeclaringClass();
    }

    public final ImmutableList<TypeToken<? extends Throwable>> getExceptionTypes() {
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (Type type : a()) {
            aVarBuilder.add((Object) TypeToken.of(type));
        }
        return aVarBuilder.build();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.f28075b.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.f28075b.getName();
    }

    public TypeToken<T> getOwnerType() {
        return TypeToken.of((Class) getDeclaringClass());
    }

    public final ImmutableList<com.google.common.reflect.b> getParameters() {
        Type[] typeArrB = b();
        Annotation[][] annotationArrD = d();
        Object[] objArr = new Object[typeArrB.length];
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (int i10 = 0; i10 < typeArrB.length; i10++) {
            aVarBuilder.add((Object) new com.google.common.reflect.b(this, i10, TypeToken.of(typeArrB[i10]), annotationArrD[i10], objArr[i10]));
        }
        return aVarBuilder.build();
    }

    public final TypeToken<? extends R> getReturnType() {
        return (TypeToken<? extends R>) TypeToken.of(c());
    }

    public abstract TypeVariable<?>[] getTypeParameters();

    public int hashCode() {
        return this.f28075b.hashCode();
    }

    public final R invoke(T t10, Object... objArr) throws IllegalAccessException, InvocationTargetException {
        return (R) f(t10, (Object[]) Preconditions.checkNotNull(objArr));
    }

    public final boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    public final boolean isAccessible() {
        return this.f28074a.isAccessible();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class<? extends Annotation> cls) {
        return this.f28074a.isAnnotationPresent(cls);
    }

    public final boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    public final boolean isNative() {
        return Modifier.isNative(getModifiers());
    }

    public abstract boolean isOverridable();

    public final boolean isPackagePrivate() {
        return (isPrivate() || isPublic() || isProtected()) ? false : true;
    }

    public final boolean isPrivate() {
        return Modifier.isPrivate(getModifiers());
    }

    public final boolean isProtected() {
        return Modifier.isProtected(getModifiers());
    }

    public final boolean isPublic() {
        return Modifier.isPublic(getModifiers());
    }

    public final boolean isStatic() {
        return Modifier.isStatic(getModifiers());
    }

    public final boolean isSynchronized() {
        return Modifier.isSynchronized(getModifiers());
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.f28075b.isSynthetic();
    }

    public abstract boolean isVarArgs();

    public final <R1 extends R> Invokable<T, R1> returning(Class<R1> cls) {
        return returning(TypeToken.of((Class) cls));
    }

    public final void setAccessible(boolean z10) {
        this.f28074a.setAccessible(z10);
    }

    public String toString() {
        return this.f28075b.toString();
    }

    public final boolean trySetAccessible() {
        try {
            this.f28074a.setAccessible(true);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static <T> Invokable<T, T> from(Constructor<T> constructor) {
        return new a(constructor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R1 extends R> Invokable<T, R1> returning(TypeToken<R1> typeToken) {
        if (typeToken.isSupertypeOf(getReturnType())) {
            return this;
        }
        throw new IllegalArgumentException("Invokable is known to return " + getReturnType() + ", not " + typeToken);
    }
}
