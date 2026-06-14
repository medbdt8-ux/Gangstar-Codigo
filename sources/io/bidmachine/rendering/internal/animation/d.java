package io.bidmachine.rendering.internal.animation;

import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.util.Tag;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f63592a = new d();

    private d() {
    }

    public static final c a(AdPhaseParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return f63592a.b(new Tag("AdPhaseAnimator"), params.getAnimationParams(), new m(params));
    }

    private final c b(Tag tag, Map map, h hVar) {
        return new c(tag, new k(map), hVar);
    }

    public static final c a(AdElementParams params, boolean z10) {
        Intrinsics.checkNotNullParameter(params, "params");
        return f63592a.b(new Tag("AdElementAnimator (" + params.getName() + ')'), params.getAnimationParams(), new l(params, z10));
    }
}
