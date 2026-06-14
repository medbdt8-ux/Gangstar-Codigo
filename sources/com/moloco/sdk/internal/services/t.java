package com.moloco.sdk.internal.services;

import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f49450c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f49451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f49452b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.services.ClickthroughServiceImpl", f = "ClickthroughService.kt", i = {0, 0}, l = {TokenParametersOuterClass$TokenParameters.APPSETID_FIELD_NUMBER, 77}, m = "runClickThrough", n = {"this", "clickthroughEvent"}, s = {"L$0", "L$1"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f49455c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f49457e;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f49455c = obj;
            this.f49457e |= Integer.MIN_VALUE;
            return t.this.a(null, null, null, null, this);
        }
    }

    public t(@NotNull l0 externalLinkHandler, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService) {
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        this.f49451a = externalLinkHandler;
        this.f49452b = customUserEventBuilderService;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.moloco.sdk.internal.services.s
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r19, @org.jetbrains.annotations.NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a r20, @org.jetbrains.annotations.NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0 r21, @org.jetbrains.annotations.Nullable kotlinx.coroutines.flow.l r22, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r23) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.t.a(java.lang.String, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0, kotlinx.coroutines.flow.l, jc.c):java.lang.Object");
    }

    @Override // com.moloco.sdk.internal.services.s
    @Nullable
    public Object a(@NotNull String str, @Nullable kotlinx.coroutines.flow.l lVar, @NotNull jc.c<? super kotlin.m> cVar) {
        l0 l0Var = this.f49451a;
        if (str == null) {
            str = "";
        }
        if (l0Var.a(str) && lVar != null) {
            kotlin.m mVar = kotlin.m.f77947a;
            Object objEmit = lVar.emit(mVar, cVar);
            return objEmit == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objEmit : mVar;
        }
        return kotlin.m.f77947a;
    }
}
