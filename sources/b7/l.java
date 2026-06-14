package b7;

import com.explorestack.protobuf.adcom.Ad;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.LabelData;
import io.bidmachine.PrivacySheetData;
import io.bidmachine.TrackEventType;
import io.bidmachine.util.Utils;

/* JADX INFO: loaded from: classes9.dex */
final class l extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c7.b f4931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c7.a f4932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c7.c f4933f;

    l(Ad ad2) {
        super(ad2);
        c7.b bVar = new c7.b();
        this.f4931d = bVar;
        c7.a aVar = new c7.a(bVar);
        this.f4932e = aVar;
        this.f4933f = new c7.c(aVar);
        Ad.Display.Native r62 = ad2.getDisplay().getNative();
        Ad.Display.Native.LinkAsset link = r62.getLink();
        if (link != null && link != Ad.Display.Native.LinkAsset.getDefaultInstance()) {
            getData().put(com.vungle.ads.internal.b.CLICK_URL, link.getUrl());
            for (int i10 = 0; i10 < link.getTrkrCount(); i10++) {
                a(TrackEventType.Click, link.getTrkr(i10));
            }
        }
        for (Ad.Display.Native.Asset asset : r62.getAssetList()) {
            int id2 = asset.getId();
            if (id2 == 4) {
                Ad.Display.Native.Asset.VideoAsset defaultInstance = Ad.Display.Native.Asset.VideoAsset.getDefaultInstance();
                if (!asset.getVideo().getCurl().equals(defaultInstance.getCurl())) {
                    getData().put("videoUrl", asset.getVideo().getCurl());
                }
                if (!asset.getVideo().getAdm().equals(defaultInstance.getAdm())) {
                    getData().put("videoAdm", asset.getVideo().getAdm());
                }
            } else if (id2 == 7) {
                try {
                    getData().put(CampaignEx.JSON_KEY_STAR, Float.valueOf(asset.getData().getValue()));
                } catch (NumberFormatException unused) {
                }
            } else if (id2 == 8) {
                getData().put("cta", asset.getData().getValue());
            } else if (id2 == 101) {
                Utils.ifNotNull(this.f4932e.map(asset.getLabel()), new io.bidmachine.util.f() { // from class: b7.j
                    @Override // io.bidmachine.util.f
                    public final void execute(Object obj) {
                        this.f4929a.h((LabelData) obj);
                    }
                });
            } else if (id2 == 102) {
                Utils.ifNotNull(this.f4933f.map(asset), new io.bidmachine.util.f() { // from class: b7.k
                    @Override // io.bidmachine.util.f
                    public final void execute(Object obj) {
                        this.f4930a.i((PrivacySheetData) obj);
                    }
                });
            } else if (id2 == 123) {
                getData().put("title", asset.getTitle().getText());
            } else if (id2 == 124) {
                getData().put("iconUrl", asset.getImage().getUrl());
            } else if (id2 == 127) {
                getData().put("description", asset.getData().getValue());
            } else if (id2 == 128) {
                getData().put("imageUrl", asset.getImage().getUrl());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(LabelData labelData) {
        getData().put("adLabel", labelData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(PrivacySheetData privacySheetData) {
        getData().put("privacySheet", privacySheetData);
    }

    @Override // b7.i, b9.b
    public boolean isValid() {
        return true;
    }
}
