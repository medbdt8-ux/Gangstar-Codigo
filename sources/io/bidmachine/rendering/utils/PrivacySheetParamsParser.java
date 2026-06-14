package io.bidmachine.rendering.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.util.UtilsKt;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class PrivacySheetParamsParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PrivacySheetParamsParser f64708a = new PrivacySheetParamsParser();

    private PrivacySheetParamsParser() {
    }

    private final PrivacySheetParams.ActionType a(String str) {
        for (PrivacySheetParams.ActionType actionType : PrivacySheetParams.ActionType.values()) {
            if (j.equals(actionType.name(), str, true)) {
                return actionType;
            }
        }
        return null;
    }

    private final Bitmap b(String str) {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            byte[] bytes = str.getBytes(c.f78271b);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrDecodeBase64$default = UtilsKt.decodeBase64$default(bytes, 0, 1, (Object) null);
            objM8231constructorimpl = Result.m8231constructorimpl(bArrDecodeBase64$default == null ? null : BitmapFactory.decodeByteArray(bArrDecodeBase64$default, 0, bArrDecodeBase64$default.length));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
    }

    @Nullable
    public static final PrivacySheetParams parseJson(@NotNull String json) {
        Object objM8231constructorimpl;
        Intrinsics.checkNotNullParameter(json, "json");
        PrivacySheetParamsParser privacySheetParamsParser = f64708a;
        try {
            Result.a aVar = Result.f77513a;
            JSONObject jSONObject = new JSONObject(json);
            String title = jSONObject.optString("title");
            String subtitle = jSONObject.optString("subtitle");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("actions");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            } else {
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "rootObject.optJSONArray(\"actions\") ?: JSONArray()");
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                String strOptString = jSONObject2.optString("type");
                Intrinsics.checkNotNullExpressionValue(strOptString, "actionObject.optString(\"type\")");
                PrivacySheetParams.ActionType actionTypeA = privacySheetParamsParser.a(strOptString);
                if (actionTypeA != null) {
                    String actionTitle = jSONObject2.optString("title");
                    String data = jSONObject2.optString("data");
                    String it = jSONObject2.optString("icon");
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    if (j.isBlank(it)) {
                        it = null;
                    }
                    Bitmap bitmapB = it != null ? privacySheetParamsParser.b(it) : null;
                    Intrinsics.checkNotNullExpressionValue(actionTitle, "actionTitle");
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    arrayList.add(new PrivacySheetParams.Action(actionTypeA, actionTitle, data, bitmapB));
                }
            }
            Intrinsics.checkNotNullExpressionValue(title, "title");
            Intrinsics.checkNotNullExpressionValue(subtitle, "subtitle");
            objM8231constructorimpl = Result.m8231constructorimpl(new PrivacySheetParams(title, subtitle, arrayList));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        return (PrivacySheetParams) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
    }
}
