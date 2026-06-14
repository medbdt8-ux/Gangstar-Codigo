package io.bidmachine.iab.vast.tags;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinMediationProvider;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AdContentTag extends VastXmlTag {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AdSystemTag f56997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f56998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f56999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f57000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f57001g;

    AdContentTag(XmlPullParser xmlPullParser) {
        super(xmlPullParser);
    }

    private ExtensionTag x(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ExtensionTag appodealExtensionTag;
        xmlPullParser.require(2, null, "Extension");
        String strA = new ExtensionTag(xmlPullParser).a("type");
        if (VastXmlTag.f(strA, AppLovinMediationProvider.APPODEAL)) {
            appodealExtensionTag = new AppodealExtensionTag(xmlPullParser);
        } else if (VastXmlTag.f(strA, "AdVerifications")) {
            AdVerificationsExtensionTag adVerificationsExtensionTag = null;
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (VastXmlTag.f(xmlPullParser.getName(), "AdVerifications")) {
                        adVerificationsExtensionTag = new AdVerificationsExtensionTag(xmlPullParser);
                    } else {
                        VastXmlTag.k(xmlPullParser);
                    }
                }
            }
            appodealExtensionTag = adVerificationsExtensionTag;
        } else {
            VastXmlTag.k(xmlPullParser);
            appodealExtensionTag = null;
        }
        xmlPullParser.require(3, null, "Extension");
        return appodealExtensionTag;
    }

    void A(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f57000f == null) {
            this.f57000f = new ArrayList();
        }
        this.f57000f.add(str);
    }

    @Nullable
    public List<CreativeTag> getCreativeTagList() {
        return this.f56998d;
    }

    @Nullable
    public List<String> getErrorUrlList() {
        return this.f57001g;
    }

    @Nullable
    public List<ExtensionTag> getExtensionTagList() {
        return this.f56999e;
    }

    @Nullable
    public List<String> getImpressionUrlList() {
        return this.f57000f;
    }

    void t(AdSystemTag adSystemTag) {
        this.f56997c = adSystemTag;
    }

    void u(List list) {
        this.f56998d = list;
    }

    void v(List list) {
        this.f56999e = list;
    }

    List w(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "Creatives");
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (VastXmlTag.f(xmlPullParser.getName(), "Creative")) {
                    arrayList.add(new CreativeTag(xmlPullParser));
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Creatives");
        return arrayList;
    }

    List y(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "Extensions");
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (VastXmlTag.f(xmlPullParser.getName(), "Extension")) {
                    ExtensionTag extensionTagX = x(xmlPullParser);
                    if (extensionTagX != null) {
                        arrayList.add(extensionTagX);
                    }
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Extensions");
        return arrayList;
    }

    void z(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f57001g == null) {
            this.f57001g = new ArrayList();
        }
        this.f57001g.add(str);
    }
}
