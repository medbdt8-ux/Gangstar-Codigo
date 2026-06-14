package com.hyprmx.android.sdk.presentation;

import android.content.Context;
import android.content.Intent;
import com.hyprmx.android.sdk.activity.HyprMXOfferViewerActivity;
import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import com.hyprmx.android.sdk.api.data.v;
import com.hyprmx.android.sdk.fullscreen.j0;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.m0;
import com.hyprmx.android.sdk.utility.t;
import com.hyprmx.android.sdk.utility.t0;
import com.hyprmx.android.sdk.utility.u0;
import com.hyprmx.android.sdk.utility.v0;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements n, m, a, kotlinx.coroutines.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.b f32199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.hyprmx.android.sdk.analytics.a f32200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f32201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f32202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f32203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.s f32204f;

    public j(com.hyprmx.android.sdk.core.b applicationModule, com.hyprmx.android.sdk.analytics.a clientErrorController, Context context, com.hyprmx.android.sdk.core.js.a jsEngine, o presentationDelegator, kotlinx.coroutines.s scope) {
        Intrinsics.checkNotNullParameter(applicationModule, "applicationModule");
        Intrinsics.checkNotNullParameter(clientErrorController, "clientErrorController");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(presentationDelegator, "presentationDelegator");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f32199a = applicationModule;
        this.f32200b = clientErrorController;
        this.f32201c = context;
        this.f32202d = jsEngine;
        this.f32203e = presentationDelegator;
        this.f32204f = CoroutineScopeKt.plus(scope, new CoroutineName("DefaultPresentationController"));
        ((com.hyprmx.android.sdk.core.js.c) jsEngine).a("HYPRPresentationListener", this);
    }

    public final kotlin.m a(boolean z10) {
        com.hyprmx.android.sdk.activity.a.f31351a = null;
        com.hyprmx.android.sdk.activity.a.f31352b = null;
        com.hyprmx.android.sdk.activity.a.f31353c = null;
        ((com.hyprmx.android.sdk.core.js.c) this.f32202d).a("HYPRPresentationController.adDismissed(" + z10 + ");");
        return kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.presentation.m
    @RetainMethodSignature
    public void adCanceled(@NotNull String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new b(this, placementName, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.presentation.m
    @RetainMethodSignature
    public void adDisplayError(@NotNull String placementName, @NotNull String errorMsg) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new c(this, errorMsg, placementName, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.presentation.m
    @RetainMethodSignature
    public void adFinished(@NotNull String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new d(this, placementName, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.presentation.m
    @RetainMethodSignature
    public void adRewarded(@NotNull String placementName, @NotNull String rewardText, int i10) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(rewardText, "rewardText");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new e(this, placementName, rewardText, i10, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.presentation.m
    @RetainMethodSignature
    public void adStarted(@NotNull String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new f(this, placementName, null), 3, null);
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f32204f.getCoroutineContext();
    }

    @Override // com.hyprmx.android.sdk.presentation.m
    public final void onDisplayAd(String viewModelIdentifier, String viewType, String jsonString) {
        v0 t0Var;
        v0 u0Var;
        Object hVar;
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelId");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(jsonString, "offerJson");
        com.hyprmx.android.sdk.analytics.a clientErrorController = this.f32200b;
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(clientErrorController, "clientErrorController");
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            String type = jSONObject.getString("type");
            String key = jSONObject.optString("allowed_orientation", "");
            Intrinsics.checkNotNullExpressionValue(key, "json.optString(FIELD_ALLOWED_ORIENTATION, \"\")");
            Intrinsics.checkNotNullParameter(key, "key");
            com.hyprmx.android.sdk.api.data.k kVar = com.hyprmx.android.sdk.api.data.k.PORTRAIT;
            if (!Intrinsics.areEqual(key, "portrait")) {
                kVar = com.hyprmx.android.sdk.api.data.k.LANDSCAPE;
                if (!Intrinsics.areEqual(key, "landscape")) {
                    kVar = com.hyprmx.android.sdk.api.data.k.ANY;
                }
            }
            String strA = m0.a(jSONObject, "user_agent");
            Intrinsics.checkNotNullExpressionValue(type, "type");
            com.hyprmx.android.sdk.api.data.g gVar = new com.hyprmx.android.sdk.api.data.g(type, kVar, strA);
            if (Intrinsics.areEqual(type, "web_traffic")) {
                com.hyprmx.android.sdk.header.b bVarA = com.hyprmx.android.sdk.header.a.a(jSONObject.optJSONObject("web_traffic_header"));
                com.hyprmx.android.sdk.footer.b bVar = com.hyprmx.android.sdk.footer.b.f31780g;
                com.hyprmx.android.sdk.footer.b bVarA2 = com.hyprmx.android.sdk.footer.a.a(jSONObject.optJSONObject("footer"));
                if (bVarA2.f31786f) {
                    bVarA2.f31782b = bVarA.f31897a;
                }
                hVar = new v(gVar, bVarA, bVarA2);
            } else {
                hVar = gVar;
                if (Intrinsics.areEqual(type, CampaignEx.JSON_KEY_MRAID)) {
                    hVar = new com.hyprmx.android.sdk.api.data.h(gVar);
                }
            }
            u0Var = new u0(hVar);
        } catch (RuntimeException e10) {
            HyprMXLog.e("Exception was thrown parsing Ad: ", e10);
            t tVar = t.HYPRErrorTypeJSONParsingFailure;
            String message = e10.getMessage();
            Intrinsics.checkNotNull(message);
            clientErrorController.a(tVar, message, 2);
            t0Var = new t0("Runtime exception thrown while parsing ad", 0, e10);
            u0Var = t0Var;
        } catch (JSONException e11) {
            HyprMXLog.e("Exception was thrown parsing Ad: ", e11);
            t tVar2 = t.HYPRErrorTypeJSONParsingFailure;
            String message2 = e11.getMessage();
            Intrinsics.checkNotNull(message2);
            clientErrorController.a(tVar2, message2, 2);
            t0Var = new t0("JSON Exception thrown while parsing ad", 0, e11);
            u0Var = t0Var;
        }
        if (!(u0Var instanceof u0)) {
            if (u0Var instanceof t0) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new i(this, null), 3, null);
                return;
            }
            return;
        }
        Intent intent = new Intent(this.f32201c, (Class<?>) HyprMXOfferViewerActivity.class);
        intent.setFlags(268435456);
        com.hyprmx.android.sdk.core.js.a jsEngine = this.f32202d;
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        l lVar = new l(jsEngine, viewModelIdentifier, null);
        com.hyprmx.android.sdk.core.b bVar2 = this.f32199a;
        com.hyprmx.android.sdk.activity.a.f31351a = bVar2.a(bVar2, (com.hyprmx.android.sdk.api.data.a) ((u0) u0Var).f32289a, this, lVar, new j0(lVar));
        this.f32201c.startActivity(intent);
    }

    @Override // com.hyprmx.android.sdk.presentation.m
    @RetainMethodSignature
    public void showNoAd(@NotNull String uiComponentsString) {
        Intrinsics.checkNotNullParameter(uiComponentsString, "uiComponentsString");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new g(this, uiComponentsString, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.presentation.m
    @RetainMethodSignature
    public void showRequiredInfo(@NotNull String requiredInfoString, @NotNull String uiComponentsString) {
        Intrinsics.checkNotNullParameter(requiredInfoString, "requiredInfoString");
        Intrinsics.checkNotNullParameter(uiComponentsString, "uiComponentsString");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new h(this, requiredInfoString, uiComponentsString, null), 3, null);
    }
}
