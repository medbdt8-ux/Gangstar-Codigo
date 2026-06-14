package e6;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.unity3d.scar.adapter.common.GMAAdsError;

/* JADX INFO: loaded from: classes8.dex */
public class g extends a implements a6.b {
    public g(Context context, d6.a aVar, a6.d dVar, com.unity3d.scar.adapter.common.b bVar, com.unity3d.scar.adapter.common.g gVar) {
        super(context, dVar, aVar, bVar);
        this.f54477e = new h(gVar, this);
    }

    @Override // e6.a
    protected void a(AdRequest adRequest, a6.c cVar) {
        RewardedAd.load(this.f54474b, this.f54475c.getAdUnitId(), adRequest, ((h) this.f54477e).getAdLoadListener());
    }

    @Override // a6.b
    public void show(Activity activity) {
        Object obj = this.f54473a;
        if (obj != null) {
            ((RewardedAd) obj).show(activity, ((h) this.f54477e).getOnUserEarnedRewardListener());
        } else {
            this.f54478f.handleError(GMAAdsError.AdNotLoadedError(this.f54475c));
        }
    }
}
