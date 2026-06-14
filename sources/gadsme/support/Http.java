package gadsme.support;

import android.util.Base64;
import android.util.Log;
import gadsme.bind.Support;
import gadsme.support.http.HttpRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class Http {
    public static void download(Map<String, Object> map, String str, final Support.Func1<String, Void> func1) {
        new HttpRequest(map, str, new HttpRequest.Listener() { // from class: gadsme.support.Http.2
            @Override // gadsme.support.http.HttpRequest.Listener
            public void onComplete(int i10, String str2, String str3, byte[] bArr, String str4, Map<String, String> map2) {
                if (i10 >= 400) {
                    Log.e("GADSME", i10 + " / " + str2);
                }
                func1.run(str4);
            }
        }).execute();
    }

    public static void sendHttpRequest(Map<String, Object> map, final Support.Func1<Map<String, Object>, Void> func1) {
        new HttpRequest(map, null, new HttpRequest.Listener() { // from class: gadsme.support.Http.1
            @Override // gadsme.support.http.HttpRequest.Listener
            public void onComplete(int i10, String str, String str2, byte[] bArr, String str3, Map<String, String> map2) {
                HashMap map3 = new HashMap();
                map3.put("status", Integer.valueOf(i10));
                if (i10 >= 400) {
                    map3.put("error", str);
                }
                map3.put("content", str2);
                map3.put("binaryContent", bArr != null ? Base64.encodeToString(bArr, 2) : null);
                map3.put("headers", map2);
                func1.run(map3);
            }
        }).execute();
    }
}
