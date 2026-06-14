package io.bidmachine.iab.vast.tags;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.mraid.MraidUtils;
import io.bidmachine.iab.vast.TrackingEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class CompanionTag extends VastXmlTag {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String[] f57026w = {"width", "height", "id", "assetWidth", "assetHeight", "expandedWidth", "expandedHeight", "apiFramework", "adSlotID", "required"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StaticResourceTag f57027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f57028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f57029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f57030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f57031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map f57032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f57033i;

    CompanionTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        xmlPullParser.require(2, null, "Companion");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.f(name, "StaticResource")) {
                    StaticResourceTag staticResourceTag = new StaticResourceTag(xmlPullParser);
                    if (staticResourceTag.isValidTag()) {
                        t(staticResourceTag);
                    }
                } else if (VastXmlTag.f(name, "IFrameResource")) {
                    x(VastXmlTag.j(xmlPullParser));
                } else if (VastXmlTag.f(name, "HTMLResource")) {
                    setHtmlResource(VastXmlTag.j(xmlPullParser));
                } else if (VastXmlTag.f(name, "CompanionClickThrough")) {
                    w(VastXmlTag.j(xmlPullParser));
                } else if (VastXmlTag.f(name, "CompanionClickTracking")) {
                    v(VastXmlTag.j(xmlPullParser));
                } else if (VastXmlTag.f(name, "TrackingEvents")) {
                    u(new TrackingEventsTag(xmlPullParser).t());
                } else if (VastXmlTag.f(name, "AdParameters")) {
                    setAdParameters(VastXmlTag.j(xmlPullParser));
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Companion");
    }

    private void t(StaticResourceTag staticResourceTag) {
        this.f57027c = staticResourceTag;
    }

    private void u(Map map) {
        this.f57032h = map;
    }

    private void v(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f57031g == null) {
            this.f57031g = new ArrayList();
        }
        this.f57031g.add(str);
    }

    private void w(String str) {
        this.f57030f = str;
    }

    private void x(String str) {
        this.f57028d = str;
    }

    @Nullable
    public String getAdParameters() {
        return this.f57033i;
    }

    @Nullable
    public String getCompanionClickThrough() {
        return this.f57030f;
    }

    @Nullable
    public List<String> getCompanionClickTrackingList() {
        return this.f57031g;
    }

    public int getHeight() {
        return g("height");
    }

    @Nullable
    public String getHtml() {
        String htmlForMraid = getHtmlForMraid();
        if (htmlForMraid != null) {
            return MraidUtils.processRawHtml(htmlForMraid);
        }
        return null;
    }

    @Nullable
    public String getHtmlForMraid() {
        String str = this.f57029e;
        if (str != null) {
            return str;
        }
        StaticResourceTag staticResourceTag = this.f57027c;
        if (staticResourceTag != null) {
            return String.format("<script type='text/javascript'>document.write('<a style=\"display: flex; width: 100%%; height: 100%%; justify-content: center; align-items: center\" href=\"%s\" target=\"_blank\"><img style=\"border-style: none; height: 100%%; width: 100%%; object-fit: contain;\" src=\"%s\"/></a>');</script>", this.f57030f, staticResourceTag.getText());
        }
        if (this.f57028d != null) {
            return String.format("<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"%s\" height=\"%s\" src=\"%s\"></iframe>", Integer.valueOf(getWidth()), Integer.valueOf(getHeight()), this.f57028d);
        }
        return null;
    }

    @Nullable
    public String getHtmlResource() {
        return this.f57029e;
    }

    @Nullable
    public String getIFrameResource() {
        return this.f57028d;
    }

    @Nullable
    public StaticResourceTag getStaticResourceTag() {
        return this.f57027c;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return f57026w;
    }

    @Nullable
    public Map<TrackingEvent, List<String>> getTrackingEventListMap() {
        return this.f57032h;
    }

    public int getWidth() {
        return g("width");
    }

    public boolean hasCreative() {
        return (this.f57029e == null && this.f57027c == null && this.f57028d == null) ? false : true;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    public boolean isValidTag() {
        return (TextUtils.isEmpty(a("width")) || TextUtils.isEmpty(a("height"))) ? false : true;
    }

    public void setAdParameters(@Nullable String str) {
        this.f57033i = str;
    }

    public void setHtmlResource(@Nullable String str) {
        this.f57029e = str;
    }
}
