package kotlinx.coroutines.internal;

import com.google.common.util.concurrent.a1;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ConcurrentLinkedListKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u f78916a = new u("CLOSED");

    @NotNull
    public static final <N extends ConcurrentLinkedListNode<N>> N close(@NotNull N n10) {
        while (true) {
            Object objC = n10.c();
            if (objC == f78916a) {
                return n10;
            }
            ConcurrentLinkedListNode concurrentLinkedListNode = (ConcurrentLinkedListNode) objC;
            if (concurrentLinkedListNode != null) {
                n10 = (N) concurrentLinkedListNode;
            } else if (n10.markAsClosed()) {
                return n10;
            }
        }
    }

    public static final /* synthetic */ <S extends t> Object findSegmentAndMoveForward$atomicfu$ATOMIC_ARRAY$Any(AtomicReferenceArray atomicReferenceArray, int i10, long j10, S s10, oc.p pVar) {
        Object objFindSegmentInternal;
        loop0: while (true) {
            objFindSegmentInternal = findSegmentInternal(s10, j10, pVar);
            if (!SegmentOrClosed.m8869isClosedimpl(objFindSegmentInternal)) {
                t tVarM8867getSegmentimpl = SegmentOrClosed.m8867getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    t tVar = (t) atomicReferenceArray.get(i10);
                    if (tVar.f78991c >= tVarM8867getSegmentimpl.f78991c) {
                        break loop0;
                    }
                    if (!tVarM8867getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (a1.a(atomicReferenceArray, i10, tVar, tVarM8867getSegmentimpl)) {
                        if (tVar.decPointers$kotlinx_coroutines_core()) {
                            tVar.remove();
                        }
                    } else if (tVarM8867getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        tVarM8867getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        return objFindSegmentInternal;
    }

    public static final /* synthetic */ <S extends t> Object findSegmentAndMoveForward$atomicfu$ATOMIC_FIELD_UPDATER$Any(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, long j10, S s10, oc.p pVar) {
        Object objFindSegmentInternal;
        loop0: while (true) {
            objFindSegmentInternal = findSegmentInternal(s10, j10, pVar);
            if (!SegmentOrClosed.m8869isClosedimpl(objFindSegmentInternal)) {
                t tVarM8867getSegmentimpl = SegmentOrClosed.m8867getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    t tVar = (t) atomicReferenceFieldUpdater.get(obj);
                    if (tVar.f78991c >= tVarM8867getSegmentimpl.f78991c) {
                        break loop0;
                    }
                    if (!tVarM8867getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, obj, tVar, tVarM8867getSegmentimpl)) {
                        if (tVar.decPointers$kotlinx_coroutines_core()) {
                            tVar.remove();
                        }
                    } else if (tVarM8867getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        tVarM8867getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        return objFindSegmentInternal;
    }

    public static final /* synthetic */ <S extends t> Object findSegmentAndMoveForward$atomicfu$BOXED_ATOMIC$Any(AtomicReference atomicReference, long j10, S s10, oc.p pVar) {
        Object objFindSegmentInternal;
        loop0: while (true) {
            objFindSegmentInternal = findSegmentInternal(s10, j10, pVar);
            if (!SegmentOrClosed.m8869isClosedimpl(objFindSegmentInternal)) {
                t tVarM8867getSegmentimpl = SegmentOrClosed.m8867getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    t tVar = (t) atomicReference.get();
                    if (tVar.f78991c >= tVarM8867getSegmentimpl.f78991c) {
                        break loop0;
                    }
                    if (!tVarM8867getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (androidx.compose.animation.core.a.a(atomicReference, tVar, tVarM8867getSegmentimpl)) {
                        if (tVar.decPointers$kotlinx_coroutines_core()) {
                            tVar.remove();
                        }
                    } else if (tVarM8867getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        tVarM8867getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        return objFindSegmentInternal;
    }

    @NotNull
    public static final <S extends t> Object findSegmentInternal(@NotNull S s10, long j10, @NotNull oc.p pVar) {
        while (true) {
            if (s10.f78991c >= j10 && !s10.isRemoved()) {
                return SegmentOrClosed.m8864constructorimpl(s10);
            }
            Object objC = s10.c();
            if (objC == f78916a) {
                return SegmentOrClosed.m8864constructorimpl(f78916a);
            }
            t tVar = (t) ((ConcurrentLinkedListNode) objC);
            if (tVar == null) {
                tVar = (t) pVar.invoke(Long.valueOf(s10.f78991c + 1), s10);
                if (s10.trySetNext(tVar)) {
                    if (s10.isRemoved()) {
                        s10.remove();
                    }
                }
            }
            s10 = (S) tVar;
        }
    }

    public static final /* synthetic */ <S extends t> boolean moveForward$atomicfu$ATOMIC_ARRAY$Any(AtomicReferenceArray atomicReferenceArray, int i10, S s10) {
        while (true) {
            t tVar = (t) atomicReferenceArray.get(i10);
            if (tVar.f78991c >= s10.f78991c) {
                return true;
            }
            if (!s10.tryIncPointers$kotlinx_coroutines_core()) {
                return false;
            }
            if (a1.a(atomicReferenceArray, i10, tVar, s10)) {
                if (tVar.decPointers$kotlinx_coroutines_core()) {
                    tVar.remove();
                }
                return true;
            }
            if (s10.decPointers$kotlinx_coroutines_core()) {
                s10.remove();
            }
        }
    }

    public static final /* synthetic */ <S extends t> boolean moveForward$atomicfu$ATOMIC_FIELD_UPDATER$Any(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, S s10) {
        while (true) {
            t tVar = (t) atomicReferenceFieldUpdater.get(obj);
            if (tVar.f78991c >= s10.f78991c) {
                return true;
            }
            if (!s10.tryIncPointers$kotlinx_coroutines_core()) {
                return false;
            }
            if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, obj, tVar, s10)) {
                if (tVar.decPointers$kotlinx_coroutines_core()) {
                    tVar.remove();
                }
                return true;
            }
            if (s10.decPointers$kotlinx_coroutines_core()) {
                s10.remove();
            }
        }
    }

    public static final /* synthetic */ <S extends t> boolean moveForward$atomicfu$BOXED_ATOMIC$Any(AtomicReference atomicReference, S s10) {
        while (true) {
            t tVar = (t) atomicReference.get();
            if (tVar.f78991c >= s10.f78991c) {
                return true;
            }
            if (!s10.tryIncPointers$kotlinx_coroutines_core()) {
                return false;
            }
            if (androidx.compose.animation.core.a.a(atomicReference, tVar, s10)) {
                if (tVar.decPointers$kotlinx_coroutines_core()) {
                    tVar.remove();
                }
                return true;
            }
            if (s10.decPointers$kotlinx_coroutines_core()) {
                s10.remove();
            }
        }
    }
}
