package i6;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.unity3d.scar.adapter.common.GMAAdsError;

/* JADX INFO: loaded from: classes8.dex */
public class g extends a implements a6.b {
    public g(Context context, h6.a aVar, a6.d dVar, com.unity3d.scar.adapter.common.b bVar, com.unity3d.scar.adapter.common.g gVar) {
        super(context, dVar, aVar, bVar);
        this.f55280e = new h(gVar, this);
    }

    @Override // i6.a
    protected void a(AdRequest adRequest, a6.c cVar) {
        RewardedAd.load(this.f55277b, this.f55278c.getAdUnitId(), adRequest, ((h) this.f55280e).getAdLoadListener());
    }

    @Override // a6.b
    public void show(Activity activity) {
        Object obj = this.f55276a;
        if (obj != null) {
            ((RewardedAd) obj).show(activity, ((h) this.f55280e).getOnUserEarnedRewardListener());
        } else {
            this.f55281f.handleError(GMAAdsError.AdNotLoadedError(this.f55278c));
        }
    }
}
