package io.didomi.sdk;

import androidx.core.view.MotionEventCompat;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ironsource.X1;
import io.didomi.sdk.consent.model.ConsentToken;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.user.mapper.UserAuthDeserializer;
import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d1 f65519a = new d1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Gson f65520b = new GsonBuilder().registerTypeAdapter(UserAuth.class, new UserAuthDeserializer()).registerTypeAdapter(UserAuthParams.class, new UserAuthDeserializer()).create();

    private d1() {
    }

    @NotNull
    public final ConsentToken a(@Nullable String str, @NotNull wl vendorRepository) throws Exception {
        LinkedHashSet linkedHashSet;
        UserAuth userAuth;
        kotlin.m mVar;
        LinkedHashSet linkedHashSet2;
        kotlin.m mVar2;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        if (str == null || kotlin.text.j.isBlank(str)) {
            throw new Exception("Empty JSON string provided");
        }
        JSONObject jSONObject = new JSONObject(str);
        SimpleDateFormat simpleDateFormatC = d2.f65521a.c();
        Date dateA = simpleDateFormatC.parse(jSONObject.getString("created"));
        Date dateA2 = simpleDateFormatC.parse(jSONObject.getString("updated"));
        String strOptString = jSONObject.optString("sync");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() <= 0) {
            strOptString = null;
        }
        Date date = strOptString != null ? simpleDateFormatC.parse(strOptString) : null;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("last_signed_dcs_user_auth");
        UserAuthParams userAuthParams = (jSONObjectOptJSONObject == null || (string2 = jSONObjectOptJSONObject.toString()) == null) ? null : (UserAuthParams) f65520b.fromJson(string2, UserAuthParams.class);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("last_user_auth");
        UserAuth userAuth2 = (jSONObjectOptJSONObject2 == null || (string = jSONObjectOptJSONObject2.toString()) == null) ? null : (UserAuth) f65520b.fromJson(string, UserAuth.class);
        String strOptString2 = jSONObject.optString("signed_dcs_user_id");
        Intrinsics.checkNotNull(strOptString2);
        String str2 = strOptString2.length() > 0 ? strOptString2 : null;
        String strOptString3 = jSONObject.optString("sync_user_id");
        Intrinsics.checkNotNull(strOptString3);
        String str3 = strOptString3.length() > 0 ? strOptString3 : null;
        int iOptInt = jSONObject.optInt("tcf_version", 1);
        Integer numValueOf = Integer.valueOf(iOptInt);
        if (iOptInt != 1 && iOptInt != 2) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 1;
        JSONObject jSONObject2 = jSONObject.getJSONObject("purposes");
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        int length = jSONObject2.getJSONArray("enabled").length();
        int i10 = 0;
        while (i10 < length) {
            int i11 = length;
            String string3 = jSONObject2.getJSONArray("enabled").getString(i10);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            InternalPurpose internalPurposeC = vendorRepository.c(string3);
            if (internalPurposeC != null) {
                linkedHashSet3.add(internalPurposeC);
            }
            i10++;
            length = i11;
        }
        int length2 = jSONObject2.getJSONArray(X1.f36027e).length();
        int i12 = 0;
        while (i12 < length2) {
            int i13 = length2;
            String string4 = jSONObject2.getJSONArray(X1.f36027e).getString(i12);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            InternalPurpose internalPurposeC2 = vendorRepository.c(string4);
            if (internalPurposeC2 != null) {
                linkedHashSet4.add(internalPurposeC2);
            }
            i12++;
            length2 = i13;
        }
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("purposes_li");
        if (jSONObjectOptJSONObject3 != null) {
            linkedHashSet = linkedHashSet4;
            int length3 = jSONObjectOptJSONObject3.getJSONArray("enabled").length();
            userAuth = userAuth2;
            int i14 = 0;
            while (i14 < length3) {
                int i15 = length3;
                String string5 = jSONObjectOptJSONObject3.getJSONArray("enabled").getString(i14);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                InternalPurpose internalPurposeC3 = vendorRepository.c(string5);
                if (internalPurposeC3 != null) {
                    linkedHashSet5.add(internalPurposeC3);
                }
                i14++;
                length3 = i15;
            }
            int length4 = jSONObjectOptJSONObject3.getJSONArray(X1.f36027e).length();
            int i16 = 0;
            while (i16 < length4) {
                int i17 = length4;
                String string6 = jSONObjectOptJSONObject3.getJSONArray(X1.f36027e).getString(i16);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                InternalPurpose internalPurposeC4 = vendorRepository.c(string6);
                if (internalPurposeC4 != null) {
                    linkedHashSet6.add(internalPurposeC4);
                }
                i16++;
                length4 = i17;
            }
            mVar = kotlin.m.f77947a;
        } else {
            linkedHashSet = linkedHashSet4;
            userAuth = userAuth2;
            mVar = null;
        }
        if (mVar == null) {
            Log.i$default("Didomi - purposes_li array not found in JSON!", null, 2, null);
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject(Didomi.VIEW_VENDORS);
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        int length5 = jSONObject3.getJSONArray("enabled").length();
        int i18 = 0;
        while (i18 < length5) {
            int i19 = length5;
            String string7 = jSONObject3.getJSONArray("enabled").getString(i18);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            InternalVendor internalVendorG = vendorRepository.g(string7);
            if (internalVendorG != null) {
                linkedHashSet7.add(internalVendorG);
            }
            i18++;
            length5 = i19;
        }
        int length6 = jSONObject3.getJSONArray(X1.f36027e).length();
        int i20 = 0;
        while (i20 < length6) {
            int i21 = length6;
            String string8 = jSONObject3.getJSONArray(X1.f36027e).getString(i20);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            InternalVendor internalVendorG2 = vendorRepository.g(string8);
            if (internalVendorG2 != null) {
                linkedHashSet8.add(internalVendorG2);
            }
            i20++;
            length6 = i21;
        }
        LinkedHashSet linkedHashSet9 = new LinkedHashSet();
        LinkedHashSet linkedHashSet10 = new LinkedHashSet();
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("vendors_li");
        if (jSONObjectOptJSONObject4 != null) {
            int length7 = jSONObjectOptJSONObject4.getJSONArray("enabled").length();
            linkedHashSet2 = linkedHashSet8;
            int i22 = 0;
            while (i22 < length7) {
                int i23 = length7;
                String string9 = jSONObjectOptJSONObject4.getJSONArray("enabled").getString(i22);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                InternalVendor internalVendorG3 = vendorRepository.g(string9);
                if (internalVendorG3 != null) {
                    linkedHashSet9.add(internalVendorG3);
                }
                i22++;
                length7 = i23;
            }
            int length8 = jSONObjectOptJSONObject4.getJSONArray(X1.f36027e).length();
            for (int i24 = 0; i24 < length8; i24++) {
                String string10 = jSONObjectOptJSONObject4.getJSONArray(X1.f36027e).getString(i24);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                InternalVendor internalVendorG4 = vendorRepository.g(string10);
                if (internalVendorG4 != null) {
                    linkedHashSet10.add(internalVendorG4);
                }
            }
            mVar2 = kotlin.m.f77947a;
        } else {
            linkedHashSet2 = linkedHashSet8;
            mVar2 = null;
        }
        if (mVar2 == null) {
            Log.i$default("Didomi - vendors_li array not found in JSON!", null, 2, null);
        }
        if (dateA == null) {
            dateA = d2.f65521a.a();
        }
        Date date2 = dateA;
        if (dateA2 == null) {
            dateA2 = d2.f65521a.a();
        }
        ConsentToken consentToken = new ConsentToken(date2, dateA2, date, str3, str2, userAuthParams, userAuth, iIntValue, null, null, null, null, null, null, null, null, MotionEventCompat.ACTION_POINTER_INDEX_MASK, null);
        f1.a(consentToken, linkedHashSet3, linkedHashSet, linkedHashSet5, linkedHashSet6, linkedHashSet7, linkedHashSet2, linkedHashSet9, linkedHashSet10);
        return consentToken;
    }
}
