package com.fyber.inneractive.sdk.protobuf;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class p2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p2 f18476c = new p2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f18478b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1 f18477a = new x1();

    public final t2 a(Class cls) {
        t2 t2VarA;
        j2 j2Var;
        Class cls2;
        Charset charset = l1.f18453a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        t2 t2Var = (t2) this.f18478b.get(cls);
        if (t2Var != null) {
            return t2Var;
        }
        x1 x1Var = this.f18477a;
        x1Var.getClass();
        Class cls3 = u2.f18522a;
        if (!z0.class.isAssignableFrom(cls) && (cls2 = u2.f18522a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        r2 r2VarB = x1Var.f18557a.b(cls);
        if ((r2VarB.f18493d & 2) == 2) {
            if (z0.class.isAssignableFrom(cls)) {
                j2Var = new j2(u2.f18525d, k0.f18447a, r2VarB.f18490a);
            } else {
                o3 o3Var = u2.f18523b;
                j0 j0Var = k0.f18448b;
                if (j0Var == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                j2Var = new j2(o3Var, j0Var, r2VarB.f18490a);
            }
            t2VarA = j2Var;
        } else if (z0.class.isAssignableFrom(cls)) {
            t2VarA = ((r2VarB.f18493d & 1) == 1 ? o2.PROTO2 : o2.PROTO3) == o2.PROTO2 ? i2.a(r2VarB, l2.f18456b, t1.f18510b, u2.f18525d, k0.f18447a, a2.f18369b) : i2.a(r2VarB, l2.f18456b, t1.f18510b, u2.f18525d, (j0) null, a2.f18369b);
        } else {
            if (((r2VarB.f18493d & 1) == 1 ? o2.PROTO2 : o2.PROTO3) == o2.PROTO2) {
                k2 k2Var = l2.f18455a;
                r1 r1Var = t1.f18509a;
                o3 o3Var2 = u2.f18523b;
                j0 j0Var2 = k0.f18448b;
                if (j0Var2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                t2VarA = i2.a(r2VarB, k2Var, r1Var, o3Var2, j0Var2, a2.f18368a);
            } else {
                t2VarA = i2.a(r2VarB, l2.f18455a, t1.f18509a, u2.f18524c, (j0) null, a2.f18368a);
            }
        }
        t2 t2Var2 = (t2) this.f18478b.putIfAbsent(cls, t2VarA);
        return t2Var2 != null ? t2Var2 : t2VarA;
    }
}
