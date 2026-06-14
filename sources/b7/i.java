package b7;

import android.text.TextUtils;
import com.explorestack.protobuf.adcom.Ad;

/* JADX INFO: loaded from: classes9.dex */
abstract class i extends b9.b {
    i(Ad ad2) {
        super(ad2);
        getData().put("creativeId", ad2.getId());
    }

    void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getData().put("creativeAdm", str);
    }

    @Override // b9.b
    public boolean isValid() {
        Object obj = getData().get("creativeAdm");
        return (obj instanceof CharSequence) && !TextUtils.isEmpty((CharSequence) obj);
    }
}
