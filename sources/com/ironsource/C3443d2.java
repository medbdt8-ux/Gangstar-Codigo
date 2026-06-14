package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3443d2 implements Sc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final V0 f36894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final com.ironsource.mediationsdk.e f36895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f36896c;

    public C3443d2(@NotNull V0 adTools, @NotNull com.ironsource.mediationsdk.e auctionHandler) {
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(auctionHandler, "auctionHandler");
        this.f36894a = adTools;
        this.f36895b = auctionHandler;
    }

    @Override // com.ironsource.Sc
    public void a(@NotNull AbstractC3814z instance, @Nullable String str, @NotNull C3603ma publisherDataHolder) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(publisherDataHolder, "publisherDataHolder");
        this.f36895b.a(instance.h(), instance.r(), instance.m(), str);
        a(publisherDataHolder, instance);
    }

    @Override // com.ironsource.Sc
    public void a(@NotNull List<? extends AbstractC3814z> waterfallInstances, @NotNull AbstractC3814z winnerInstance) {
        Intrinsics.checkNotNullParameter(waterfallInstances, "waterfallInstances");
        Intrinsics.checkNotNullParameter(winnerInstance, "winnerInstance");
        if (this.f36896c) {
            return;
        }
        this.f36896c = true;
        C3595m2 c3595m2H = winnerInstance.h();
        this.f36895b.a(c3595m2H, winnerInstance.r(), winnerInstance.m());
        ArrayList<String> arrayList = new ArrayList<>();
        ConcurrentHashMap<String, C3595m2> concurrentHashMap = new ConcurrentHashMap<>();
        for (AbstractC3814z abstractC3814z : waterfallInstances) {
            arrayList.add(abstractC3814z.p());
            concurrentHashMap.put(abstractC3814z.p(), abstractC3814z.h());
        }
        this.f36895b.a(arrayList, concurrentHashMap, winnerInstance.r(), winnerInstance.m(), c3595m2H);
    }

    private final void a(C3603ma c3603ma, AbstractC3814z abstractC3814z) {
        final W8 w82 = new W8(abstractC3814z.e());
        for (final ImpressionDataListener impressionDataListener : new HashSet(c3603ma.a())) {
            this.f36894a.e(new Runnable() { // from class: com.ironsource.ck
                @Override // java.lang.Runnable
                public final void run() {
                    C3443d2.a(this.f36881a, impressionDataListener, w82);
                }
            });
            this.f36894a.e().h().a(w82);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3443d2 this$0, ImpressionDataListener listener, W8 impressionData) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNullParameter(impressionData, "$impressionData");
        IronLog.CALLBACK.verbose(C3612n0.a(this$0.f36894a, "onImpressionSuccess " + listener.getClass().getSimpleName() + ": " + impressionData, (String) null, 2, (Object) null));
        listener.onImpressionSuccess(impressionData);
    }
}
