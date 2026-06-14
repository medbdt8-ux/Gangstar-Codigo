package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ug {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f39610c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3612n0 f39611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Sc f39612b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final ug a(@NotNull V0 adTools, @NotNull AbstractC3747v0 adUnitData, @NotNull Sc outcomeReporter, @NotNull pg waterfallInstances, @NotNull F adInstanceLoadStrategy) {
            Intrinsics.checkNotNullParameter(adTools, "adTools");
            Intrinsics.checkNotNullParameter(adUnitData, "adUnitData");
            Intrinsics.checkNotNullParameter(outcomeReporter, "outcomeReporter");
            Intrinsics.checkNotNullParameter(waterfallInstances, "waterfallInstances");
            Intrinsics.checkNotNullParameter(adInstanceLoadStrategy, "adInstanceLoadStrategy");
            return adUnitData.q() ? new C3524hf(adTools, outcomeReporter, waterfallInstances, adInstanceLoadStrategy) : new L4(adTools, outcomeReporter, waterfallInstances);
        }

        private a() {
        }
    }

    public ug(@NotNull C3612n0 adTools, @NotNull Sc outcomeReporter) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(outcomeReporter, "outcomeReporter");
        this.f39611a = adTools;
        this.f39612b = outcomeReporter;
    }

    private final void b(AbstractC3814z abstractC3814z, List<? extends AbstractC3814z> list) {
        for (AbstractC3814z abstractC3814z2 : list) {
            if (abstractC3814z2 == abstractC3814z) {
                abstractC3814z.a(true);
                return;
            }
            abstractC3814z2.a(false);
            IronLog.INTERNAL.verbose(C3612n0.a(this.f39611a, abstractC3814z2.q() + " - not ready to show", (String) null, 2, (Object) null));
        }
    }

    public abstract void a();

    public abstract void a(@NotNull AbstractC3814z abstractC3814z);

    public final void a(@NotNull AbstractC3814z instanceToShow, @NotNull List<? extends AbstractC3814z> orderedInstances) {
        Intrinsics.checkNotNullParameter(instanceToShow, "instanceToShow");
        Intrinsics.checkNotNullParameter(orderedInstances, "orderedInstances");
        b(instanceToShow, orderedInstances);
        c(instanceToShow);
    }

    public abstract void b(@NotNull AbstractC3814z abstractC3814z);

    public abstract void c(@NotNull AbstractC3814z abstractC3814z);

    public final void a(@NotNull AbstractC3814z instance, @Nullable String str, @NotNull C3603ma publisherDataHolder) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(publisherDataHolder, "publisherDataHolder");
        this.f39612b.a(instance, str, publisherDataHolder);
    }
}
