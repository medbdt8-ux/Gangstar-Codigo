package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.internal.b;
import kotlinx.coroutines.flow.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractSharedFlow<S extends b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b[] f78836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f78837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f78838c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m f78839e;

    protected final b a() {
        b bVarCreateSlot;
        m mVar;
        synchronized (this) {
            try {
                b[] bVarArrCreateSlotArray = this.f78836a;
                if (bVarArrCreateSlotArray == null) {
                    bVarArrCreateSlotArray = createSlotArray(2);
                    this.f78836a = bVarArrCreateSlotArray;
                } else if (this.f78837b >= bVarArrCreateSlotArray.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(bVarArrCreateSlotArray, bVarArrCreateSlotArray.length * 2);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.f78836a = (b[]) objArrCopyOf;
                    bVarArrCreateSlotArray = (b[]) objArrCopyOf;
                }
                int i10 = this.f78838c;
                do {
                    bVarCreateSlot = bVarArrCreateSlotArray[i10];
                    if (bVarCreateSlot == null) {
                        bVarCreateSlot = createSlot();
                        bVarArrCreateSlotArray[i10] = bVarCreateSlot;
                    }
                    i10++;
                    if (i10 >= bVarArrCreateSlotArray.length) {
                        i10 = 0;
                    }
                    Intrinsics.checkNotNull(bVarCreateSlot, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!bVarCreateSlot.allocateLocked(this));
                this.f78838c = i10;
                this.f78837b++;
                mVar = this.f78839e;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (mVar != null) {
            mVar.increment(1);
        }
        return bVarCreateSlot;
    }

    protected final void b(b bVar) {
        m mVar;
        int i10;
        jc.c<kotlin.m>[] cVarArrFreeLocked;
        synchronized (this) {
            try {
                int i11 = this.f78837b - 1;
                this.f78837b = i11;
                mVar = this.f78839e;
                if (i11 == 0) {
                    this.f78838c = 0;
                }
                Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                cVarArrFreeLocked = bVar.freeLocked(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (jc.c<kotlin.m> cVar : cVarArrFreeLocked) {
            if (cVar != null) {
                Result.a aVar = Result.f77513a;
                cVar.resumeWith(Result.m8231constructorimpl(kotlin.m.f77947a));
            }
        }
        if (mVar != null) {
            mVar.increment(-1);
        }
    }

    protected final int c() {
        return this.f78837b;
    }

    protected abstract b createSlot();

    protected abstract b[] createSlotArray(int i10);

    protected final b[] d() {
        return this.f78836a;
    }

    @NotNull
    public final u getSubscriptionCount() {
        m mVar;
        synchronized (this) {
            mVar = this.f78839e;
            if (mVar == null) {
                mVar = new m(this.f78837b);
                this.f78839e = mVar;
            }
        }
        return mVar;
    }
}
