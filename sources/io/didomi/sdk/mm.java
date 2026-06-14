package io.didomi.sdk;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.ironsource.D5;
import io.didomi.sdk.consent.model.ConsentToken;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class mm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final mm f66649a = new mm();

    private mm() {
    }

    public static /* synthetic */ String a(mm mmVar, ConsentToken consentToken, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = true;
        }
        return mmVar.a(consentToken, str, str2, str3, z10);
    }

    @NotNull
    public final String b(@NotNull ConsentToken consentToken, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(consentToken, "consentToken");
        SimpleDateFormat simpleDateFormatC = d2.f65521a.c();
        JsonArray jsonArrayA = a(f1.o(consentToken));
        JsonArray jsonArrayA2 = a(f1.g(consentToken));
        JsonArray jsonArrayA3 = a(f1.k(consentToken));
        JsonArray jsonArrayA4 = a(f1.c(consentToken));
        JsonArray jsonArrayA5 = a(f1.q(consentToken));
        JsonArray jsonArrayA6 = a(f1.i(consentToken));
        JsonArray jsonArrayA7 = a(f1.m(consentToken));
        JsonArray jsonArrayA8 = a(f1.e(consentToken));
        String str3 = simpleDateFormatC.format(consentToken.getCreated());
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String str4 = simpleDateFormatC.format(consentToken.getUpdated());
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        try {
            String json = new Gson().toJson(new wc(jsonArrayA, jsonArrayA2, jsonArrayA3, jsonArrayA4, jsonArrayA5, jsonArrayA6, jsonArrayA7, jsonArrayA8, str2, str3, str4, str));
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    public final String a(@NotNull ConsentToken consentToken, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10) {
        Intrinsics.checkNotNullParameter(consentToken, "consentToken");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("window.didomiOnReady = window.didomiOnReady || [];");
        sb2.append("window.didomiOnReady.push(function (Didomi) {");
        if (z10) {
            sb2.append("Didomi.notice.hide();");
        }
        sb2.append("Didomi.setUserStatus(");
        sb2.append(f66649a.b(consentToken, str, str2));
        sb2.append(");");
        if (str3 != null && (!kotlin.text.j.isBlank(str3))) {
            sb2.append(str3);
        }
        sb2.append("});");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final String a(@NotNull ConsentToken consentToken, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(consentToken, "consentToken");
        String strB = b(consentToken, str, str2);
        try {
            return "didomiConfig.user.externalConsent.value=" + URLEncoder.encode(strB, D5.N);
        } catch (UnsupportedEncodingException e10) {
            Log.e("Unable to URL-encode consent", e10);
            return "didomiConfig.user.externalConsent.value=" + strB;
        }
    }

    @NotNull
    public final JsonArray a(@NotNull Set<String> strings) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        JsonArray jsonArray = new JsonArray();
        for (String str : strings) {
            if (new Regex("^[0-9]{1,5}$").matches(str)) {
                try {
                    jsonArray.add(Integer.valueOf(Integer.parseInt(str)));
                } catch (NumberFormatException e10) {
                    Log.e("Invalid vendor id: " + str, e10);
                    jsonArray.add(str);
                }
            }
            jsonArray.add(str);
        }
        return jsonArray;
    }
}
