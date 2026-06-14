package kotlinx.coroutines.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ExceptionsConstructorKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f78929a = m(Throwable.class, -1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f78930b;

    static final class a implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f78931a = new a();

        a() {
        }

        @Override // oc.l
        public final Void invoke(Throwable th) {
            return null;
        }
    }

    static {
        d dVar;
        try {
            dVar = FastServiceLoaderKt.getANDROID_DETECTED() ? c0.f78962a : b.f78955a;
        } catch (Throwable unused) {
            dVar = c0.f78962a;
        }
        f78930b = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oc.l f(Class cls) {
        Object next;
        oc.l lVar;
        Pair pair;
        a aVar = a.f78931a;
        if (f78929a != m(cls, 0)) {
            return aVar;
        }
        Constructor<?>[] constructors = cls.getConstructors();
        ArrayList arrayList = new ArrayList(constructors.length);
        int length = constructors.length;
        int i10 = 0;
        while (true) {
            next = null;
            if (i10 >= length) {
                break;
            }
            final Constructor<?> constructor = constructors[i10];
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            int length2 = parameterTypes.length;
            if (length2 == 0) {
                pair = TuplesKt.to(n(new oc.l() { // from class: kotlinx.coroutines.internal.h
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return ExceptionsConstructorKt.j(constructor, (Throwable) obj);
                    }
                }), 0);
            } else if (length2 != 1) {
                pair = length2 != 2 ? TuplesKt.to(null, -1) : (Intrinsics.areEqual(parameterTypes[0], String.class) && Intrinsics.areEqual(parameterTypes[1], Throwable.class)) ? TuplesKt.to(n(new oc.l() { // from class: kotlinx.coroutines.internal.e
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return ExceptionsConstructorKt.g(constructor, (Throwable) obj);
                    }
                }), 3) : TuplesKt.to(null, -1);
            } else {
                Class<?> cls2 = parameterTypes[0];
                pair = Intrinsics.areEqual(cls2, String.class) ? TuplesKt.to(n(new oc.l() { // from class: kotlinx.coroutines.internal.f
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return ExceptionsConstructorKt.h(constructor, (Throwable) obj);
                    }
                }), 2) : Intrinsics.areEqual(cls2, Throwable.class) ? TuplesKt.to(n(new oc.l() { // from class: kotlinx.coroutines.internal.g
                    @Override // oc.l
                    public final Object invoke(Object obj) {
                        return ExceptionsConstructorKt.i(constructor, (Throwable) obj);
                    }
                }), 1) : TuplesKt.to(null, -1);
            }
            arrayList.add(pair);
            i10++;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((Pair) next).getSecond()).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((Pair) next2).getSecond()).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        }
        Pair pair2 = (Pair) next;
        return (pair2 == null || (lVar = (oc.l) pair2.getFirst()) == null) ? aVar : lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable g(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(th.getMessage(), th);
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        return (Throwable) objNewInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable h(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(th.getMessage());
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        Throwable th2 = (Throwable) objNewInstance;
        th2.initCause(th);
        return th2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable i(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(th);
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        return (Throwable) objNewInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable j(Constructor constructor, Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = constructor.newInstance(null);
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
        Throwable th2 = (Throwable) objNewInstance;
        th2.initCause(th);
        return th2;
    }

    private static final int k(Class cls, int i10) {
        do {
            int i11 = 0;
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    i11++;
                }
            }
            i10 += i11;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i10;
    }

    static /* synthetic */ int l(Class cls, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return k(cls, i10);
    }

    private static final int m(Class cls, int i10) {
        Object objM8231constructorimpl;
        JvmClassMappingKt.getKotlinClass(cls);
        try {
            Result.a aVar = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(Integer.valueOf(l(cls, 0, 1, null)));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        Integer numValueOf = Integer.valueOf(i10);
        if (Result.m8236isFailureimpl(objM8231constructorimpl)) {
            objM8231constructorimpl = numValueOf;
        }
        return ((Number) objM8231constructorimpl).intValue();
    }

    private static final oc.l n(final oc.l lVar) {
        return new oc.l() { // from class: kotlinx.coroutines.internal.i
            @Override // oc.l
            public final Object invoke(Object obj) {
                return ExceptionsConstructorKt.o(lVar, (Throwable) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable o(oc.l lVar, Throwable th) {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            Throwable th2 = (Throwable) lVar.invoke(th);
            if (!Intrinsics.areEqual(th.getMessage(), th2.getMessage()) && !Intrinsics.areEqual(th2.getMessage(), th.toString())) {
                th2 = null;
            }
            objM8231constructorimpl = Result.m8231constructorimpl(th2);
        } catch (Throwable th3) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th3));
        }
        return (Throwable) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final <E extends Throwable> E tryCopyException(@NotNull E e10) {
        Object objM8231constructorimpl;
        if (!(e10 instanceof kotlinx.coroutines.n)) {
            return (E) f78930b.get(e10.getClass()).invoke(e10);
        }
        try {
            Result.a aVar = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(((kotlinx.coroutines.n) e10).createCopy());
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8236isFailureimpl(objM8231constructorimpl)) {
            objM8231constructorimpl = null;
        }
        return (E) objM8231constructorimpl;
    }
}
