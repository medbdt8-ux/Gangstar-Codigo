package com.fyber.inneractive.sdk.topics;

import android.adservices.topics.GetTopicsResponse;
import android.os.OutcomeReceiver;
import androidx.privacysandbox.ads.adservices.topics.g;
import androidx.privacysandbox.ads.adservices.topics.i;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements OutcomeReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f18711a;

    public a(b bVar) {
        this.f18711a = bVar;
    }

    public final void onError(Throwable th) {
        IAlog.a("%sTopic Experienced an error, and did not return successfully: %s", IAlog.a(b.class), ((Exception) th).getMessage());
    }

    public final void onResult(Object obj) {
        GetTopicsResponse getTopicsResponseA = g.a(obj);
        b bVar = this.f18711a;
        if (bVar.f18712a) {
            List topics = getTopicsResponseA.getTopics();
            if (topics.isEmpty()) {
                IAlog.a("Topic results returned empty", new Object[0]);
            } else {
                bVar.f18717f = new ArrayList();
                for (int i10 = 0; i10 < topics.size(); i10++) {
                    IAlog.a("Topic returned %s", i.a(topics.get(i10)).toString());
                    bVar.f18717f.add(i.a(topics.get(i10)));
                }
            }
        }
        if (this.f18711a.f18713b && IAConfigManager.c()) {
            b bVar2 = this.f18711a;
            List encryptedTopics = getTopicsResponseA.getEncryptedTopics();
            bVar2.getClass();
            if (encryptedTopics.isEmpty()) {
                IAlog.a("EncryptedTopic results returned empty", new Object[0]);
                return;
            }
            bVar2.f18716e = new ArrayList();
            for (int i11 = 0; i11 < encryptedTopics.size(); i11++) {
                IAlog.a("EncryptedTopic returned %s", o1.a.a(encryptedTopics.get(i11)).toString());
                bVar2.f18716e.add(o1.a.a(encryptedTopics.get(i11)));
            }
        }
    }
}
