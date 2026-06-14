package io.bidmachine.rendering.internal.animation;

import io.bidmachine.rendering.model.AnimationEventType;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    static /* synthetic */ void a(b bVar, io.bidmachine.rendering.internal.f fVar, AnimationEventType animationEventType, boolean z10, Runnable runnable, Runnable runnable2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepareAndAnimate");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        bVar.a(fVar, animationEventType, z10, (i10 & 8) != 0 ? null : runnable, (i10 & 16) != 0 ? null : runnable2);
    }

    void a();

    void a(io.bidmachine.rendering.internal.f fVar);

    void a(io.bidmachine.rendering.internal.f fVar, AnimationEventType animationEventType, boolean z10, Runnable runnable, Runnable runnable2);

    void a(io.bidmachine.rendering.internal.f fVar, boolean z10, AnimationEventType animationEventType);

    void a(io.bidmachine.rendering.internal.k kVar);

    void a(io.bidmachine.rendering.internal.k kVar, AnimationEventType animationEventType);

    void a(io.bidmachine.rendering.internal.k kVar, AnimationEventType animationEventType, boolean z10, Runnable runnable, Runnable runnable2);

    boolean a(int i10);

    void b(io.bidmachine.rendering.internal.f fVar, AnimationEventType animationEventType, boolean z10, Runnable runnable, Runnable runnable2);
}
