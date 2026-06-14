package com.kpadplayer.general.structure;

import com.kpadplayer.general.utils.KPLogger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class ContentData implements Serializable {
    private static String CONTENT_ITEMS_KEY = "content_items";
    private static String DATA_KEY = "data";
    private ArrayList<ContentItem> mItems;
    private HashMap<String, Integer> mKeysMap;
    private JSONArray mItemsJsonArray = new JSONArray();
    private String mWidgetType = null;
    private String mStyleID = null;

    public void decodeResponse(String str) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optBoolean("success") && (jSONObjectOptJSONObject = jSONObject.optJSONObject(DATA_KEY)) != null && jSONObjectOptJSONObject.has(CONTENT_ITEMS_KEY)) {
                this.mItems = new ArrayList<>();
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(CONTENT_ITEMS_KEY);
                this.mItemsJsonArray = jSONArrayOptJSONArray;
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    JSONArray jSONArray = this.mItemsJsonArray.getJSONArray(0);
                    if (jSONArray != null && jSONArray.length() > 0) {
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            linkedHashMap.put(jSONArray.getString(i10), Integer.valueOf(i10));
                        }
                    }
                    if (!linkedHashMap.isEmpty()) {
                        this.mKeysMap = linkedHashMap;
                        for (int i11 = 1; i11 < this.mItemsJsonArray.length(); i11++) {
                            try {
                                this.mItems.add(new ContentItem(this.mItemsJsonArray.getJSONArray(i11), linkedHashMap));
                            } catch (JSONException unused) {
                                KPLogger.d("Error parsing Content data item!");
                            }
                        }
                    }
                }
                for (int i12 = 0; i12 < this.mItems.size(); i12++) {
                    this.mItems.get(i12).setRealViewIndex(i12);
                }
            }
        } catch (Exception e10) {
            KPLogger.d("Error parsing Content data object!\n" + e10.getMessage());
        }
    }

    public ArrayList<ContentItem> getContentDataItems() {
        return this.mItems;
    }

    public JSONArray getItemsJsonArray() {
        return this.mItemsJsonArray;
    }

    public String getStyleID() {
        return this.mStyleID;
    }

    public HashMap<String, Integer> getmKeysMap() {
        return this.mKeysMap;
    }

    public boolean isHasContentToShow() {
        ArrayList<ContentItem> arrayList = this.mItems;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public void setContentItems(ArrayList<ContentItem> arrayList) {
        this.mItems = arrayList;
    }

    public void setStyleID(String str) {
        this.mStyleID = str;
    }

    public void setWidgetType(String str) {
        this.mWidgetType = str;
    }
}
