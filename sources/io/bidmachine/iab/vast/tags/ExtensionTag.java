package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes9.dex */
public class ExtensionTag extends VastXmlTag {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String[] f57036w = {"type"};

    ExtensionTag(XmlPullParser xmlPullParser) {
        super(xmlPullParser);
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return f57036w;
    }
}
