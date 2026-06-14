package com.google.common.reflect;

import com.google.common.collect.Sets;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f28134a = Sets.newHashSet();

    h() {
    }

    void a(Class cls) {
    }

    void b(GenericArrayType genericArrayType) {
    }

    void c(ParameterizedType parameterizedType) {
    }

    abstract void d(TypeVariable typeVariable);

    abstract void e(WildcardType wildcardType);

    public final void visit(Type... typeArr) {
        for (Type type : typeArr) {
            if (type != null && this.f28134a.add(type)) {
                try {
                    if (type instanceof TypeVariable) {
                        d((TypeVariable) type);
                    } else if (type instanceof WildcardType) {
                        e((WildcardType) type);
                    } else if (type instanceof ParameterizedType) {
                        c((ParameterizedType) type);
                    } else if (type instanceof Class) {
                        a((Class) type);
                    } else {
                        if (!(type instanceof GenericArrayType)) {
                            throw new AssertionError("Unknown type: " + type);
                        }
                        b((GenericArrayType) type);
                    }
                } catch (Throwable th) {
                    this.f28134a.remove(type);
                    throw th;
                }
            }
        }
    }
}
