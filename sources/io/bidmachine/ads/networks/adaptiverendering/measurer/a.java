package io.bidmachine.ads.networks.adaptiverendering.measurer;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.appodeal.adsession.VerificationScriptResource;
import io.bidmachine.core.Logger;
import io.bidmachine.measurer.OMSDKSettings;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.measurer.VideoMeasurer;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import u9.b;

/* JADX INFO: loaded from: classes9.dex */
public class a implements b {
    static void a(List list, String str, String str2, String str3) {
        try {
            URL url = new URL(str);
            list.add((TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithParameters(str2, url, str3));
        } catch (Throwable th) {
            Logger.w(th);
        }
    }

    static Float b(Map map) {
        if (TextUtils.isEmpty((String) map.get("skip_offset"))) {
            return null;
        }
        try {
            return Float.valueOf(Long.parseLong(r4) / 1000.0f);
        } catch (Throwable unused) {
            return null;
        }
    }

    static List c(Map map) {
        String str = (String) map.get("verifications");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    a(arrayList, jSONObjectOptJSONObject.optString("java_script_resource_url"), jSONObjectOptJSONObject.optString("vendor"), jSONObjectOptJSONObject.optString("verification_parameters"));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // u9.b
    @Nullable
    public HtmlMeasurer createHtmlMeasurer(@NonNull Context context, @NonNull String str, @Nullable Map<String, String> map) {
        if (str.equalsIgnoreCase("om") && OMSDKSettings.isInitialized()) {
            return new OMHtmlMeasurer();
        }
        return null;
    }

    @Override // u9.b
    @Nullable
    public VideoMeasurer createVideoMeasurer(@NonNull Context context, @NonNull String str, @Nullable Map<String, String> map) {
        List listC;
        if (!str.equalsIgnoreCase("om") || !OMSDKSettings.isInitialized() || map == null || map.isEmpty() || (listC = c(map)) == null || listC.isEmpty()) {
            return null;
        }
        return new OMVideoMeasurer(listC, b(map));
    }
}
