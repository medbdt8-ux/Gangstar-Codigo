package s1;

import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener;
import java.util.Map;
import org.json.JSONObject;
import r1.l;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends com.fyber.marketplace.fairbid.impl.d implements l, InneractiveFullScreenAdRewardedListener {
    public j(String str, JSONObject jSONObject, Map<String, String> map, boolean z10, r1.a aVar, r1.b bVar) {
        super(str, jSONObject, map, z10, aVar, bVar);
        this.f19043g.setRewardedListener(this);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener
    public void onAdRewarded(InneractiveAdSpot inneractiveAdSpot) {
    }
}
