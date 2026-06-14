package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.mbsignalcommon.mapping.b;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class h implements b, Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Pattern f43698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f43699b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f43701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected WindVaneWebView f43702e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f43700c = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Handler f43703f = new Handler(Looper.getMainLooper(), this);

    public h(Context context) {
        this.f43701d = context;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.b
    public void a(WindVaneWebView windVaneWebView) {
        this.f43702e = windVaneWebView;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.b
    public boolean b(String str) {
        if (!i.f(str)) {
            return false;
        }
        a(i.c(str));
        d(str);
        return true;
    }

    public a c(String str) {
        if (str == null) {
            return null;
        }
        a aVarA = com.mbridge.msdk.mbsignalcommon.mraid.c.a(this.f43702e, str);
        if (aVarA != null) {
            aVarA.f43672b = this.f43702e;
            return aVarA;
        }
        Matcher matcher = this.f43698a.matcher(str);
        if (matcher.matches()) {
            a aVar = new a();
            int iGroupCount = matcher.groupCount();
            if (iGroupCount >= 5) {
                aVar.f43676f = matcher.group(5);
            }
            if (iGroupCount >= 3) {
                aVar.f43674d = matcher.group(1);
                aVar.f43677g = matcher.group(2);
                String strGroup = matcher.group(3);
                aVar.f43675e = strGroup;
                HashMap<String, String> map = com.mbridge.msdk.mbsignalcommon.base.e.f43573k;
                if (map != null && map.containsKey(strGroup)) {
                    aVar.f43675e = com.mbridge.msdk.mbsignalcommon.base.e.f43573k.get(aVar.f43675e);
                }
                aVar.f43672b = this.f43702e;
                return aVar;
            }
        }
        return null;
    }

    public void d(String str) {
        this.f43699b = str;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        a aVar = (a) message.obj;
        if (aVar == null) {
            return false;
        }
        try {
            if (message.what == 1) {
                Object obj = aVar.f43673c;
                b.C0525b c0525b = aVar.f43671a;
                if (c0525b != null && obj != null) {
                    c0525b.a(obj, aVar, TextUtils.isEmpty(aVar.f43676f) ? JsonUtils.EMPTY_JSON : aVar.f43676f);
                }
                return true;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return false;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.b
    public void a(String str) {
        a aVarC;
        if (TextUtils.isEmpty(str) || (aVarC = c(str)) == null) {
            return;
        }
        a(aVarC);
    }

    protected void a(a aVar) {
        WindVaneWebView windVaneWebView = aVar.f43672b;
        Object jsObject = windVaneWebView == null ? null : windVaneWebView.getJsObject(aVar.f43674d);
        if (jsObject == null) {
            return;
        }
        try {
            b.C0525b c0525bA = com.mbridge.msdk.mbsignalcommon.mapping.b.a(this.f43701d.getClassLoader(), jsObject.getClass().getName()).a(aVar.f43675e, Object.class, String.class);
            c0525bA.a();
            if (jsObject instanceof g) {
                aVar.f43671a = c0525bA;
                aVar.f43673c = jsObject;
                a(1, aVar);
            }
        } catch (com.mbridge.msdk.mbsignalcommon.mapping.a e10) {
            e10.printStackTrace();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    protected void a(int i10, a aVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i10;
        messageObtain.obj = aVar;
        this.f43703f.sendMessage(messageObtain);
    }

    public void a(Pattern pattern) {
        this.f43698a = pattern;
    }
}
