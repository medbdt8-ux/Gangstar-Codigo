package com.applovin.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static y f10034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f10035f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f10036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10039d;

    private y(Context context) throws Throwable {
        Bundle bundle;
        int iIntValue;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            bundle = applicationInfo.metaData;
            try {
                try {
                    String str = applicationInfo.processName;
                    this.f10036a = bundle;
                    this.f10039d = str;
                } catch (PackageManager.NameNotFoundException e10) {
                    e = e10;
                    com.applovin.impl.sdk.o.c("AndroidManifest", "Failed to get meta data.", e);
                    this.f10036a = bundle;
                    this.f10039d = null;
                }
            } catch (Throwable th) {
                th = th;
                this.f10036a = bundle;
                this.f10039d = null;
                throw th;
            }
        } catch (PackageManager.NameNotFoundException e11) {
            e = e11;
            bundle = null;
        } catch (Throwable th2) {
            th = th2;
            bundle = null;
            this.f10036a = bundle;
            this.f10039d = null;
            throw th;
        }
        boolean z10 = false;
        try {
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.getAssets().openXmlResourceParser("AndroidManifest.xml");
            int eventType = xmlResourceParserOpenXmlResourceParser.getEventType();
            iIntValue = 0;
            boolean zBooleanValue = false;
            do {
                if (2 == eventType) {
                    try {
                        if (xmlResourceParserOpenXmlResourceParser.getName().equals("application")) {
                            for (int i10 = 0; i10 < xmlResourceParserOpenXmlResourceParser.getAttributeCount(); i10++) {
                                String attributeName = xmlResourceParserOpenXmlResourceParser.getAttributeName(i10);
                                String attributeValue = xmlResourceParserOpenXmlResourceParser.getAttributeValue(i10);
                                if (attributeName.equals("networkSecurityConfig")) {
                                    iIntValue = Integer.valueOf(attributeValue.substring(1)).intValue();
                                } else if (attributeName.equals("usesCleartextTraffic")) {
                                    zBooleanValue = Boolean.valueOf(attributeValue).booleanValue();
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z10 = zBooleanValue;
                        try {
                            com.applovin.impl.sdk.o.c("AndroidManifest", "Failed to parse AndroidManifest.xml.", th);
                            return;
                        } finally {
                            this.f10037b = iIntValue;
                            this.f10038c = z10;
                        }
                    }
                }
                eventType = xmlResourceParserOpenXmlResourceParser.next();
            } while (eventType != 1);
            this.f10037b = iIntValue;
            this.f10038c = zBooleanValue;
        } catch (Throwable th4) {
            th = th4;
            iIntValue = 0;
        }
    }

    public static y a(Context context) {
        y yVar;
        synchronized (f10035f) {
            try {
                if (f10034e == null) {
                    f10034e = new y(context);
                }
                yVar = f10034e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return yVar;
    }

    public boolean a(String str) {
        Bundle bundle = this.f10036a;
        if (bundle != null) {
            return bundle.containsKey(str);
        }
        return false;
    }

    public boolean a(String str, boolean z10) {
        Bundle bundle = this.f10036a;
        return bundle != null ? bundle.getBoolean(str, z10) : z10;
    }

    public String a() {
        return this.f10039d;
    }
}
