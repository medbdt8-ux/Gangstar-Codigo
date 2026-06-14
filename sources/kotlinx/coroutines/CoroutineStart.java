package kotlinx.coroutines;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.ContinuationKt;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class CoroutineStart {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CoroutineStart f78395a = new CoroutineStart("DEFAULT", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CoroutineStart f78396b = new CoroutineStart("LAZY", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CoroutineStart f78397c = new CoroutineStart("ATOMIC", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CoroutineStart f78398e = new CoroutineStart("UNDISPATCHED", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ CoroutineStart[] f78399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ kc.a f78400g;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CoroutineStart.values().length];
            try {
                iArr[CoroutineStart.f78395a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CoroutineStart.f78397c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CoroutineStart.f78398e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CoroutineStart.f78396b.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        CoroutineStart[] coroutineStartArrD = d();
        f78399f = coroutineStartArrD;
        f78400g = EnumEntriesKt.enumEntries(coroutineStartArrD);
    }

    private CoroutineStart(String str, int i10) {
    }

    private static final /* synthetic */ CoroutineStart[] d() {
        return new CoroutineStart[]{f78395a, f78396b, f78397c, f78398e};
    }

    @NotNull
    public static kc.a getEntries() {
        return f78400g;
    }

    public static /* synthetic */ void isLazy$annotations() {
    }

    public static CoroutineStart valueOf(String str) {
        return (CoroutineStart) Enum.valueOf(CoroutineStart.class, str);
    }

    public static CoroutineStart[] values() {
        return (CoroutineStart[]) f78399f.clone();
    }

    public final <R, T> void invoke(@NotNull oc.p pVar, R r10, @NotNull jc.c<? super T> cVar) {
        int i10 = a.$EnumSwitchMapping$0[ordinal()];
        if (i10 == 1) {
            CancellableKt.startCoroutineCancellable(pVar, r10, cVar);
            return;
        }
        if (i10 == 2) {
            ContinuationKt.startCoroutine(pVar, r10, cVar);
        } else if (i10 == 3) {
            UndispatchedKt.startCoroutineUndispatched(pVar, r10, cVar);
        } else if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isLazy() {
        return this == f78396b;
    }
}
