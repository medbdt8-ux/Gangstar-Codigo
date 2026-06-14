package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class kb {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f2929 = {'J', 46906, 28317, 9845, 56817, 38265, 19487, 947, 47931, 'E', 46875, 28320, 9812, 56790, 38189, 19456, 958, 47908, 29400, 10878, 57826, 39064, 20540, 2000, 48960, 30384, 11667, 58641, 40100, 21594, '.', 46919, 28412, 9747, 56784, 38271, 19459, 945, 47915, 29392, 10862, 57830, 39048, 20604, 658, 2875, 8540, 'u', 'E', 46875, 28320, 9812, 56790, 38189, 19477, 941, 47917, 29392, 10862, 57834, 39042, 20530, 1950, 48971, 30449, 11658, 58646, 40095, 21595, 3048, 50021, 31239, 12792, 59691, 41177, 22652, 3858};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f2930 = -8705011375672150167L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2931 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2932;

    public interface a<T> {
        /* JADX INFO: renamed from: ﻛ */
        T mo5126(JSONArray jSONArray, int i10);
    }

    public interface e<T> {
        /* JADX INFO: renamed from: ﾒ */
        T mo5125(JSONObject jSONObject, String str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7426(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f2929[i10 + i12]) ^ (((long) i12) * f2930)) ^ ((long) c10));
                        d.f1647 = i12 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m7427(JSONArray jSONArray, int i10, int i11) throws JSONException {
        String strM7439 = m7439(jSONArray.opt(i10), i11);
        if (strM7439 != null) {
            int i12 = f2932 + 99;
            f2931 = i12 % 128;
            int i13 = i12 % 2;
            jSONArray.put(i10, strM7439);
            if (i13 == 0) {
                int i14 = 72 / 0;
            }
            f2931 = (f2932 + 83) % 128;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m7433(JSONObject jSONObject, JSONObject jSONObject2, boolean z10) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        f2931 = (f2932 + 91) % 128;
        while (itKeys.hasNext()) {
            f2932 = (f2931 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
            String next = itKeys.next();
            try {
                jSONObject.put(next, jSONObject2.opt(next));
            } catch (JSONException unused) {
            }
        }
        if (z10) {
            jSONObject.remove(ii.f2538);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static JSONObject m7436(JSONObject jSONObject) {
        int i10 = f2932 + 71;
        f2931 = i10 % 128;
        int i11 = i10 % 2;
        return m7442(jSONObject, false);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static JSONObject m7442(JSONObject jSONObject, boolean z10) {
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                if (z10) {
                    f2932 = (f2931 + 59) % 128;
                    jSONObject2.remove(ii.f2538);
                }
                f2932 = (f2931 + 91) % 128;
                return jSONObject2;
            } catch (JSONException unused) {
            }
        }
        return new JSONObject();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m7438(JSONObject jSONObject, JSONObject jSONObject2) {
        f2932 = (f2931 + 67) % 128;
        m7433(jSONObject, jSONObject2, false);
        f2932 = (f2931 + 65) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static List<String> m7434(JSONArray jSONArray) {
        int i10 = f2932;
        int i11 = i10 + 91;
        f2931 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        if (jSONArray == null) {
            int i12 = i10 + 15;
            f2931 = i12 % 128;
            if (i12 % 2 != 0) {
                return null;
            }
            throw null;
        }
        return m7428(jSONArray);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static List<String> m7440(JSONObject jSONObject, String str, List<String> list) {
        int i10 = f2931 + 51;
        f2932 = i10 % 128;
        if (i10 % 2 == 0) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray == null) {
                f2931 = (f2932 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
                return list;
            }
            List<String> listM7434 = m7434(jSONArrayOptJSONArray);
            int i11 = f2932 + 93;
            f2931 = i11 % 128;
            if (i11 % 2 != 0) {
                return listM7434;
            }
            throw null;
        }
        jSONObject.optJSONArray(str);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static <T> List<T> m7428(JSONArray jSONArray) {
        List<T> listM7435 = m7435(jSONArray, new a<T>() { // from class: com.ironsource.adqualitysdk.sdk.i.kb.2
            @Override // com.ironsource.adqualitysdk.sdk.i.kb.a
            /* JADX INFO: renamed from: ﻛ */
            public final T mo5126(JSONArray jSONArray2, int i10) {
                return (T) jSONArray2.opt(i10);
            }
        });
        int i10 = f2932 + 61;
        f2931 = i10 % 128;
        if (i10 % 2 != 0) {
            return listM7435;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static <T> List<T> m7435(JSONArray jSONArray, a<T> aVar) {
        if (jSONArray == null) {
            f2932 = (f2931 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
            return null;
        }
        ArrayList arrayList = new ArrayList();
        f2932 = (f2931 + 85) % 128;
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            T tMo5126 = aVar.mo5126(jSONArray, i10);
            if (tMo5126 != null) {
                f2931 = (f2932 + 33) % 128;
                arrayList.add(tMo5126);
            }
        }
        f2932 = (f2931 + 9) % 128;
        return arrayList;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m7432(JSONObject jSONObject, int i10, List<String> list) {
        int i11 = f2931 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f2932 = i11 % 128;
        try {
            if (i11 % 2 == 0) {
                JSONArray jSONArrayNames = jSONObject.names();
                if (jSONArrayNames != null) {
                    f2931 = (f2932 + 99) % 128;
                    int i12 = 0;
                    while (i12 < jSONArrayNames.length()) {
                        String strOptString = jSONArrayNames.optString(i12);
                        if (list != null) {
                            f2931 = (f2932 + 71) % 128;
                            if (!list.contains(strOptString)) {
                                m7437(jSONObject, strOptString, i10);
                            }
                        } else {
                            m7437(jSONObject, strOptString, i10);
                        }
                        i12++;
                        f2931 = (f2932 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
                    }
                    return;
                }
                return;
            }
            jSONObject.names();
            throw null;
        } catch (JSONException e10) {
            k.m7410(m7426(KeyEvent.normalizeMetaState(0), (char) Color.argb(0, 0, 0, 0), 10 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), m7426(9 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), Process.getGidForName("") + 22).intern(), e10);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m7443(JSONObject jSONObject, int i10) {
        f2931 = (f2932 + 69) % 128;
        m7432(jSONObject, i10, (List<String>) null);
        int i11 = f2931 + 97;
        f2932 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7439(Object obj, int i10) throws JSONException {
        int i11 = f2931 + 15;
        int i12 = i11 % 128;
        f2932 = i12;
        if (i11 % 2 == 0) {
            if (obj instanceof JSONObject) {
                m7443((JSONObject) obj, i10);
                f2931 = (f2932 + 63) % 128;
            } else if (obj instanceof JSONArray) {
                f2931 = (i12 + 53) % 128;
                m7431((JSONArray) obj, i10);
                f2932 = (f2931 + 67) % 128;
            } else if (obj instanceof String) {
                f2931 = (i12 + 45) % 128;
                String str = (String) obj;
                if (str.length() <= i10) {
                    return str;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str.substring(0, i10));
                sb2.append(m7426(30 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), 14 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern());
                return sb2.toString();
            }
            return null;
        }
        boolean z10 = obj instanceof JSONObject;
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m7437(JSONObject jSONObject, String str, int i10) throws JSONException {
        String strM7439 = m7439(jSONObject.opt(str), i10);
        if (strM7439 != null) {
            f2931 = (f2932 + 97) % 128;
            if (strM7439.equals("")) {
                f2931 = (f2932 + 17) % 128;
                strM7439 = null;
            }
            jSONObject.put(str, strM7439);
        }
        int i11 = f2932 + 81;
        f2931 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 32 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m7431(JSONArray jSONArray, int i10) throws JSONException {
        int i11 = 0;
        while (i11 < jSONArray.length()) {
            int i12 = f2931 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f2932 = i12 % 128;
            if (i12 % 2 != 0) {
                m7427(jSONArray, i11, i10);
                i11 += 57;
            } else {
                m7427(jSONArray, i11, i10);
                i11++;
            }
            f2931 = (f2932 + 73) % 128;
        }
        f2931 = (f2932 + 95) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Map<String, String> m7429(JSONObject jSONObject) {
        Map<String, String> mapM7441 = m7441(jSONObject, new e<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.kb.3
            @Override // com.ironsource.adqualitysdk.sdk.i.kb.e
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ String mo5125(JSONObject jSONObject2, String str) {
                return jSONObject2.optString(str, null);
            }
        });
        f2931 = (f2932 + 77) % 128;
        return mapM7441;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static JSONObject m7430(int i10, int i11, long j10, long j11) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (j10 > -1) {
                f2931 = (f2932 + 33) % 128;
                jSONObject.put(m7426(KeyEvent.getDeadChar(0, 0) + 44, (char) (Color.green(0) + 746), (ViewConfiguration.getEdgeSlop() >> 16) + 1).intern(), i10);
                jSONObject.put(m7426(44 - ExpandableListView.getPackedPositionChild(0L), (char) (2882 - Color.argb(0, 0, 0, 0)), 1 - Color.blue(0)).intern(), i11);
                jSONObject.put(m7426(46 - View.combineMeasuredStates(0, 0), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 8487), 1 - (ViewConfiguration.getTouchSlop() >> 8)).intern(), j10);
                jSONObject.put(m7426(47 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (Process.myPid() >> 22), KeyEvent.getDeadChar(0, 0) + 1).intern(), j11);
            } else {
                jSONObject.put(m7426(ExpandableListView.getPackedPositionChild(0L) + 45, (char) (745 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1).intern(), -1);
                jSONObject.put(m7426(45 - Color.blue(0), (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 2882), 1 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), -1);
                jSONObject.put(m7426(TextUtils.getOffsetBefore("", 0) + 46, (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 8487), -TextUtils.lastIndexOf("", '0', 0)).intern(), -1);
                jSONObject.put(m7426((ViewConfiguration.getTapTimeout() >> 16) + 47, (char) View.resolveSizeAndState(0, 0, 0), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), -1);
            }
        } catch (JSONException e10) {
            k.m7410(m7426(TextUtils.indexOf("", "", 0, 0), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), KeyEvent.keyCodeFromString("") + 9).intern(), m7426(Color.blue(0) + 48, (char) (AndroidCharacter.getMirror('0') - '0'), 28 - TextUtils.lastIndexOf("", '0')).intern(), e10);
        }
        int i12 = f2932 + 17;
        f2931 = i12 % 128;
        if (i12 % 2 != 0) {
            return jSONObject;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static <T> Map<String, T> m7441(JSONObject jSONObject, e<T> eVar) {
        int i10 = f2931 + 81;
        f2932 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            int i11 = f2932 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
            f2931 = i11 % 128;
            if (i11 % 2 == 0) {
                String next = itKeys.next();
                map.put(next, eVar.mo5125(jSONObject, next));
                int i12 = 84 / 0;
            } else {
                String next2 = itKeys.next();
                map.put(next2, eVar.mo5125(jSONObject, next2));
            }
        }
        return map;
    }
}
