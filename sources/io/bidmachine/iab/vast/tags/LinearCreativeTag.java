package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.VastLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class LinearCreativeTag extends CreativeContentTag {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String[] f57038w = {"skipoffset"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Float f57039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f57040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VideoClicksTag f57041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f57042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EnumMap f57043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f57044h;

    LinearCreativeTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        this.f57044h = -1;
        xmlPullParser.require(2, null, "Linear");
        int iM = VastXmlTag.m(a("skipoffset"));
        if (iM > -1) {
            t(iM);
        }
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.f(name, "Duration")) {
                    float fM = VastXmlTag.m(VastXmlTag.j(xmlPullParser));
                    if (fM > -1.0f) {
                        setDurationSec(Float.valueOf(fM));
                    }
                } else if (VastXmlTag.f(name, "MediaFiles")) {
                    w(x(xmlPullParser));
                } else if (VastXmlTag.f(name, "VideoClicks")) {
                    u(new VideoClicksTag(xmlPullParser));
                } else if (VastXmlTag.f(name, "AdParameters")) {
                    setAdParameters(VastXmlTag.j(xmlPullParser));
                } else if (VastXmlTag.f(name, "TrackingEvents")) {
                    v(new TrackingEventsTag(xmlPullParser).t());
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Linear");
    }

    private void t(int i10) {
        this.f57044h = i10;
    }

    private void u(VideoClicksTag videoClicksTag) {
        this.f57041e = videoClicksTag;
    }

    private void v(EnumMap enumMap) {
        this.f57043g = enumMap;
    }

    private void w(List list) {
        this.f57040d = list;
    }

    private static List x(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "MediaFiles");
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (VastXmlTag.f(xmlPullParser.getName(), "MediaFile")) {
                    MediaFileTag mediaFileTag = new MediaFileTag(xmlPullParser);
                    if (mediaFileTag.isValidTag()) {
                        arrayList.add(mediaFileTag);
                    } else {
                        VastLog.d("VastXmlTag", "MediaFile: is not valid. Skipping it.", new Object[0]);
                        VastXmlTag.k(xmlPullParser);
                    }
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "MediaFiles");
        return arrayList;
    }

    @Nullable
    public String getAdParameters() {
        return this.f57042f;
    }

    @Nullable
    public Float getDurationSec() {
        return this.f57039c;
    }

    @Nullable
    public List<MediaFileTag> getMediaFileTagList() {
        return this.f57040d;
    }

    public int getSkipOffsetSec() {
        return this.f57044h;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return f57038w;
    }

    @Nullable
    public Map<TrackingEvent, List<String>> getTrackingEventListMap() {
        return this.f57043g;
    }

    @Nullable
    public VideoClicksTag getVideoClicksTag() {
        return this.f57041e;
    }

    public void setAdParameters(@Nullable String str) {
        this.f57042f = str;
    }

    public void setDurationSec(@Nullable Float f10) {
        this.f57039c = f10;
    }
}
