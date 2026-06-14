package io.bidmachine;

import androidx.annotation.NonNull;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.openrtb.Response;
import io.bidmachine.core.Logger;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
abstract class z4 {

    interface a {
        void onFail(@NonNull BMError bMError);

        void onSuccess(@NonNull Object obj);
    }

    static void a(AdRequestParameters adRequestParameters, NetworkAdUnitManager networkAdUnitManager, Response response, a aVar) {
        if (response == null || response.getSeatbidCount() == 0) {
            aVar.onFail(BMError.notFound("Response"));
            return;
        }
        Response.Seatbid seatbid = response.getSeatbid(0);
        if (seatbid == null || seatbid.getBidCount() == 0) {
            aVar.onFail(BMError.notFound("Seatbid"));
            return;
        }
        Response.Seatbid.Bid bid = seatbid.getBid(0);
        if (bid == null) {
            aVar.onFail(BMError.notFound("Bid"));
            return;
        }
        Any media = bid.getMedia();
        if (media == null) {
            aVar.onFail(BMError.notFound("Media"));
            return;
        }
        if (!media.is(Ad.class)) {
            aVar.onFail(BMError.incorrectContent("Media not valid"));
            return;
        }
        try {
            Ad ad2 = (Ad) media.unpack(Ad.class);
            if (ad2 == null) {
                aVar.onFail(BMError.notFound("Ad"));
                return;
            }
            NetworkAdapter networkAdapterFindNetworkAdapter = adRequestParameters.getAdsType().findNetworkAdapter(ad2);
            if (networkAdapterFindNetworkAdapter == null) {
                aVar.onFail(BMError.notFound("NetworkAdapter"));
            } else {
                aVar.onSuccess(new t(adRequestParameters, networkAdUnitManager, response, seatbid, bid, ad2, networkAdapterFindNetworkAdapter));
            }
        } catch (Throwable th) {
            Logger.w(th);
            aVar.onFail(BMError.throwable("Failed to process response", th));
        }
    }
}
