package kotlinx.coroutines.internal;

import _COROUTINE.CoroutineDebuggingKt;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class StackTraceRecoveryKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final StackTraceElement f78946a = new a.a().coroutineBoundary();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f78947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f78948c;

    static {
        Object objM8231constructorimpl;
        Object objM8231constructorimpl2;
        try {
            Result.a aVar = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8234exceptionOrNullimpl(objM8231constructorimpl) != null) {
            objM8231constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f78947b = (String) objM8231constructorimpl;
        try {
            objM8231constructorimpl2 = Result.m8231constructorimpl(StackTraceRecoveryKt.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.a aVar3 = Result.f77513a;
            objM8231constructorimpl2 = Result.m8231constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m8234exceptionOrNullimpl(objM8231constructorimpl2) != null) {
            objM8231constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f78948c = (String) objM8231constructorimpl2;
    }

    private static final Pair a(Throwable th) {
        Throwable cause = th.getCause();
        if (cause == null || !Intrinsics.areEqual(cause.getClass(), th.getClass())) {
            return TuplesKt.to(th, new StackTraceElement[0]);
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (isArtificial(stackTraceElement)) {
                return TuplesKt.to(cause, stackTrace);
            }
        }
        return TuplesKt.to(th, new StackTraceElement[0]);
    }

    private static final Throwable b(Throwable th, Throwable th2, ArrayDeque arrayDeque) {
        arrayDeque.addFirst(f78946a);
        StackTraceElement[] stackTrace = th.getStackTrace();
        int iE = e(stackTrace, f78947b);
        int i10 = 0;
        if (iE == -1) {
            th2.setStackTrace((StackTraceElement[]) arrayDeque.toArray(new StackTraceElement[0]));
            return th2;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[arrayDeque.size() + iE];
        for (int i11 = 0; i11 < iE; i11++) {
            stackTraceElementArr[i11] = stackTrace[i11];
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            stackTraceElementArr[i10 + iE] = (StackTraceElement) it.next();
            i10++;
        }
        th2.setStackTrace(stackTraceElementArr);
        return th2;
    }

    private static final ArrayDeque c(kotlin.coroutines.jvm.internal.b bVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        StackTraceElement stackTraceElement = bVar.getStackTraceElement();
        if (stackTraceElement != null) {
            arrayDeque.add(stackTraceElement);
        }
        while (true) {
            bVar = bVar.getCallerFrame();
            if (bVar == null) {
                return arrayDeque;
            }
            StackTraceElement stackTraceElement2 = bVar.getStackTraceElement();
            if (stackTraceElement2 != null) {
                arrayDeque.add(stackTraceElement2);
            }
        }
    }

    private static final boolean d(StackTraceElement stackTraceElement, StackTraceElement stackTraceElement2) {
        return stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && Intrinsics.areEqual(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && Intrinsics.areEqual(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && Intrinsics.areEqual(stackTraceElement.getClassName(), stackTraceElement2.getClassName());
    }

    private static final int e(StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (Intrinsics.areEqual(str, stackTraceElementArr[i10].getClassName())) {
                return i10;
            }
        }
        return -1;
    }

    private static final void f(StackTraceElement[] stackTraceElementArr, ArrayDeque arrayDeque) {
        int length = stackTraceElementArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            } else if (isArtificial(stackTraceElementArr[i10])) {
                break;
            } else {
                i10++;
            }
        }
        int i11 = i10 + 1;
        int length2 = stackTraceElementArr.length - 1;
        if (i11 > length2) {
            return;
        }
        while (true) {
            if (d(stackTraceElementArr[length2], (StackTraceElement) arrayDeque.getLast())) {
                arrayDeque.removeLast();
            }
            arrayDeque.addFirst(stackTraceElementArr[length2]);
            if (length2 == i11) {
                return;
            } else {
                length2--;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable g(Throwable th, kotlin.coroutines.jvm.internal.b bVar) {
        Pair pairA = a(th);
        Throwable th2 = (Throwable) pairA.component1();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) pairA.component2();
        Throwable thTryCopyException = ExceptionsConstructorKt.tryCopyException(th2);
        if (thTryCopyException == null) {
            return th;
        }
        ArrayDeque arrayDequeC = c(bVar);
        if (arrayDequeC.isEmpty()) {
            return th;
        }
        if (th2 != th) {
            f(stackTraceElementArr, arrayDequeC);
        }
        return b(th2, thTryCopyException, arrayDequeC);
    }

    public static final void initCause(@NotNull Throwable th, @NotNull Throwable th2) {
        th.initCause(th2);
    }

    public static final boolean isArtificial(@NotNull StackTraceElement stackTraceElement) {
        return kotlin.text.j.startsWith$default(stackTraceElement.getClassName(), CoroutineDebuggingKt.getARTIFICIAL_FRAME_PACKAGE_NAME(), false, 2, (Object) null);
    }

    @NotNull
    public static final <E extends Throwable> E recoverStackTrace(@NotNull E e10) {
        return e10;
    }

    @NotNull
    public static final <E extends Throwable> E unwrap(@NotNull E e10) {
        return e10;
    }

    @NotNull
    public static final <E extends Throwable> E unwrapImpl(@NotNull E e10) {
        E e11 = (E) e10.getCause();
        if (e11 != null && Intrinsics.areEqual(e11.getClass(), e10.getClass())) {
            for (StackTraceElement stackTraceElement : e10.getStackTrace()) {
                if (isArtificial(stackTraceElement)) {
                    return e11;
                }
            }
        }
        return e10;
    }

    @NotNull
    public static final <E extends Throwable> E recoverStackTrace(@NotNull E e10, @NotNull jc.c<?> cVar) {
        return e10;
    }

    @Nullable
    public static final Object recoverAndThrow(@NotNull Throwable th, @NotNull jc.c<?> cVar) throws Throwable {
        throw th;
    }
}
