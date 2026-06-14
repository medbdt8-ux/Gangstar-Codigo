package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class AdTag extends VastXmlTag {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String[] f57003w = {"id"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AdContentTag f57004c;

    AdTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        xmlPullParser.require(2, null, "Ad");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.f(name, "InLine")) {
                    this.f57004c = new InLineAdTag(xmlPullParser);
                } else if (VastXmlTag.f(name, "Wrapper")) {
                    this.f57004c = new WrapperAdTag(xmlPullParser);
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Ad");
    }

    @Nullable
    public AdContentTag getAdContentTag() {
        return this.f57004c;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return f57003w;
    }
}
