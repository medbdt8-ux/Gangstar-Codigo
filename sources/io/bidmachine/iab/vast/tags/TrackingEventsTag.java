package io.bidmachine.iab.vast.tags;

import androidx.core.app.NotificationCompat;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.VastLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
class TrackingEventsTag extends VastXmlTag {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumMap f57059c;

    TrackingEventsTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        TrackingEvent trackingEventValueOf;
        super(xmlPullParser);
        this.f57059c = new EnumMap(TrackingEvent.class);
        xmlPullParser.require(2, null, "TrackingEvents");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (VastXmlTag.f(xmlPullParser.getName(), "Tracking")) {
                    String strA = new TrackingTag(xmlPullParser).a(NotificationCompat.CATEGORY_EVENT);
                    try {
                        trackingEventValueOf = TrackingEvent.valueOf(strA);
                    } catch (Exception unused) {
                        VastLog.d("VastXmlTag", "Event: %s is not valid. Skipping it.", strA);
                        trackingEventValueOf = null;
                    }
                    if (trackingEventValueOf != null) {
                        String strJ = VastXmlTag.j(xmlPullParser);
                        List list = (List) this.f57059c.get(trackingEventValueOf);
                        if (list != null) {
                            list.add(strJ);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(strJ);
                            this.f57059c.put(trackingEventValueOf, arrayList);
                        }
                    } else {
                        VastXmlTag.k(xmlPullParser);
                    }
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "TrackingEvents");
    }

    EnumMap t() {
        return this.f57059c;
    }
}
