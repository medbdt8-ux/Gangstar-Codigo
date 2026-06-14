package g6;

import android.content.Context;
import android.widget.RelativeLayout;
import com.unity3d.scar.adapter.common.Utils;
import com.unity3d.scar.adapter.common.d;
import com.unity3d.scar.adapter.common.f;
import com.unity3d.scar.adapter.common.i;
import i6.e;
import i6.g;

/* JADX INFO: loaded from: classes8.dex */
public class a extends i implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h6.a f54845e;

    /* JADX INFO: renamed from: g6.a$a, reason: collision with other inner class name */
    class RunnableC0773a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f54846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a6.d f54847b;

        /* JADX INFO: renamed from: g6.a$a$a, reason: collision with other inner class name */
        class C0774a implements a6.c {
            C0774a() {
            }

            @Override // a6.c
            public void onAdLoaded() {
                ((i) a.this).f54035b.put(RunnableC0773a.this.f54847b.getPlacementId(), RunnableC0773a.this.f54846a);
            }
        }

        RunnableC0773a(e eVar, a6.d dVar) {
            this.f54846a = eVar;
            this.f54847b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f54846a.loadAd(new C0774a());
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f54850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a6.d f54851b;

        /* JADX INFO: renamed from: g6.a$b$a, reason: collision with other inner class name */
        class C0775a implements a6.c {
            C0775a() {
            }

            @Override // a6.c
            public void onAdLoaded() {
                ((i) a.this).f54035b.put(b.this.f54851b.getPlacementId(), b.this.f54850a);
            }
        }

        b(g gVar, a6.d dVar) {
            this.f54850a = gVar;
            this.f54851b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f54850a.loadAd(new C0775a());
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i6.c f54854a;

        c(i6.c cVar) {
            this.f54854a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f54854a.loadAd(null);
        }
    }

    public a(com.unity3d.scar.adapter.common.b bVar, String str) {
        super(bVar);
        h6.a aVar = new h6.a(new z5.a(str));
        this.f54845e = aVar;
        this.f54034a = new j6.b(aVar);
    }

    @Override // com.unity3d.scar.adapter.common.i, com.unity3d.scar.adapter.common.d
    public void loadBannerAd(Context context, RelativeLayout relativeLayout, a6.d dVar, int i10, int i11, com.unity3d.scar.adapter.common.e eVar) {
        Utils.runOnUiThread(new c(new i6.c(context, relativeLayout, this.f54845e, dVar, i10, i11, this.f54037d, eVar)));
    }

    @Override // com.unity3d.scar.adapter.common.i, com.unity3d.scar.adapter.common.d
    public void loadInterstitialAd(Context context, a6.d dVar, f fVar) {
        Utils.runOnUiThread(new RunnableC0773a(new e(context, this.f54845e, dVar, this.f54037d, fVar), dVar));
    }

    @Override // com.unity3d.scar.adapter.common.i, com.unity3d.scar.adapter.common.d
    public void loadRewardedAd(Context context, a6.d dVar, com.unity3d.scar.adapter.common.g gVar) {
        Utils.runOnUiThread(new b(new g(context, this.f54845e, dVar, this.f54037d, gVar), dVar));
    }
}
