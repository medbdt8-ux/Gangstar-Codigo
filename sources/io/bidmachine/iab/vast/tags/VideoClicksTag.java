package io.bidmachine.iab.vast.tags;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class VideoClicksTag extends VastXmlTag {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f57068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f57069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f57070e;

    VideoClicksTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        xmlPullParser.require(2, null, "VideoClicks");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.f(name, "ClickThrough")) {
                    v(VastXmlTag.j(xmlPullParser));
                } else if (VastXmlTag.f(name, "ClickTracking")) {
                    t(VastXmlTag.j(xmlPullParser));
                } else if (VastXmlTag.f(name, "CustomClick")) {
                    u(VastXmlTag.j(xmlPullParser));
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "VideoClicks");
    }

    private void t(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f57069d == null) {
            this.f57069d = new ArrayList();
        }
        this.f57069d.add(str);
    }

    private void u(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f57070e == null) {
            this.f57070e = new ArrayList();
        }
        this.f57070e.add(str);
    }

    private void v(String str) {
        this.f57068c = str;
    }

    @Nullable
    public String getClickThroughUrl() {
        return this.f57068c;
    }

    @Nullable
    public List<String> getClickTrackingUrlList() {
        return this.f57069d;
    }
}
