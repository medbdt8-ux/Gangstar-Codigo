package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class VastTag extends VastXmlTag {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String[] f57061w = {"version"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f57062c;

    VastTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        this.f57062c = new ArrayList();
        xmlPullParser.require(2, null, "VAST");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (VastXmlTag.f(xmlPullParser.getName(), "Ad")) {
                    this.f57062c.add(new AdTag(xmlPullParser));
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "VAST");
    }

    @NonNull
    public List<AdTag> getAdTagList() {
        return this.f57062c;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return f57061w;
    }

    public boolean hasAd() {
        return !this.f57062c.isEmpty();
    }
}
