package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import android.content.Context;
import com.gameloft.android.ANMP.GloftGGHM.R;
import com.gameloft.android.ANMP.GloftGGHM.installer.utils.g;
import com.unity3d.ads.BuildConfig;
import java.util.ArrayList;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SAXParserFactory f20225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SAXParser f20226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private XMLReader f20227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f20228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f20229e = null;

    public c() {
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            this.f20225a = sAXParserFactoryNewInstance;
            SAXParser sAXParserNewSAXParser = sAXParserFactoryNewInstance.newSAXParser();
            this.f20226b = sAXParserNewSAXParser;
            this.f20227c = sAXParserNewSAXParser.getXMLReader();
            d dVar = new d();
            this.f20228d = dVar;
            this.f20227c.setContentHandler(dVar);
        } catch (Exception unused) {
        }
    }

    private void a(InputSource inputSource) {
        try {
            this.f20227c.parse(inputSource);
        } catch (Exception unused) {
        }
    }

    public void readSettings(Context context) {
        try {
            a(new InputSource(context.getResources().openRawResource(R.raw.f19601c)));
            this.f20229e = this.f20228d.getSInfo();
        } catch (Exception unused) {
        }
    }

    public boolean useTexATC(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        ArrayList<g.b> deviceList = this.f20229e.getDeviceList();
        boolean zUseTexATC = !str.equals(BuildConfig.FLAVOR) ? useTexATC(BuildConfig.FLAVOR, null) : false;
        for (int i10 = 0; i10 < deviceList.size(); i10++) {
            g.b bVar = deviceList.get(i10);
            if (bVar.getManufacturer().equalsIgnoreCase(str) && bVar.getModel().equalsIgnoreCase(str2)) {
                return bVar.useATC();
            }
            if (bVar.getManufacturer().equalsIgnoreCase(str) && bVar.getModel().length() == 0) {
                zUseTexATC = bVar.useATC();
            }
        }
        return zUseTexATC;
    }

    public boolean useTexDXT(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        ArrayList<g.b> deviceList = this.f20229e.getDeviceList();
        boolean zUseTexDXT = !str.equals(BuildConfig.FLAVOR) ? useTexDXT(BuildConfig.FLAVOR, null) : false;
        for (int i10 = 0; i10 < deviceList.size(); i10++) {
            g.b bVar = deviceList.get(i10);
            if (bVar.getManufacturer().equalsIgnoreCase(str) && bVar.getModel().equalsIgnoreCase(str2)) {
                return bVar.useDXT();
            }
            if (bVar.getManufacturer().equalsIgnoreCase(str) && bVar.getModel().length() == 0) {
                zUseTexDXT = bVar.useDXT();
            }
        }
        return zUseTexDXT;
    }

    public boolean useTexETC(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        ArrayList<g.b> deviceList = this.f20229e.getDeviceList();
        boolean zUseTexETC = !str.equals(BuildConfig.FLAVOR) ? useTexETC(BuildConfig.FLAVOR, null) : false;
        for (int i10 = 0; i10 < deviceList.size(); i10++) {
            g.b bVar = deviceList.get(i10);
            if (bVar.getManufacturer().equalsIgnoreCase(str) && bVar.getModel().equalsIgnoreCase(str2)) {
                return bVar.useETC();
            }
            if (bVar.getManufacturer().equalsIgnoreCase(str) && bVar.getModel().length() == 0) {
                zUseTexETC = bVar.useETC();
            }
        }
        return zUseTexETC;
    }

    public boolean useTexPVRT(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        ArrayList<g.b> deviceList = this.f20229e.getDeviceList();
        boolean zUseTexPVRT = !str.equals(BuildConfig.FLAVOR) ? useTexPVRT(BuildConfig.FLAVOR, null) : false;
        for (int i10 = 0; i10 < deviceList.size(); i10++) {
            g.b bVar = deviceList.get(i10);
            if (bVar.getManufacturer().equalsIgnoreCase(str) && bVar.getModel().equalsIgnoreCase(str2)) {
                return bVar.usePVRT();
            }
            if (bVar.getManufacturer().equalsIgnoreCase(str) && bVar.getModel().length() == 0) {
                zUseTexPVRT = bVar.usePVRT();
            }
        }
        return zUseTexPVRT;
    }

    public boolean useWifiOnly(String str) {
        if (str == null) {
            str = "";
        }
        ArrayList<g.a> carrierList = this.f20229e.getCarrierList();
        boolean zUseWifiOnly = !str.equals(BuildConfig.FLAVOR) ? useWifiOnly(BuildConfig.FLAVOR) : false;
        for (int i10 = 0; i10 < carrierList.size(); i10++) {
            g.a aVar = carrierList.get(i10);
            if (aVar.getName().equalsIgnoreCase(str)) {
                return aVar.isWifiOnly();
            }
        }
        return zUseWifiOnly;
    }
}
