package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import com.mbridge.msdk.interstitial.signalcommon.interstitial;
import com.mbridge.msdk.mbsignalcommon.communication.BannerSignalPlugin;
import com.mbridge.msdk.mbsignalcommon.mraid.MraidSignalCommunication;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebGLCheckSignal;
import com.mbridge.msdk.splash.signal.SplashSignal;
import com.mbridge.msdk.video.signal.communication.RewardSignal;
import com.mbridge.msdk.video.signal.communication.VideoCommunication;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static HashMap<String, Class> f43690d = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f43691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f43692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WindVaneWebView f43693c;

    public e(Context context, WindVaneWebView windVaneWebView) {
        this.f43691a = context;
        this.f43693c = windVaneWebView;
        a();
    }

    public void a(Context context) {
        this.f43691a = context;
    }

    public void a(Object obj) {
        this.f43692b = obj;
    }

    private Object a(String str, WindVaneWebView windVaneWebView, Context context) {
        Class cls = f43690d.get(str);
        if (cls == null) {
            return null;
        }
        try {
            if (!g.class.isAssignableFrom(cls)) {
                return null;
            }
            g gVar = (g) cls.newInstance();
            gVar.initialize(context, windVaneWebView);
            gVar.initialize(this.f43692b, windVaneWebView);
            return gVar;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public void a(String str, Class cls) {
        if (f43690d == null) {
            f43690d = new HashMap<>();
        }
        f43690d.put(str, cls);
    }

    public Object a(String str) {
        if (f43690d == null) {
            f43690d = new HashMap<>();
        }
        return a(str, this.f43693c, this.f43691a);
    }

    public void a() {
        try {
            int i10 = interstitial.f43077i;
            a(com.mbridge.msdk.mbsignalcommon.base.e.f43563a, interstitial.class);
        } catch (ClassNotFoundException unused) {
        }
        try {
            int i11 = RewardSignal.f46668i;
            a(com.mbridge.msdk.mbsignalcommon.base.e.f43564b, RewardSignal.class);
        } catch (ClassNotFoundException unused2) {
        }
        try {
            int i12 = VideoCommunication.f46694j;
            a(com.mbridge.msdk.mbsignalcommon.base.e.f43565c, VideoCommunication.class);
        } catch (ClassNotFoundException unused3) {
        }
        try {
            int i13 = MraidSignalCommunication.f43634h;
            a(com.mbridge.msdk.mbsignalcommon.base.e.f43567e, MraidSignalCommunication.class);
        } catch (ClassNotFoundException unused4) {
        }
        try {
            int i14 = BannerSignalPlugin.f43622i;
            a(com.mbridge.msdk.mbsignalcommon.base.e.f43568f, BannerSignalPlugin.class);
        } catch (ClassNotFoundException unused5) {
        }
        try {
            int i15 = SplashSignal.f44748i;
            a(com.mbridge.msdk.mbsignalcommon.base.e.f43569g, SplashSignal.class);
        } catch (ClassNotFoundException unused6) {
        }
        try {
            int i16 = WebGLCheckSignal.f43646g;
            a(com.mbridge.msdk.mbsignalcommon.base.e.f43570h, WebGLCheckSignal.class);
        } catch (ClassNotFoundException unused7) {
        }
        try {
            if (com.mbridge.msdk.util.b.a()) {
                Class<?> cls = Class.forName("com.mbridge.msdk.mbsignalcommon.confirmation.bridge.ConfirmationJsBridgePlugin");
                a(cls.getSimpleName(), cls);
            }
        } catch (Exception unused8) {
        }
    }
}
