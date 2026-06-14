package io.odeeo.internal.q2;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes10.dex */
public final class v implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f74225a = new v();

    public static Annotation[] a(Annotation[] annotationArr) {
        if (w.a(annotationArr, (Class<? extends Annotation>) u.class)) {
            return annotationArr;
        }
        Annotation[] annotationArr2 = new Annotation[annotationArr.length + 1];
        annotationArr2[0] = f74225a;
        System.arraycopy(annotationArr, 0, annotationArr2, 1, annotationArr.length);
        return annotationArr2;
    }

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return u.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        return obj instanceof u;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return 0;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        return "@" + u.class.getName() + "()";
    }
}
