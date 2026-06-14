package com.helpshift.network;

import com.helpshift.network.HSRequest;
import com.helpshift.network.exception.HSRootApiException;
import com.helpshift.network.exception.NetworkException;
import com.helpshift.util.Utils;
import com.ironsource.C3411b4;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class b extends c implements g {
    public b(j jVar, String str) {
        super(jVar, str);
    }

    private String c(Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            try {
                arrayList.add(((String) entry.getKey()) + C3411b4.j.f36696b + URLEncoder.encode((String) entry.getValue(), "UTF-8"));
            } catch (UnsupportedEncodingException e10) {
                throw HSRootApiException.wrap(e10, NetworkException.UNSUPPORTED_ENCODING_EXCEPTION);
            }
        }
        return Utils.join(C3411b4.j.f36698c, arrayList);
    }

    @Override // com.helpshift.network.c
    HSRequest a(h hVar) {
        return new HSRequest(HSRequest.Method.GET, b() + "?" + c(hVar.f31052b), hVar.f31051a, "", 5000);
    }
}
