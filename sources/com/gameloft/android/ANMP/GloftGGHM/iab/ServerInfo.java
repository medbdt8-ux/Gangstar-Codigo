package com.gameloft.android.ANMP.GloftGGHM.iab;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ServerInfo extends com.gameloft.android.ANMP.GloftGGHM.iab.common.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19897a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19898b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ShopProfile f19899c = null;

    private static String GET_CID_BY_ITEM_ID(String str) {
        return InAppBilling.b(9, (String) null, 30, str);
    }

    private static String GET_ITEMS_ARRAY_JSON() {
        return InAppBilling.a(12, 3);
    }

    private static String GET_ITEM_ATTRIBUTE(String str, String str2) {
        return InAppBilling.b(8, (String) null, str2, str);
    }

    private static String GET_ITEM_ID_BY_CID(String str) {
        return InAppBilling.b(11, (String) null, -1, str);
    }

    private static String GET_STR_CONST(int i10) {
        return InAppBilling.a(0, i10);
    }

    private static boolean HAS_REFRESHED_ITEMS() {
        return Objects.equals(InAppBilling.a(27, 1), "1");
    }

    private boolean a() {
        if (this.f19897a != null) {
            return b();
        }
        err("InAppBilling", "The selected billing method is not defined, use searchForDefaultBillingMethod");
        return false;
    }

    private boolean b() {
        if (this.f19898b != null) {
            return true;
        }
        err("InAppBilling", "The selected item is not defined, use searchForDefaultBillingMethod");
        return false;
    }

    private static void err(String str, String str2) {
    }

    private static void info(String str, String str2) {
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.common.a
    public String getAlias() {
        cBilling currentBilling;
        if (!a() || (currentBilling = getCurrentBilling()) == null) {
            return null;
        }
        return currentBilling.getAttributeByName(GET_STR_CONST(44));
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.common.a
    public String getBillingAttribute(String str, String str2) {
        cBilling defaultBilling;
        ShopProfile shopProfile = this.f19899c;
        if (shopProfile == null || str == null || (defaultBilling = shopProfile.getItemById(str).getDefaultBilling()) == null) {
            return null;
        }
        return defaultBilling.getAttributeByName(str2);
    }

    public cBilling getBillingByType(String str, String str2) {
        cItem itemById;
        ShopProfile shopProfile = this.f19899c;
        if (shopProfile == null || str == null || (itemById = shopProfile.getItemById(str)) == null) {
            return null;
        }
        return itemById.getBillingByType(str2);
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.common.a
    public String getBillingType() {
        return this.f19897a;
    }

    public cBilling getCurrentBilling() {
        return getBillingByType(this.f19898b, this.f19897a);
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.common.a
    public String getItemAttribute(String str, String str2) {
        ShopProfile shopProfile = this.f19899c;
        if (shopProfile == null || str == null) {
            return null;
        }
        cItem itemById = shopProfile.getItemById(str);
        return itemById != null ? itemById.getAttributeByName(str2) : GET_ITEM_ATTRIBUTE(str, str2);
    }

    public String getItemIdByUID(String str) {
        return GET_ITEM_ID_BY_CID(str);
    }

    public String getItemType(String str) {
        ShopProfile shopProfile = this.f19899c;
        if (shopProfile == null || str == null) {
            return null;
        }
        return shopProfile.getItemById(str).getType();
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.common.a
    public String getItemUID() {
        cBilling currentBilling;
        if (!a() || (currentBilling = getCurrentBilling()) == null) {
            return null;
        }
        return currentBilling.getAttributeByName(GET_STR_CONST(30));
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.common.a
    public String getLanguage() {
        return null;
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.common.a
    public String getPIDBilling() {
        cBilling currentBilling;
        if (!a() || (currentBilling = getCurrentBilling()) == null) {
            return null;
        }
        return currentBilling.getAttributeByName(GET_STR_CONST(30));
    }

    public String getProfileType() {
        cBilling currentBilling;
        if (!a() || (currentBilling = getCurrentBilling()) == null) {
            return null;
        }
        return currentBilling.getAttributeByName("type");
    }

    public String getSelectedBilling() {
        return this.f19897a;
    }

    public ShopProfile getShopProfile() {
        return this.f19899c;
    }

    public int getTotalItems() {
        ShopProfile shopProfile = this.f19899c;
        if (shopProfile == null) {
            return 0;
        }
        return shopProfile.getTotalItems();
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.common.a
    public String getUIDByItemId(String str) {
        return GET_CID_BY_ITEM_ID(str);
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.common.a
    public boolean getUpdateProfileInfo() {
        synchronized (this) {
            if (this.f19899c == null || HAS_REFRESHED_ITEMS()) {
                try {
                    this.f19899c = null;
                    this.f19899c = new IABJSONParser(GET_ITEMS_ARRAY_JSON()).getShopProfile();
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.iab.common.a
    public boolean searchForDefaultBillingMethod(String str) {
        ShopProfile shopProfile = this.f19899c;
        if (shopProfile == null || str == null) {
            return false;
        }
        this.f19898b = str;
        cItem itemById = shopProfile.getItemById(str);
        if (itemById == null) {
            return false;
        }
        String type_pref = itemById.getType_pref();
        this.f19897a = type_pref;
        return type_pref.length() > 0;
    }

    public void setShopProfile(ShopProfile shopProfile) {
        this.f19899c = shopProfile;
    }
}
