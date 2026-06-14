package org.slf4j.helpers;

/* JADX INFO: loaded from: classes3.dex */
public class NormalizedParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f81470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f81471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Throwable f81472c;

    public NormalizedParameters(String str, Object[] objArr, Throwable th) {
        this.f81470a = str;
        this.f81471b = objArr;
        this.f81472c = th;
    }

    public static Throwable getThrowableCandidate(Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                return (Throwable) obj;
            }
        }
        return null;
    }

    public static NormalizedParameters normalize(String str, Object[] objArr, Throwable th) {
        if (th != null) {
            return new NormalizedParameters(str, objArr, th);
        }
        if (objArr == null || objArr.length == 0) {
            return new NormalizedParameters(str, objArr, th);
        }
        Throwable throwableCandidate = getThrowableCandidate(objArr);
        return throwableCandidate != null ? new NormalizedParameters(str, MessageFormatter.trimmedCopy(objArr), throwableCandidate) : new NormalizedParameters(str, objArr);
    }

    public static Object[] trimmedCopy(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        if (length > 0) {
            System.arraycopy(objArr, 0, objArr2, 0, length);
        }
        return objArr2;
    }

    public Object[] getArguments() {
        return this.f81471b;
    }

    public String getMessage() {
        return this.f81470a;
    }

    public Throwable getThrowable() {
        return this.f81472c;
    }

    public NormalizedParameters(String str, Object[] objArr) {
        this(str, objArr, null);
    }

    public static NormalizedParameters normalize(org.slf4j.event.c cVar) {
        return normalize(cVar.getMessage(), cVar.getArgumentArray(), cVar.getThrowable());
    }
}
