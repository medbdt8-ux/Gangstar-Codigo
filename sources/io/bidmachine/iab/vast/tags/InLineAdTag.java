package io.bidmachine.iab.vast.tags;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class InLineAdTag extends AdContentTag {
    InLineAdTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        xmlPullParser.require(2, null, "InLine");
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
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "InLine");
    }
}
