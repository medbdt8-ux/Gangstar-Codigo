package com.fyber.inneractive.sdk.flow.storepromo.loader;

import com.fyber.inneractive.sdk.util.r;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f15840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f15841b;

    public e(f fVar, d dVar) {
        this.f15841b = fVar;
        this.f15840a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.inneractive.sdk.flow.storepromo.model.c cVar;
        f fVar = this.f15841b;
        if (fVar.f15847f == null || (cVar = fVar.f15843b) == null) {
            return;
        }
        d dVar = this.f15840a;
        StringBuilder sb2 = new StringBuilder("\n<script>\n");
        ArrayList<com.fyber.inneractive.sdk.flow.storepromo.model.a> arrayList = cVar.f15890a;
        StringBuilder sb3 = new StringBuilder();
        int i10 = 0;
        int i11 = 0;
        for (com.fyber.inneractive.sdk.flow.storepromo.model.a aVar : arrayList) {
            int i12 = h.f15857a[aVar.f15887a.ordinal()];
            if (i12 == 1) {
                i10++;
                String str = i.f15858a;
                String str2 = String.format("app_screen_%d", Integer.valueOf(i10));
                sb3.append("var " + str2 + "_el = document.createElement('img');\n" + str2 + "_el.id = '" + str2 + "';\ndocument.getElementById('carousel').appendChild(" + str2 + "_el);\n");
                sb3.append(String.format(i.f15858a, Integer.valueOf(i10), aVar.f15888b));
                sb3.append(String.format(i.f15859b, Integer.valueOf(i10), Integer.valueOf(i10)));
            } else if (i12 == 2) {
                i11++;
                String str3 = i.f15858a;
                String str4 = String.format("app_video_url_%d", Integer.valueOf(i11));
                sb3.append("var " + str4 + "_el = document.createElement('video');\n" + str4 + "_el.id = '" + str4 + "';\ndocument.getElementById('carousel').appendChild(" + str4 + "_el);\n");
                sb3.append(String.format(i.f15860c, Integer.valueOf(i11), aVar.f15888b));
                sb3.append(String.format(i.f15861d, Integer.valueOf(i11), Integer.valueOf(i11)));
            } else if (i12 == 3) {
                sb3.append(String.format(i.f15862e, aVar.f15888b));
                sb3.append(i.f15863f);
            } else if (i12 == 4) {
                sb3.append(String.format(i.f15874q, aVar.f15888b));
                sb3.append(i.f15875r);
            }
        }
        sb2.append(sb3.toString());
        sb2.append(String.format(i.f15864g, cVar.f15891b.replace("`", "\\`")) + i.f15865h + String.format(i.f15866i, cVar.f15895f.replace("`", "\\`")) + i.f15867j + String.format(i.f15868k, cVar.f15896g.f15900b.replace("`", "\\`")) + i.f15869l + String.format(i.f15872o, cVar.f15896g.f15899a.replace("`", "\\`")) + i.f15873p + String.format(i.f15870m, cVar.f15896g.f15901c.replace("`", "\\`")) + i.f15871n);
        StringBuilder sb4 = new StringBuilder();
        boolean z10 = Boolean.parseBoolean(cVar.f15893d);
        boolean z11 = Boolean.parseBoolean(cVar.f15894e);
        sb4.append(i.a(z10, "in_app_purchases"));
        sb4.append(i.a(z11, "app_contains_ads"));
        sb4.append(i.a(z11 && z10, "app_subtitle_separator"));
        sb2.append(sb4.toString());
        sb2.append("</script>");
        String str5 = cVar.f15892c + sb2.toString();
        dVar.getClass();
        r.f18828b.post(new c(dVar, str5));
    }
}
