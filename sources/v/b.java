package v;

import android.graphics.Bitmap;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.util.Util;
import java.util.HashMap;
import v.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u.b f82773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t.d f82774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DecodeFormat f82775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f82776d;

    public b(u.b bVar, t.d dVar, DecodeFormat decodeFormat) {
        this.f82773a = bVar;
        this.f82774b = dVar;
        this.f82775c = decodeFormat;
    }

    private static int b(d dVar) {
        return Util.getBitmapByteSize(dVar.d(), dVar.b(), dVar.a());
    }

    c a(d... dVarArr) {
        long maxSize = (this.f82773a.getMaxSize() - this.f82773a.getCurrentSize()) + this.f82774b.getMaxSize();
        int iC = 0;
        for (d dVar : dVarArr) {
            iC += dVar.c();
        }
        float f10 = maxSize / iC;
        HashMap map = new HashMap();
        for (d dVar2 : dVarArr) {
            map.put(dVar2, Integer.valueOf(Math.round(dVar2.c() * f10) / b(dVar2)));
        }
        return new c(map);
    }

    public void preFill(d.a... aVarArr) {
        a aVar = this.f82776d;
        if (aVar != null) {
            aVar.cancel();
        }
        d[] dVarArr = new d[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            d.a aVar2 = aVarArr[i10];
            if (aVar2.b() == null) {
                aVar2.setConfig(this.f82775c == DecodeFormat.PREFER_ARGB_8888 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            }
            dVarArr[i10] = aVar2.a();
        }
        a aVar3 = new a(this.f82774b, this.f82773a, a(dVarArr));
        this.f82776d = aVar3;
        Util.postOnUiThread(aVar3);
    }
}
