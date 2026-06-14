package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import com.gameloft.android.ANMP.GloftGGHM.installer.utils.g;
import com.ironsource.N6;
import java.util.ArrayList;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: classes5.dex */
public class d extends DefaultHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f20230a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f20231b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f20232c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g.b f20233d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g.a f20234e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f20235f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f20236g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20237h = false;

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i10, int i11) throws SAXException {
        if (this.f20230a) {
            String str = new String(cArr, i10, i11);
            if (str.equals("\n")) {
                str = "";
            }
            this.f20232c += str;
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) throws SAXException {
        this.f20230a = false;
        this.f20232c = this.f20232c.trim();
        if (this.f20237h) {
            if (str2.equals(N6.Q0)) {
                this.f20235f.getCarrierList().add(this.f20234e);
            } else if (str2.equals("wifi_only")) {
                this.f20234e.setWifiOnly(Integer.parseInt(this.f20232c) == 1);
            } else if (str2.equals("carriers")) {
                this.f20237h = false;
            }
        } else if (this.f20236g) {
            if (str2.equals("device")) {
                this.f20235f.getDeviceList().add(this.f20233d);
            } else if (str2.equals("pvrt_textures")) {
                this.f20233d.setPVRT(Integer.parseInt(this.f20232c) == 1);
            } else if (str2.equals("atc_textures")) {
                this.f20233d.setATC(Integer.parseInt(this.f20232c) == 1);
            } else if (str2.equals("etc_textures")) {
                this.f20233d.setETC(Integer.parseInt(this.f20232c) == 1);
            } else if (str2.equals("dxt_textures")) {
                this.f20233d.setDXT(Integer.parseInt(this.f20232c) == 1);
            } else if (str2.equals("devices")) {
                this.f20236g = false;
            }
        }
        this.f20232c = "";
    }

    public g getSInfo() {
        return this.f20235f;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        if (this.f20230a) {
            this.f20232c = "";
        }
        this.f20230a = true;
        if (str2.equals("settings")) {
            this.f20235f = new g();
            return;
        }
        if (str2.equals("carriers")) {
            this.f20237h = true;
            if (this.f20235f.getCarrierList() == null) {
                this.f20235f.setCarrierList(new ArrayList<>());
                return;
            }
            return;
        }
        if (str2.equals("devices")) {
            this.f20236g = true;
            if (this.f20235f.getDeviceList() == null) {
                this.f20235f.setDeviceList(new ArrayList<>());
                return;
            }
            return;
        }
        if (this.f20237h) {
            if (str2.equals(N6.Q0)) {
                this.f20234e = new g.a();
                this.f20234e.setName(attributes.getValue("name"));
                return;
            }
            return;
        }
        if (this.f20236g) {
            if (str2.equals("device")) {
                this.f20233d = new g.b();
            } else if (str2.equals("manufacturer")) {
                this.f20233d.setManufacturer(attributes.getValue("name"));
            }
            if (str2.equals("model")) {
                this.f20233d.setModel(attributes.getValue("name"));
            }
        }
    }
}
