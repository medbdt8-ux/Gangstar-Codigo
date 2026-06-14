package com.ironsource;

import com.ironsource.environment.ContextProvider;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.d9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3450d9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3450d9 f36952a = new C3450d9();

    private C3450d9() {
    }

    @NotNull
    public static final JSONObject a() throws JSONException {
        new U9().b(ContextProvider.getInstance().getApplicationContext());
        String string = new C3433c9().a().toString();
        Intrinsics.checkNotNullExpressionValue(string, "InitProvider().getInitData().toString()");
        Ge.c(string);
        JSONObject encodedJsonInitResponse = new JSONObject().put("data", K9.e(C3598m5.b().c(), string));
        Intrinsics.checkNotNullExpressionValue(encodedJsonInitResponse, "encodedJsonInitResponse");
        return encodedJsonInitResponse;
    }
}
