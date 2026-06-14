package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class CreativeTag extends VastXmlTag {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String[] f57034w = {"id", "adID"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CreativeContentTag f57035c;

    CreativeTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        xmlPullParser.require(2, null, "Creative");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.f(name, "Linear")) {
                    this.f57035c = new LinearCreativeTag(xmlPullParser);
                } else if (VastXmlTag.f(name, "CompanionAds")) {
                    this.f57035c = new CompanionAdsCreativeTag(xmlPullParser);
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Creative");
    }

    @Nullable
    public CreativeContentTag getCreativeContentTag() {
        return this.f57035c;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return f57034w;
    }
}
