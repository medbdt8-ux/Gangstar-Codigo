package io.ktor.util.pipeline;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.l;
import oc.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class PhaseContent<TSubject, Call> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f69963e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List f69964f = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f69965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f69966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f69967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f69968d;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final List<Object> getSharedArrayList() {
            return PhaseContent.f69964f;
        }

        private a() {
        }
    }

    public PhaseContent(@NotNull c phase, @NotNull d relation, @NotNull List<q> interceptors) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(relation, "relation");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.f69965a = phase;
        this.f69966b = relation;
        this.f69967c = interceptors;
        this.f69968d = true;
    }

    private final List a() {
        return b0.toMutableList((Collection) this.f69967c);
    }

    private final void b() {
        this.f69967c = a();
        this.f69968d = false;
    }

    public final void addInterceptor(@NotNull q interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (this.f69968d) {
            b();
        }
        this.f69967c.add(interceptor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addTo(@NotNull List<q> destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        List list = this.f69967c;
        if (destination instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) destination;
            arrayList.ensureCapacity(arrayList.size() + list.size());
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            destination.add(list.get(i10));
        }
    }

    @NotNull
    public final c getPhase() {
        return this.f69965a;
    }

    @NotNull
    public final d getRelation() {
        return this.f69966b;
    }

    public final boolean getShared() {
        return this.f69968d;
    }

    public final int getSize() {
        return this.f69967c.size();
    }

    public final boolean isEmpty() {
        return this.f69967c.isEmpty();
    }

    public final void setShared(boolean z10) {
        this.f69968d = z10;
    }

    @NotNull
    public final List<q> sharedInterceptors() {
        this.f69968d = true;
        return this.f69967c;
    }

    @NotNull
    public String toString() {
        return "Phase `" + this.f69965a.getName() + "`, " + getSize() + " handlers";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PhaseContent(@NotNull c phase, @NotNull d relation) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(relation, "relation");
        List list = f69964f;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<@[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<io.ktor.util.pipeline.PipelineContext<TSubject of io.ktor.util.pipeline.PhaseContent, Call of io.ktor.util.pipeline.PhaseContent>, TSubject of io.ktor.util.pipeline.PhaseContent, kotlin.Unit>>");
        this(phase, relation, TypeIntrinsics.asMutableList(list));
        if (!list.isEmpty()) {
            throw new IllegalStateException("The shared empty array list has been modified");
        }
    }

    public final void addTo(@NotNull PhaseContent<TSubject, Call> destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (isEmpty()) {
            return;
        }
        if (destination.isEmpty()) {
            destination.f69967c = sharedInterceptors();
            destination.f69968d = true;
        } else {
            if (destination.f69968d) {
                destination.b();
            }
            addTo(destination.f69967c);
        }
    }
}
