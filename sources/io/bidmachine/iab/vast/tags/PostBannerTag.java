package io.bidmachine.iab.vast.tags;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.vast.VastLog;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class PostBannerTag extends VastXmlTag {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f57050g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IabElementStyle f57046c = new IabElementStyle();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final IabElementStyle f57047d = new IabElementStyle();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final IabElementStyle f57048e = new IabElementStyle();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final IabElementStyle f57049f = new IabElementStyle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f57051h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f57052i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f57053j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f57054k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f57055l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f57056m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f57057n = false;

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    protected void d(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "Postbanner");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                try {
                    String name = xmlPullParser.getName();
                    if (VastXmlTag.f(name, "CloseTime")) {
                        String strJ = VastXmlTag.j(xmlPullParser);
                        if (!TextUtils.isEmpty(strJ)) {
                            this.f57051h = Float.parseFloat(strJ);
                        }
                    } else if (VastXmlTag.f(name, "Duration")) {
                        String strJ2 = VastXmlTag.j(xmlPullParser);
                        if (!TextUtils.isEmpty(strJ2)) {
                            this.f57052i = Float.parseFloat(strJ2);
                        }
                    } else if (VastXmlTag.f(name, "ClosableView")) {
                        VastXmlTag.e(xmlPullParser, this.f57046c);
                    } else if (VastXmlTag.f(name, "Countdown")) {
                        VastXmlTag.e(xmlPullParser, this.f57047d);
                    } else if (VastXmlTag.f(name, "LoadingView")) {
                        VastXmlTag.e(xmlPullParser, this.f57048e);
                    } else if (VastXmlTag.f(name, "Progress")) {
                        VastXmlTag.e(xmlPullParser, this.f57049f);
                    } else if (VastXmlTag.f(name, "UseNativeClose")) {
                        this.f57055l = VastXmlTag.h(xmlPullParser);
                    } else if (VastXmlTag.f(name, "IgnoresSafeAreaLayoutGuide")) {
                        this.f57054k = VastXmlTag.h(xmlPullParser);
                    } else if (VastXmlTag.f(name, "ProductLink")) {
                        this.f57050g = VastXmlTag.j(xmlPullParser);
                    } else if (VastXmlTag.f(name, "R1")) {
                        this.f57056m = VastXmlTag.h(xmlPullParser);
                    } else if (VastXmlTag.f(name, "R2")) {
                        this.f57057n = VastXmlTag.h(xmlPullParser);
                    } else {
                        VastXmlTag.k(xmlPullParser);
                    }
                } catch (Throwable th) {
                    VastLog.e("VastXmlTag", th);
                }
            }
        }
        xmlPullParser.require(3, null, "Postbanner");
    }

    @NonNull
    public IabElementStyle getCloseStyle() {
        return this.f57046c;
    }

    public float getCloseTimeSec() {
        return this.f57051h;
    }

    @NonNull
    public IabElementStyle getCountDownStyle() {
        return this.f57047d;
    }

    public float getDurationSec() {
        return this.f57052i;
    }

    @NonNull
    public IabElementStyle getLoadingStyle() {
        return this.f57048e;
    }

    @Nullable
    public String getProductLink() {
        return this.f57050g;
    }

    @NonNull
    public IabElementStyle getProgressStyle() {
        return this.f57049f;
    }

    public boolean isForceUseNativeClose() {
        return this.f57055l;
    }

    public boolean isIgnoreSafeArea() {
        return this.f57054k;
    }

    public boolean isR1() {
        return this.f57056m;
    }

    public boolean isR2() {
        return this.f57057n;
    }

    public boolean isVisible() {
        return this.f57053j;
    }

    public void setCloseTimeSec(int i10) {
        this.f57051h = i10;
    }

    public void setVisible(boolean z10) {
        this.f57053j = z10;
    }
}
