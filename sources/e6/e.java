package e6;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.unity3d.scar.adapter.common.GMAAdsError;

/* JADX INFO: loaded from: classes8.dex */
public class e extends a implements a6.b {
    public e(Context context, d6.a aVar, a6.d dVar, com.unity3d.scar.adapter.common.b bVar, com.unity3d.scar.adapter.common.f fVar) {
        super(context, dVar, aVar, bVar);
        this.f54477e = new f(fVar, this);
    }

    @Override // e6.a
    protected void a(AdRequest adRequest, a6.c cVar) {
        InterstitialAd.load(this.f54474b, this.f54475c.getAdUnitId(), adRequest, ((f) this.f54477e).getAdLoadListener());
    }

    @Override // a6.b
    public void show(Activity activity) {
        Object obj = this.f54473a;
        if (obj != null) {
            ((InterstitialAd) obj).show(activity);
        } else {
            this.f54478f.handleError(GMAAdsError.AdNotLoadedError(this.f54475c));
        }
    }
}
