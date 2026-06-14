package com.gameloft.android.ANMP.GloftGGHM.iab;

import com.gameloft.android.ANMP.GloftGGHM.iab.d;
import com.gameloft.android.ANMP.GloftGGHM.iab.utils.SUtils;

/* JADX INFO: loaded from: classes5.dex */
public class f implements d.a {
    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.d.a
    public void receivedBroadcast() {
        GMPUtils gMPUtils = GMPUtils.getInstance();
        GMPHelper gMPHelper = GMPHelper.getInstance();
        gMPHelper.setTransactionBeingHandled(true);
        gMPUtils.launchQueryPurchases(SUtils.getActivity(), gMPHelper.f19746k);
    }
}
