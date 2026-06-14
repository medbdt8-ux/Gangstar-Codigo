package s1;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.marketplace.fairbid.bridge.MarketplaceBridge;
import java.util.Map;
import org.json.JSONObject;
import r1.k;
import r1.m;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends MarketplaceBridge {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fyber.marketplace.fairbid.impl.g f82390c = new com.fyber.marketplace.fairbid.impl.g(new com.fyber.inneractive.sdk.serverapi.c(r.a()));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82391d = false;

    @Override // com.fyber.marketplace.fairbid.bridge.MarketplaceBridge
    public final r1.b getAuctionParameters(String str) {
        com.fyber.marketplace.fairbid.impl.g gVar = this.f82390c;
        gVar.f19074d = str;
        return gVar;
    }

    @Override // com.fyber.marketplace.fairbid.bridge.MarketplaceBridge
    public final boolean isMuted() {
        return this.f82391d;
    }

    @Override // com.fyber.marketplace.fairbid.bridge.MarketplaceBridge
    public final void loadBannerAd(String str, JSONObject jSONObject, Map map, r1.e eVar) {
        IAlog.a("Request Banner with spotId = %s", str);
        com.fyber.marketplace.fairbid.impl.c cVar = new com.fyber.marketplace.fairbid.impl.c(str, jSONObject, map, this.f82391d, eVar, this.f82390c);
        com.fyber.inneractive.sdk.dv.j wrapperQueryInfo = this.f82390c.getWrapperQueryInfo(str);
        if (wrapperQueryInfo != null) {
            cVar.setQueryInfo(wrapperQueryInfo);
        }
        IAConfigManager.addListener(new g(this, cVar, eVar));
        IAConfigManager.a();
    }

    @Override // com.fyber.marketplace.fairbid.bridge.MarketplaceBridge
    public final void loadInterstitialAd(String str, JSONObject jSONObject, Map map, r1.j jVar) {
        IAlog.a("Request Interstitial with spotId = %s", str);
        IAConfigManager.addListener(new g(this, new i(str, jSONObject, map, this.f82391d, jVar, this.f82390c), jVar));
        IAConfigManager.a();
    }

    @Override // com.fyber.marketplace.fairbid.bridge.MarketplaceBridge
    public final void loadRewardedAd(String str, JSONObject jSONObject, Map map, m mVar) {
        IAlog.a("Request Interstitial with spotId = %s", str);
        IAConfigManager.addListener(new g(this, new j(str, jSONObject, map, this.f82391d, mVar, this.f82390c), mVar));
        IAConfigManager.a();
    }

    @Override // com.fyber.marketplace.fairbid.bridge.MarketplaceBridge
    public final String requestUserAgent(k kVar) {
        com.fyber.inneractive.sdk.util.r.f18827a.execute(new f(kVar));
        return IAConfigManager.O.f15254y.a();
    }

    @Override // com.fyber.marketplace.fairbid.bridge.MarketplaceBridge
    public final void setMuted(boolean z10) {
        this.f82391d = z10;
    }

    @Override // com.fyber.marketplace.fairbid.bridge.MarketplaceBridge
    public final r1.b getAuctionParameters() {
        com.fyber.marketplace.fairbid.impl.g gVar = this.f82390c;
        gVar.f19074d = "";
        return gVar;
    }
}
