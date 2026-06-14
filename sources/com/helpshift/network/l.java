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
public class l extends c {
    public l(j jVar, String str) {
        super(jVar, str);
    }

    private String c(Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : NetworkUtils.cleanDataForNetworkBody(map).entrySet()) {
            try {
                arrayList.add(entry.getKey() + C3411b4.j.f36696b + URLEncoder.encode(entry.getValue(), "UTF-8"));
            } catch (UnsupportedEncodingException e10) {
                throw HSRootApiException.wrap(e10, NetworkException.UNSUPPORTED_ENCODING_EXCEPTION);
            }
        }
        return Utils.join(C3411b4.j.f36698c, arrayList);
    }

    @Override // com.helpshift.network.c
    HSRequest a(h hVar) {
        return new HSRequest(HSRequest.Method.PUT, b(), hVar.f31051a, c(hVar.f31052b), 5000);
    }
}
