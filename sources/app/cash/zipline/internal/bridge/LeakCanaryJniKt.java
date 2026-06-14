package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class LeakCanaryJniKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f4737a = Collections.synchronizedSet(new LinkedHashSet());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ReferenceQueue f4738b = new ReferenceQueue();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(Endpoint endpoint, h0 h0Var) {
        return Intrinsics.areEqual(h0Var.getEndpoint(), endpoint);
    }

    public static final void detectLeaks() {
        while (true) {
            Reference referencePoll = f4738b.poll();
            if (referencePoll == null) {
                return;
            } else {
                ((h0) referencePoll).afterGc();
            }
        }
    }

    public static final void stopTrackingLeaks(@NotNull final Endpoint endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Set allReferencesSet = f4737a;
        Intrinsics.checkNotNullExpressionValue(allReferencesSet, "allReferencesSet");
        kotlin.collections.b0.removeAll(allReferencesSet, new oc.l() { // from class: app.cash.zipline.internal.bridge.l
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LeakCanaryJniKt.b(endpoint, (h0) obj));
            }
        });
    }

    public static final void trackLeaks(@NotNull Endpoint endpoint, @NotNull String serviceName, @NotNull OutboundCallHandler callHandler, @NotNull ZiplineService service) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(callHandler, "callHandler");
        Intrinsics.checkNotNullParameter(service, "service");
        Set allReferencesSet = f4737a;
        Intrinsics.checkNotNullExpressionValue(allReferencesSet, "allReferencesSet");
        allReferencesSet.add(new h0(endpoint, serviceName, callHandler, service));
    }
}
