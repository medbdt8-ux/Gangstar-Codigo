package com.hyprmx.android.sdk.initialization;

import android.content.Context;
import android.text.TextUtils;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f31917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f31918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f31920d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, String str, String str2, String str3, jc.c cVar) {
        super(2, cVar);
        this.f31917a = dVar;
        this.f31918b = str;
        this.f31919c = str2;
        this.f31920d = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new a(this.f31917a, this.f31918b, this.f31919c, this.f31920d, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        g gVar = this.f31917a.f31930e;
        com.hyprmx.android.sdk.om.a aVar = null;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initializationDelegator");
            gVar = null;
        }
        String omSdkUrl = this.f31918b;
        String omPartnerName = this.f31919c;
        String omApiVersion = this.f31920d;
        com.hyprmx.android.sdk.core.x xVar = (com.hyprmx.android.sdk.core.x) gVar;
        xVar.getClass();
        Intrinsics.checkNotNullParameter(omSdkUrl, "omSdkUrl");
        Intrinsics.checkNotNullParameter(omPartnerName, "omPartnerName");
        Intrinsics.checkNotNullParameter(omApiVersion, "omApiVersion");
        Context appContext = xVar.f31753a.q();
        com.hyprmx.android.sdk.network.f networkController = xVar.f31753a.c();
        kotlinx.coroutines.s coroutineScope = xVar.f31753a.n();
        CoroutineDispatcher ioDispatcher = Dispatchers.getIO();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(omPartnerName, "omPartnerName");
        Intrinsics.checkNotNullParameter(omApiVersion, "omApiVersion");
        Intrinsics.checkNotNullParameter(networkController, "networkController");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        try {
            com.iab.omid.library.jungroup.a.a(appContext);
            try {
            } catch (IllegalArgumentException e10) {
                HyprMXLog.e("Error creating Open Measurement Partner with error: " + e10.getLocalizedMessage());
            }
        } catch (IllegalArgumentException e11) {
            HyprMXLog.e("Open Measurement SDK failed to activate with exception: " + e11.getLocalizedMessage());
            HyprMXLog.e("Open Measurement SDK failed to activate");
        }
        if (TextUtils.isEmpty(omPartnerName)) {
            throw new IllegalArgumentException("Name is null or empty");
        }
        if (TextUtils.isEmpty(omApiVersion)) {
            throw new IllegalArgumentException("Version is null or empty");
        }
        com.iab.omid.library.jungroup.adsession.k omPartner = new com.iab.omid.library.jungroup.adsession.k(omPartnerName, omApiVersion);
        Intrinsics.checkNotNullExpressionValue(omPartner, "omPartner");
        aVar = new com.hyprmx.android.sdk.om.a(omPartner, networkController, coroutineScope, ioDispatcher);
        xVar.f31753a.a(aVar);
        return kotlin.m.f77947a;
    }
}
