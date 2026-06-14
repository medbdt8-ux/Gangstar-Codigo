package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m f51615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.s f51616b;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastTrackerImpl$track$1", f = "VastTracker.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f51617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f51618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f51619c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f51620d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f51621e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Object f51622f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Object f51623g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Object f51624h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f51625i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ List<String> f51626j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f51627k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ a.AbstractC0733a.f f51628l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final /* synthetic */ m f51629m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final /* synthetic */ List<a.AbstractC0733a.c> f51630n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x f51631o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final /* synthetic */ Integer f51632p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final /* synthetic */ String f51633q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<String> list, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar, a.AbstractC0733a.f fVar, m mVar, List<a.AbstractC0733a.c> list2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x xVar, Integer num, String str, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f51626j = list;
            this.f51627k = aVar;
            this.f51628l = fVar;
            this.f51629m = mVar;
            this.f51630n = list2;
            this.f51631o = xVar;
            this.f51632p = num;
            this.f51633q = str;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new a(this.f51626j, this.f51627k, this.f51628l, this.f51629m, this.f51630n, this.f51631o, this.f51632p, this.f51633q, cVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x00b8, code lost:
        
            r6 = r6;
            r7 = r7;
            r4 = r4;
         */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00d4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0098 -> B:18:0x00a2). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 215
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public m(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m persistentHttpRequest) {
        Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
        this.f51615a = persistentHttpRequest;
        this.f51616b = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getDefault());
    }

    public final void b(List<String> list, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x xVar, Integer num, String str, List<a.AbstractC0733a.c> list2, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar, a.AbstractC0733a.f fVar) {
        if (list.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.f51616b, null, null, new a(list, aVar, fVar, this, list2, xVar, num, str, null), 3, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l
    public void a(@NotNull List<String> urls, @Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x xVar, @Nullable Integer num, @Nullable String str, @NotNull List<a.AbstractC0733a.c> renderedButtons, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @NotNull a.AbstractC0733a.f lastClickPosition) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(renderedButtons, "renderedButtons");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(lastClickPosition, "lastClickPosition");
        b(urls, xVar, num, str, renderedButtons, customUserEventBuilderService, lastClickPosition);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.l
    public void a(@NotNull List<String> urls, @Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x xVar, @Nullable Integer num, @Nullable String str) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        b(urls, xVar, num, str, b0.emptyList(), null, null);
    }

    public final Object a(String str, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar, a.AbstractC0733a.f fVar, long j10, List<a.AbstractC0733a.c> list, jc.c<? super String> cVar) {
        return aVar.a(j10, new a.AbstractC0733a.d(fVar, null, null, list, 6, null), str, cVar);
    }
}
