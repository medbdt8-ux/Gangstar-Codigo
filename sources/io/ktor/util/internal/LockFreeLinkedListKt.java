package io.ktor.util.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class LockFreeLinkedListKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f69918a = new f("CONDITION_FALSE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f69919b = new f("ALREADY_REMOVED");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f69920c = new f("LIST_EMPTY");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f69921d = new f("REMOVE_PREPARED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f69922e = new f("NO_DECISION");

    @NotNull
    public static final Object getALREADY_REMOVED() {
        return f69919b;
    }

    public static /* synthetic */ void getALREADY_REMOVED$annotations() {
    }

    @NotNull
    public static final Object getCONDITION_FALSE() {
        return f69918a;
    }

    public static /* synthetic */ void getCONDITION_FALSE$annotations() {
    }

    public static /* synthetic */ void getFAILURE$annotations() {
    }

    @NotNull
    public static final Object getLIST_EMPTY() {
        return f69920c;
    }

    public static /* synthetic */ void getLIST_EMPTY$annotations() {
    }

    public static /* synthetic */ void getSUCCESS$annotations() {
    }

    public static /* synthetic */ void getUNDECIDED$annotations() {
    }

    @NotNull
    public static final LockFreeLinkedListNode unwrap(@NotNull Object obj) {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        e eVar = obj instanceof e ? (e) obj : null;
        return (eVar == null || (lockFreeLinkedListNode = eVar.f69941a) == null) ? (LockFreeLinkedListNode) obj : lockFreeLinkedListNode;
    }
}
