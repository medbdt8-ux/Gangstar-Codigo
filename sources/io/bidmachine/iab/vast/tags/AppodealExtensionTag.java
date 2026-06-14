package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fyber.inneractive.sdk.external.NativeAdContent;
import f7.b;
import io.bidmachine.iab.utils.IabElementStyle;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class AppodealExtensionTag extends ExtensionTag implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final IabElementStyle f57006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final IabElementStyle f57007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final IabElementStyle f57008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final IabElementStyle f57009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final IabElementStyle f57010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final IabElementStyle f57011i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IabElementStyle f57012j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final IabElementStyle f57013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PostBannerTag f57014l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Integer f57015m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Integer f57016n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CompanionTag f57017o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Boolean f57018p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Float f57019q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f57020r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f57021s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f57022t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f57023u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Integer f57024v;

    AppodealExtensionTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        this.f57006d = new IabElementStyle();
        this.f57007e = new IabElementStyle();
        this.f57008f = new IabElementStyle();
        this.f57009g = new IabElementStyle();
        this.f57010h = new IabElementStyle();
        this.f57011i = new IabElementStyle();
        this.f57012j = new IabElementStyle();
        this.f57013k = new IabElementStyle();
        this.f57014l = new PostBannerTag();
        this.f57020r = false;
        this.f57021s = false;
        this.f57022t = false;
        this.f57023u = false;
        xmlPullParser.require(2, null, "Extension");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.f(name, "Video")) {
                    VastXmlTag.e(xmlPullParser, this.f57006d);
                } else if (VastXmlTag.f(name, "LoadingView")) {
                    VastXmlTag.e(xmlPullParser, this.f57012j);
                } else if (VastXmlTag.f(name, "Countdown")) {
                    VastXmlTag.e(xmlPullParser, this.f57013k);
                } else if (VastXmlTag.f(name, "Progress")) {
                    VastXmlTag.e(xmlPullParser, this.f57010h);
                } else if (VastXmlTag.f(name, "ClosableView")) {
                    VastXmlTag.e(xmlPullParser, this.f57009g);
                } else if (VastXmlTag.f(name, "Mute")) {
                    VastXmlTag.e(xmlPullParser, this.f57008f);
                } else if (VastXmlTag.f(name, NativeAdContent.ViewTag.CTA)) {
                    VastXmlTag.e(xmlPullParser, this.f57007e);
                } else if (VastXmlTag.f(name, "RepeatView")) {
                    VastXmlTag.e(xmlPullParser, this.f57011i);
                } else if (VastXmlTag.f(name, "Postbanner")) {
                    this.f57014l.parse(xmlPullParser);
                } else if (VastXmlTag.f(name, "Autorotate")) {
                    this.f57018p = Boolean.valueOf(VastXmlTag.h(xmlPullParser));
                } else if (VastXmlTag.f(name, "R1")) {
                    this.f57022t = VastXmlTag.h(xmlPullParser);
                } else if (VastXmlTag.f(name, "R2")) {
                    this.f57023u = VastXmlTag.h(xmlPullParser);
                } else if (VastXmlTag.f(name, "ForceOrientation")) {
                    this.f57024v = VastXmlTag.o(VastXmlTag.j(xmlPullParser));
                } else if (VastXmlTag.f(name, "CtaText")) {
                    this.f57007e.setContent(VastXmlTag.j(xmlPullParser));
                } else if (VastXmlTag.f(name, "ShowCta")) {
                    this.f57007e.setVisible(Boolean.valueOf(VastXmlTag.h(xmlPullParser)));
                } else if (VastXmlTag.f(name, "ShowMute")) {
                    this.f57008f.setVisible(Boolean.valueOf(VastXmlTag.h(xmlPullParser)));
                } else if (VastXmlTag.f(name, "ShowCompanion")) {
                    this.f57014l.setVisible(VastXmlTag.h(xmlPullParser));
                } else if (VastXmlTag.f(name, "CompanionCloseTime")) {
                    int iN = VastXmlTag.n(VastXmlTag.j(xmlPullParser));
                    if (iN > -1) {
                        this.f57014l.setCloseTimeSec(iN);
                    }
                } else if (VastXmlTag.f(name, "Muted")) {
                    this.f57020r = VastXmlTag.h(xmlPullParser);
                } else if (VastXmlTag.f(name, "VideoClickable")) {
                    this.f57021s = VastXmlTag.h(xmlPullParser);
                } else if (VastXmlTag.f(name, "CtaXPosition")) {
                    this.f57007e.setHorizontalPosition(VastXmlTag.p(VastXmlTag.j(xmlPullParser)));
                } else if (VastXmlTag.f(name, "CtaYPosition")) {
                    this.f57007e.setVerticalPosition(VastXmlTag.q(VastXmlTag.j(xmlPullParser)));
                } else if (VastXmlTag.f(name, "CloseXPosition")) {
                    this.f57009g.setHorizontalPosition(VastXmlTag.p(VastXmlTag.j(xmlPullParser)));
                } else if (VastXmlTag.f(name, "CloseYPosition")) {
                    this.f57009g.setVerticalPosition(VastXmlTag.q(VastXmlTag.j(xmlPullParser)));
                } else if (VastXmlTag.f(name, "MuteXPosition")) {
                    this.f57008f.setHorizontalPosition(VastXmlTag.p(VastXmlTag.j(xmlPullParser)));
                } else if (VastXmlTag.f(name, "MuteYPosition")) {
                    this.f57008f.setVerticalPosition(VastXmlTag.q(VastXmlTag.j(xmlPullParser)));
                } else if (VastXmlTag.f(name, "AssetsColor")) {
                    Integer numI = VastXmlTag.i(VastXmlTag.j(xmlPullParser));
                    if (numI != null) {
                        this.f57015m = numI;
                    }
                } else if (VastXmlTag.f(name, "AssetsBackgroundColor")) {
                    Integer numI2 = VastXmlTag.i(VastXmlTag.j(xmlPullParser));
                    if (numI2 != null) {
                        this.f57016n = numI2;
                    }
                } else if (VastXmlTag.f(name, "Companion")) {
                    CompanionTag companionTag = new CompanionTag(xmlPullParser);
                    if (companionTag.isValidTag() && companionTag.hasCreative()) {
                        this.f57017o = companionTag;
                    }
                } else if (VastXmlTag.f(name, "CloseTime")) {
                    String strJ = VastXmlTag.j(xmlPullParser);
                    if (strJ != null) {
                        this.f57019q = Float.valueOf(Float.parseFloat(strJ));
                    }
                } else if (VastXmlTag.f(name, "ShowProgress")) {
                    this.f57010h.setVisible(Boolean.valueOf(VastXmlTag.h(xmlPullParser)));
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Extension");
    }

    @Override // f7.b
    @Nullable
    public Integer getAssetsBackgroundColor() {
        return this.f57016n;
    }

    @Override // f7.b
    @Nullable
    public Integer getAssetsColor() {
        return this.f57015m;
    }

    @Override // f7.b
    @NonNull
    public IabElementStyle getCloseStyle() {
        return this.f57009g;
    }

    @Override // f7.b
    @Nullable
    public Float getCloseTimeSec() {
        return this.f57019q;
    }

    @Override // f7.b
    @Nullable
    public CompanionTag getCompanionTag() {
        return this.f57017o;
    }

    @Override // f7.b
    @NonNull
    public IabElementStyle getCountDownStyle() {
        return this.f57013k;
    }

    @Override // f7.b
    @NonNull
    public IabElementStyle getCtaStyle() {
        return this.f57007e;
    }

    @Override // f7.b
    @Nullable
    public Integer getForceOrientation() {
        return this.f57024v;
    }

    @Override // f7.b
    @NonNull
    public IabElementStyle getLoadingStyle() {
        return this.f57012j;
    }

    @Override // f7.b
    @NonNull
    public IabElementStyle getMuteStyle() {
        return this.f57008f;
    }

    @Override // f7.b
    @NonNull
    public PostBannerTag getPostBannerTag() {
        return this.f57014l;
    }

    @Override // f7.b
    @NonNull
    public IabElementStyle getProgressStyle() {
        return this.f57010h;
    }

    @Override // f7.b
    @NonNull
    public IabElementStyle getRepeatStyle() {
        return this.f57011i;
    }

    @Override // f7.b
    @NonNull
    public IabElementStyle getVideoStyle() {
        return this.f57006d;
    }

    @Override // f7.b
    @Nullable
    public Boolean isAutoRotate() {
        return this.f57018p;
    }

    @Override // f7.b
    public boolean isMuted() {
        return this.f57020r;
    }

    @Override // f7.b
    public boolean isR1() {
        return this.f57022t;
    }

    @Override // f7.b
    public boolean isR2() {
        return this.f57023u;
    }

    @Override // f7.b
    public boolean isVideoClickable() {
        return this.f57021s;
    }
}
