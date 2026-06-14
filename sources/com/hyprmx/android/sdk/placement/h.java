package com.hyprmx.android.sdk.placement;

import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements c, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f32128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f32129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f32130c;

    public h(com.hyprmx.android.sdk.core.js.a jsEngine) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        this.f32128a = jsEngine;
        this.f32129b = CoroutineScopeKt.MainScope();
        this.f32130c = new LinkedHashSet();
        ((com.hyprmx.android.sdk.core.js.c) jsEngine).a("HYPRPlacementListener", this);
    }

    public final p a(String placementName) {
        Object next;
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Iterator it = this.f32130c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(placementName, ((p) next).f32140c)) {
                break;
            }
        }
        p pVar = (p) next;
        if (pVar != null) {
            return pVar;
        }
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        p pVar2 = new p(new q(), PlacementType.INVALID, placementName, CoroutineScopeKt.MainScope());
        LinkedHashSet linkedHashSet = this.f32130c;
        Intrinsics.checkNotNull(linkedHashSet, "null cannot be cast to non-null type kotlin.collections.MutableSet<com.hyprmx.android.sdk.placement.PlacementImpl>");
        Set setAsMutableSet = TypeIntrinsics.asMutableSet(linkedHashSet);
        Intrinsics.checkNotNull(pVar2, "null cannot be cast to non-null type com.hyprmx.android.sdk.placement.PlacementImpl");
        setAsMutableSet.add(pVar2);
        return pVar2;
    }

    @Override // com.hyprmx.android.sdk.placement.c
    @RetainMethodSignature
    public void adImpression(@NotNull String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new d(placementName, this, null), 3, null);
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f32129b.getCoroutineContext();
    }

    @Override // com.hyprmx.android.sdk.placement.c
    @RetainMethodSignature
    public void onAdCleared(@NotNull String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new f(placementName, this, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.placement.c
    @RetainMethodSignature
    public void onAdExpired(@NotNull String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new g(placementName, this, null), 3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x007c, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "name");
        r2.add(new com.hyprmx.android.sdk.placement.p(r14, r9, r4, kotlinx.coroutines.CoroutineScopeKt.MainScope()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.m a(java.lang.String r13, com.hyprmx.android.sdk.placement.i r14) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.placement.h.a(java.lang.String, com.hyprmx.android.sdk.placement.i):kotlin.m");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r6, jc.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.hyprmx.android.sdk.placement.e
            if (r0 == 0) goto L13
            r0 = r7
            com.hyprmx.android.sdk.placement.e r0 = (com.hyprmx.android.sdk.placement.e) r0
            int r1 = r0.f32123c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32123c = r1
            goto L18
        L13:
            com.hyprmx.android.sdk.placement.e r0 = new com.hyprmx.android.sdk.placement.e
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f32121a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f32123c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5a
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            com.hyprmx.android.sdk.core.js.a r7 = r5.f32128a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "['"
            r2.<init>(r4)
            r2.append(r6)
            java.lang.String r6 = "']"
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r0.f32123c = r3
            com.hyprmx.android.sdk.core.js.c r7 = (com.hyprmx.android.sdk.core.js.c) r7
            com.hyprmx.android.sdk.core.f r7 = r7.f31706c
            java.lang.String r2 = "loadAd"
            java.lang.String r4 = "HYPRPlacementController"
            java.lang.Object r7 = r7.a(r2, r4, r6, r0)
            if (r7 != r1) goto L5a
            return r1
        L5a:
            boolean r6 = r7 instanceof java.lang.Boolean
            if (r6 == 0) goto L61
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            goto L62
        L61:
            r7 = 0
        L62:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.placement.h.a(java.lang.String, jc.c):java.lang.Object");
    }
}
