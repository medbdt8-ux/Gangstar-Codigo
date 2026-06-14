package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class WrapperAdTag extends AdContentTag {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String[] f57071w = {"followAdditionalWrappers", "allowMultipleAds", "fallbackOnNoAd"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f57072h;

    public WrapperAdTag(@NonNull XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        xmlPullParser.require(2, null, "Wrapper");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.f(name, "Creatives")) {
                    u(w(xmlPullParser));
                } else if (VastXmlTag.f(name, "Extensions")) {
                    v(y(xmlPullParser));
                } else if (VastXmlTag.f(name, "Impression")) {
                    A(VastXmlTag.j(xmlPullParser));
                } else if (VastXmlTag.f(name, "Error")) {
                    z(VastXmlTag.j(xmlPullParser));
                } else if (VastXmlTag.f(name, "AdSystem")) {
                    t(new AdSystemTag(xmlPullParser));
                } else if (VastXmlTag.f(name, "VASTAdTagURI")) {
                    B(VastXmlTag.j(xmlPullParser));
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Wrapper");
    }

    private void B(String str) {
        this.f57072h = str;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return f57071w;
    }

    @Nullable
    public String getVastAdTagUri() {
        return this.f57072h;
    }
}
