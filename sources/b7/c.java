package b7;

import com.explorestack.protobuf.adcom.Ad;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingAd;

/* JADX INFO: loaded from: classes9.dex */
class c extends b9.b {
    c(Ad ad2, HeaderBiddingAd headerBiddingAd) {
        super(ad2);
        getData().putAll(headerBiddingAd.getClientParamsMap());
        getData().putAll(headerBiddingAd.getServerParamsMap());
    }

    @Override // b9.b
    public boolean isValid() {
        return true;
    }
}
