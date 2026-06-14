package com.moloco.sdk.acm.eventprocessing;

import com.google.protobuf.GeneratedMessageLite;
import com.moloco.sdk.MetricsRequest;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements com.moloco.sdk.acm.eventprocessing.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f47753a;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47754a;

        static {
            int[] iArr = new int[com.moloco.sdk.acm.db.c.values().length];
            try {
                iArr[com.moloco.sdk.acm.db.c.f47717b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.moloco.sdk.acm.db.c.f47716a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f47754a = iArr;
        }
    }

    public b(@NotNull f dataAgeChecker) {
        Intrinsics.checkNotNullParameter(dataAgeChecker, "dataAgeChecker");
        this.f47753a = dataAgeChecker;
    }

    @Override // com.moloco.sdk.acm.eventprocessing.a
    @NotNull
    public com.moloco.sdk.acm.http.i a(@NotNull List<com.moloco.sdk.acm.db.b> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.moloco.sdk.acm.db.b bVar : events) {
            if (!this.f47753a.a(bVar)) {
                int i10 = a.f47754a[bVar.h().ordinal()];
                if (i10 == 1) {
                    MetricsRequest.PostMetricsRequest.CountEvent.a aVarAddAllTags = MetricsRequest.PostMetricsRequest.CountEvent.newBuilder().setName(bVar.j()).addAllTags(bVar.k());
                    Long lG = bVar.g();
                    if (lG != null) {
                        aVarAddAllTags.setCount((int) lG.longValue());
                    }
                    GeneratedMessageLite generatedMessageLiteBuild = aVarAddAllTags.build();
                    Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild, "build(...)");
                    arrayList2.add(generatedMessageLiteBuild);
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MetricsRequest.PostMetricsRequest.TimerEvent.a aVarAddAllTags2 = MetricsRequest.PostMetricsRequest.TimerEvent.newBuilder().setName(bVar.j()).addAllTags(bVar.k());
                    Long lG2 = bVar.g();
                    if (lG2 != null) {
                        aVarAddAllTags2.setElapsedTimeMillis(lG2.longValue());
                    }
                    GeneratedMessageLite generatedMessageLiteBuild2 = aVarAddAllTags2.build();
                    Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild2, "build(...)");
                    arrayList.add(generatedMessageLiteBuild2);
                }
            }
        }
        return new com.moloco.sdk.acm.http.i(arrayList2, arrayList);
    }
}
