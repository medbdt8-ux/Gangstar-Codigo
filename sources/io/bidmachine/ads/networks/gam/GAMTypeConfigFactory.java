package io.bidmachine.ads.networks.gam;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.singular.sdk.internal.Constants;
import io.bidmachine.AdsFormat;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class GAMTypeConfigFactory {
    @Nullable
    public static r create(@NonNull JSONObject jSONObject) {
        try {
            AdsFormat adsFormatByRemoteName = AdsFormat.byRemoteName(jSONObject.getString("format"));
            if (adsFormatByRemoteName == null) {
                return null;
            }
            String string = jSONObject.getString(Constants.ADMON_AD_UNIT_ID);
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray("units");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                arrayList.add(t.c(string, jSONArray.getJSONObject(i10)));
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new r(adsFormatByRemoteName, arrayList, jSONObject.optInt("cache_size", 2));
        } catch (Throwable unused) {
            return null;
        }
    }
}
