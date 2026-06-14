package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes9.dex */
public class VerificationTag extends VastXmlTag {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String[] f57065w = {"vendor"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JavaScriptResourceTag f57066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f57067d;

    VerificationTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        xmlPullParser.require(2, null, "Verification");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.f(name, "JavaScriptResource")) {
                    this.f57066c = new JavaScriptResourceTag(xmlPullParser);
                } else if (VastXmlTag.f(name, "VerificationParameters")) {
                    this.f57067d = VastXmlTag.j(xmlPullParser);
                } else {
                    VastXmlTag.k(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Verification");
    }

    @Nullable
    public JavaScriptResourceTag getJavaScriptResourceTag() {
        return this.f57066c;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return f57065w;
    }

    @Nullable
    public String getVendor() {
        return a("vendor");
    }

    @Nullable
    public String getVerificationParameters() {
        return this.f57067d;
    }
}
