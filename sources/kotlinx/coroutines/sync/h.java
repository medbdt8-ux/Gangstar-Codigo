package kotlinx.coroutines.sync;

import com.google.common.util.concurrent.a1;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class h extends t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f79138f;

    public h(long j10, @Nullable h hVar, int i10) {
        super(j10, hVar, i10);
        this.f79138f = new AtomicReferenceArray(SemaphoreKt.f79129f);
    }

    public final boolean cas(int i10, @Nullable Object obj, @Nullable Object obj2) {
        return a1.a(getAcquirers(), i10, obj, obj2);
    }

    @Nullable
    public final Object get(int i10) {
        return getAcquirers().get(i10);
    }

    public final /* synthetic */ AtomicReferenceArray getAcquirers() {
        return this.f79138f;
    }

    @Nullable
    public final Object getAndSet(int i10, @Nullable Object obj) {
        return getAcquirers().getAndSet(i10, obj);
    }

    @Override // kotlinx.coroutines.internal.t
    public int getNumberOfSlots() {
        return SemaphoreKt.f79129f;
    }

    @Override // kotlinx.coroutines.internal.t
    public void onCancellation(int i10, @Nullable Throwable th, @NotNull CoroutineContext coroutineContext) {
        getAcquirers().set(i10, SemaphoreKt.f79128e);
        onSlotCleaned();
    }

    public final void set(int i10, @Nullable Object obj) {
        getAcquirers().set(i10, obj);
    }

    @NotNull
    public String toString() {
        return "SemaphoreSegment[id=" + this.f78991c + ", hashCode=" + hashCode() + ']';
    }
}
