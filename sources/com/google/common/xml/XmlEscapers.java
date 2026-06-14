package com.google.common.xml;

import com.applovin.shadow.okio.Utf8;
import com.google.common.escape.Escapers;
import j3.b;

/* JADX INFO: loaded from: classes5.dex */
public class XmlEscapers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f28441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f28442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f28443c;

    static {
        Escapers.b bVarBuilder = Escapers.builder();
        bVarBuilder.setSafeRange((char) 0, Utf8.REPLACEMENT_CHARACTER);
        bVarBuilder.setUnsafeReplacement("�");
        for (char c10 = 0; c10 <= 31; c10 = (char) (c10 + 1)) {
            if (c10 != '\t' && c10 != '\n' && c10 != '\r') {
                bVarBuilder.addEscape(c10, "�");
            }
        }
        bVarBuilder.addEscape('&', "&amp;");
        bVarBuilder.addEscape('<', "&lt;");
        bVarBuilder.addEscape('>', "&gt;");
        f28442b = bVarBuilder.build();
        bVarBuilder.addEscape('\'', "&apos;");
        bVarBuilder.addEscape('\"', "&quot;");
        f28441a = bVarBuilder.build();
        bVarBuilder.addEscape('\t', "&#x9;");
        bVarBuilder.addEscape('\n', "&#xA;");
        bVarBuilder.addEscape('\r', "&#xD;");
        f28443c = bVarBuilder.build();
    }

    public static b xmlAttributeEscaper() {
        return f28443c;
    }

    public static b xmlContentEscaper() {
        return f28442b;
    }
}
