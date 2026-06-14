package io.odeeo.internal.l1;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface m {

    public static final class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final kotlinx.coroutines.flow.m f73098a;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // io.odeeo.internal.l1.m
        @NotNull
        public kotlinx.coroutines.flow.u getState() {
            return this.f73098a;
        }

        @Override // io.odeeo.internal.l1.m
        public void updateState(@NotNull io.odeeo.internal.q1.a newState) {
            Object value;
            Intrinsics.checkNotNullParameter(newState, "newState");
            kotlinx.coroutines.flow.m mVar = this.f73098a;
            do {
                value = mVar.getValue();
            } while (!mVar.compareAndSet(value, newState));
        }

        public a(@NotNull io.odeeo.internal.q1.a initialState) {
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            this.f73098a = StateFlowKt.MutableStateFlow(initialState);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ a(io.odeeo.internal.q1.a aVar, int i10, kotlin.jvm.internal.l lVar) {
            if ((i10 & 1) != 0) {
                aVar = new io.odeeo.internal.q1.a(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }
            this(aVar);
        }
    }

    @NotNull
    kotlinx.coroutines.flow.u getState();

    void updateState(@NotNull io.odeeo.internal.q1.a aVar);
}
