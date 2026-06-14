package com.google.common.reflect;

import com.google.common.base.Preconditions;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.z5;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements AnnotatedElement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Invokable f28116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TypeToken f28118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ImmutableList f28119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f28120e;

    b(Invokable invokable, int i10, TypeToken typeToken, Annotation[] annotationArr, Object obj) {
        this.f28116a = invokable;
        this.f28117b = i10;
        this.f28118c = typeToken;
        this.f28119d = ImmutableList.copyOf(annotationArr);
        this.f28120e = obj;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f28117b == bVar.f28117b && this.f28116a.equals(bVar.f28116a);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends Annotation> A getAnnotation(Class<A> cls) {
        Preconditions.checkNotNull(cls);
        z5 it = this.f28119d.iterator();
        while (it.hasNext()) {
            Annotation annotation = (Annotation) it.next();
            if (cls.isInstance(annotation)) {
                return cls.cast(annotation);
            }
        }
        return null;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getAnnotations() {
        return getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends Annotation> A[] getAnnotationsByType(Class<A> cls) {
        return (A[]) getDeclaredAnnotationsByType(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends Annotation> A getDeclaredAnnotation(Class<A> cls) {
        Preconditions.checkNotNull(cls);
        return (A) FluentIterable.from(this.f28119d).filter(cls).first().orNull();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getDeclaredAnnotations() {
        return (Annotation[]) this.f28119d.toArray(new Annotation[0]);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends Annotation> A[] getDeclaredAnnotationsByType(Class<A> cls) {
        return (A[]) ((Annotation[]) FluentIterable.from(this.f28119d).filter(cls).toArray(cls));
    }

    public Invokable<?, ?> getDeclaringInvokable() {
        return this.f28116a;
    }

    public TypeToken<?> getType() {
        return this.f28118c;
    }

    public int hashCode() {
        return this.f28117b;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public boolean isAnnotationPresent(Class<? extends Annotation> cls) {
        return getAnnotation(cls) != null;
    }

    public String toString() {
        return this.f28118c + " arg" + this.f28117b;
    }
}
