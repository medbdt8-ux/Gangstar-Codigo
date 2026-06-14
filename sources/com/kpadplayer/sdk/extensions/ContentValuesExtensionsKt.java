package com.kpadplayer.sdk.extensions;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class ContentValuesExtensionsKt {
    @NotNull
    public static final String toJsonString(@NotNull ContentValues contentValues, boolean z10) throws JSONException {
        String string;
        String str;
        Intrinsics.checkNotNullParameter(contentValues, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (String str2 : contentValues.keySet()) {
            jSONObject.put(str2, contentValues.get(str2));
        }
        if (z10) {
            string = jSONObject.toString(2);
            str = "json.toString(2)";
        } else {
            string = jSONObject.toString();
            str = "json.toString()";
        }
        Intrinsics.checkNotNullExpressionValue(string, str);
        return string;
    }

    public static /* synthetic */ String toJsonString$default(ContentValues contentValues, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return toJsonString(contentValues, z10);
    }
}
