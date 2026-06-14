package com.tiktok.appevents.contents;

import android.text.TextUtils;
import com.tiktok.appevents.base.TTBaseEvent;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class a extends TTBaseEvent {

    /* JADX INFO: renamed from: com.tiktok.appevents.contents.a$a, reason: collision with other inner class name */
    public static class C0741a extends TTBaseEvent.a {
        C0741a(String str, String str2) {
            super(str, str2);
        }

        private void a(String str, Object obj) {
            try {
                this.f53705a.put(str, obj);
            } catch (Throwable unused) {
            }
        }

        public C0741a setContentId(String str) {
            if (!TextUtils.isEmpty(str)) {
                addProperty("content_id", str);
            }
            return this;
        }

        public C0741a setContentType(String str) {
            if (!TextUtils.isEmpty(str)) {
                addProperty("content_type", str);
            }
            return this;
        }

        public C0741a setContents(TTContentParams... tTContentParamsArr) {
            if (tTContentParamsArr != null) {
                JSONArray jSONArray = new JSONArray();
                for (TTContentParams tTContentParams : tTContentParamsArr) {
                    if (tTContentParams != null) {
                        jSONArray.put(tTContentParams.toJSONObject());
                    }
                }
                addProperty("contents", jSONArray);
            }
            return this;
        }

        public C0741a setCurrency(TTContentsEventConstants$Currency tTContentsEventConstants$Currency) {
            if (tTContentsEventConstants$Currency != null) {
                addProperty("currency", tTContentsEventConstants$Currency);
            }
            return this;
        }

        public C0741a setDescription(String str) {
            if (!TextUtils.isEmpty(str)) {
                addProperty("description", str);
            }
            return this;
        }

        public C0741a setValue(double d10) {
            a("value", Double.valueOf(d10));
            return this;
        }

        @Override // com.tiktok.appevents.base.TTBaseEvent.a
        public a build() {
            return new a(this.f53706b, this.f53705a, this.f53707c);
        }
    }

    a(String str, JSONObject jSONObject, String str2) {
        super(str, jSONObject, str2);
    }
}
