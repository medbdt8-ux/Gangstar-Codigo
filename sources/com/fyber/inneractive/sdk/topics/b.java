package com.fyber.inneractive.sdk.topics;

import android.adservices.topics.EncryptedTopic;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import android.util.Base64;
import androidx.privacysandbox.ads.adservices.topics.f;
import androidx.privacysandbox.ads.adservices.topics.i;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.o;
import com.fyber.inneractive.sdk.util.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f18712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18713b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f18718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public GetTopicsRequest f18719h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f18714c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f18715d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f18716e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f18717f = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f18720i = new AtomicBoolean(false);

    public final void a(boolean z10, boolean z11) {
        if (this.f18720i.compareAndSet(false, true)) {
            this.f18712a = z10;
            this.f18713b = z11;
            GetTopicsRequest.Builder builderA = f.a();
            builderA.setAdsSdkName("com.fyber.inneractive.sdk");
            this.f18719h = builderA.build();
            this.f18718g = new a(this);
        }
    }

    public final JSONArray b() {
        JSONObject jSONObject;
        if (this.f18717f.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f18717f.iterator();
        while (it.hasNext()) {
            Topic topicA = i.a(it.next());
            if (this.f18715d.containsKey(topicA)) {
                jSONObject = (JSONObject) this.f18715d.get(topicA);
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", topicA.getTopicId());
                    jSONObject2.put("mv", topicA.getModelVersion());
                    jSONObject2.put("tv", topicA.getTaxonomyVersion());
                    this.f18715d.put(topicA, jSONObject2);
                    jSONObject = jSONObject2;
                } catch (Exception e10) {
                    IAlog.a("%sException when convertTopicToJSON called", e10, IAlog.a(this));
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                jSONArray.put(jSONObject);
            }
        }
        if (jSONArray.length() > 0) {
            return jSONArray;
        }
        return null;
    }

    public final void c() {
        TopicsManager topicsManagerA;
        Context baseContext = o.f18820a.getBaseContext();
        if (baseContext == null || (topicsManagerA = androidx.privacysandbox.ads.adservices.topics.b.a(baseContext.getSystemService(androidx.privacysandbox.ads.adservices.topics.a.a()))) == null) {
            return;
        }
        topicsManagerA.getTopics(this.f18719h, r.f18827a, this.f18718g);
    }

    public final JSONArray a() {
        JSONObject jSONObject;
        if (this.f18716e.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f18716e.iterator();
        while (it.hasNext()) {
            EncryptedTopic encryptedTopicA = o1.a.a(it.next());
            if (!IAConfigManager.c()) {
                jSONObject = null;
            } else if (this.f18714c.containsKey(encryptedTopicA)) {
                jSONObject = (JSONObject) this.f18714c.get(encryptedTopicA);
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    byte[] encryptedTopic = encryptedTopicA.getEncryptedTopic();
                    jSONObject2.put("et", encryptedTopic == null ? null : Base64.encodeToString(encryptedTopic, 10));
                    jSONObject2.put("ki", encryptedTopicA.getKeyIdentifier());
                    byte[] encapsulatedKey = encryptedTopicA.getEncapsulatedKey();
                    jSONObject2.put("ek", encapsulatedKey == null ? null : Base64.encodeToString(encapsulatedKey, 10));
                    this.f18714c.put(encryptedTopicA, jSONObject2);
                    jSONObject = jSONObject2;
                } catch (Exception e10) {
                    IAlog.a("%sException when convertEncryptedTopicToJSON called", e10, IAlog.a(this));
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                jSONArray.put(jSONObject);
            }
        }
        if (jSONArray.length() > 0) {
            return jSONArray;
        }
        return null;
    }
}
