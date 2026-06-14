package e6;

import android.content.Context;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;

/* JADX INFO: loaded from: classes8.dex */
public class c extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RelativeLayout f54480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f54481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AdView f54483j;

    public c(Context context, RelativeLayout relativeLayout, d6.a aVar, a6.d dVar, int i10, int i11, com.unity3d.scar.adapter.common.b bVar, com.unity3d.scar.adapter.common.e eVar) {
        super(context, dVar, aVar, bVar);
        this.f54480g = relativeLayout;
        this.f54481h = i10;
        this.f54482i = i11;
        this.f54483j = new AdView(this.f54474b);
        this.f54477e = new d(eVar, this);
    }

    @Override // e6.a
    protected void a(AdRequest adRequest, a6.c cVar) {
        AdView adView;
        RelativeLayout relativeLayout = this.f54480g;
        if (relativeLayout == null || (adView = this.f54483j) == null) {
            return;
        }
        relativeLayout.addView(adView);
        this.f54483j.setAdSize(new AdSize(this.f54481h, this.f54482i));
        this.f54483j.setAdUnitId(this.f54475c.getAdUnitId());
        this.f54483j.setAdListener(((d) this.f54477e).getAdListener());
        this.f54483j.loadAd(adRequest);
    }

    public void removeAdView() {
        AdView adView;
        RelativeLayout relativeLayout = this.f54480g;
        if (relativeLayout == null || (adView = this.f54483j) == null) {
            return;
        }
        relativeLayout.removeView(adView);
    }
}
