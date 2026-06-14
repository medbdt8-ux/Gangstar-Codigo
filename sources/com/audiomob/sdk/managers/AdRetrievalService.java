package com.audiomob.sdk.managers;

import android.content.Context;
import com.audiomob.sdk.data.models.Moment;
import com.audiomob.sdk.services.AdRequestCoordinator;
import com.audiomob.sdk.services.IAdStorageService;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdRetrievalService {

    @NotNull
    private final AdRequestCoordinator adRequestCoordinator;

    @NotNull
    private final IAdStorageService adStorageService;

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdRetrievalService$retrieveAd$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.AdRetrievalService", f = "AdRetrievalService.kt", i = {}, l = {26}, m = "retrieveAd", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdRetrievalService.this.retrieveAd(null, false, null, null, this);
        }
    }

    public AdRetrievalService(@NotNull IAdStorageService adStorageService, @NotNull AdRequestCoordinator adRequestCoordinator) {
        Intrinsics.checkNotNullParameter(adStorageService, "adStorageService");
        Intrinsics.checkNotNullParameter(adRequestCoordinator, "adRequestCoordinator");
        this.adStorageService = adStorageService;
        this.adRequestCoordinator = adRequestCoordinator;
    }

    public static /* synthetic */ Object retrieveAd$default(AdRetrievalService adRetrievalService, Context context, boolean z10, String str, Moment moment, jc.c cVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            moment = null;
        }
        return adRetrievalService.retrieveAd(context, z10, str, moment, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object retrieveAd(@org.jetbrains.annotations.NotNull android.content.Context r9, boolean r10, @org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.Nullable com.audiomob.sdk.data.models.Moment r12, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.Pair<? extends com.audiomob.sdk.data.enums.AdRequestResult, ? extends java.util.List<com.audiomob.sdk.data.models.InternalAudioAd>>> r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.audiomob.sdk.managers.AdRetrievalService.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r13
            com.audiomob.sdk.managers.AdRetrievalService$retrieveAd$1 r0 = (com.audiomob.sdk.managers.AdRetrievalService.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.audiomob.sdk.managers.AdRetrievalService$retrieveAd$1 r0 = new com.audiomob.sdk.managers.AdRetrievalService$retrieveAd$1
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5f
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            kotlin.ResultKt.throwOnFailure(r13)
            com.audiomob.sdk.services.IAdStorageService r13 = r8.adStorageService
            java.util.List r13 = r13.getCachedAdSequence(r11)
            if (r13 == 0) goto L4f
            r1 = r13
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L4f
            kotlin.Pair r9 = new kotlin.Pair
            com.audiomob.sdk.data.enums.AdRequestResult r10 = com.audiomob.sdk.data.enums.AdRequestResult.FINISHED
            r9.<init>(r10, r13)
            return r9
        L4f:
            com.audiomob.sdk.services.AdRequestCoordinator r1 = r8.adRequestCoordinator
            r7.label = r2
            r4 = 0
            r2 = r9
            r3 = r10
            r5 = r11
            r6 = r12
            java.lang.Object r13 = r1.requestAd(r2, r3, r4, r5, r6, r7)
            if (r13 != r0) goto L5f
            return r0
        L5f:
            kotlin.Pair r13 = (kotlin.Pair) r13
            java.lang.Object r9 = r13.component1()
            com.audiomob.sdk.data.enums.AdRequestResult r9 = (com.audiomob.sdk.data.enums.AdRequestResult) r9
            java.lang.Object r10 = r13.component2()
            java.util.List r10 = (java.util.List) r10
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r9, r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.audiomob.sdk.managers.AdRetrievalService.retrieveAd(android.content.Context, boolean, java.lang.String, com.audiomob.sdk.data.models.Moment, jc.c):java.lang.Object");
    }
}
