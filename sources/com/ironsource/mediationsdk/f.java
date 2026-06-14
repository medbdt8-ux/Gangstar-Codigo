package com.ironsource.mediationsdk;

import android.content.Context;
import com.ironsource.C3511h2;
import com.ironsource.C3631o2;
import com.ironsource.R1;
import com.ironsource.mediationsdk.e;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3631o2 f38063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f38064b;

    public f(@NotNull C3631o2 settings, @NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f38063a = settings;
        this.f38064b = sessionId;
    }

    @Override // com.ironsource.mediationsdk.g
    @NotNull
    public e.a a(@NotNull Context context, @NotNull i auctionRequestParams, @NotNull R1 auctionListener) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(auctionRequestParams, "auctionRequestParams");
        Intrinsics.checkNotNullParameter(auctionListener, "auctionListener");
        JSONObject jSONObjectA = a(context, auctionRequestParams);
        String strA = this.f38063a.a(auctionRequestParams.s());
        return auctionRequestParams.s() ? new C3511h2(auctionListener, new URL(strA), jSONObjectA, auctionRequestParams.t(), this.f38063a) : new e.a(auctionListener, new URL(strA), jSONObjectA, auctionRequestParams.t(), this.f38063a);
    }

    @Override // com.ironsource.mediationsdk.g
    public boolean b() {
        return this.f38063a.g() > 0;
    }

    @Override // com.ironsource.mediationsdk.g
    public boolean a() {
        return this.f38063a.n();
    }

    private final JSONObject a(Context context, i iVar) throws JSONException {
        JSONObject jSONObjectA = d.b().a(iVar);
        Intrinsics.checkNotNullExpressionValue(jSONObjectA, "getInstance().enrichToke…low(auctionRequestParams)");
        return jSONObjectA;
    }
}
