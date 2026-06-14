package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.kb;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class du {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1862 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static byte[] f1863 = {-69, -87, -128, -92, -69, 66, 98, 90, -52, 35, 106, 124, 107, 116, 103, -78, 38, 102, 122, 109, 126, -114, 110, -49, 21, -128, 98, 127, -110, -66, 112, 55, -23, 56, -31, -52, -59, -115, -19, -123, 64, 46, -126, -21, 123, 68, 37, -112, -7, 74, -56, 35, -32, -42, 118, -31, -38, -33, 116, 42, 35, -38, 104, -37, 112, -33, 50, -49, -90, 101, 117, 87, 78, 80, 100, 97, 0, -74, 101, 65, 16, -73, 101, 76, 91, 106, 106, 84, 95, 67, 19};

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static short[] f1864 = null;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1865 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1866 = -1504325395;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1867 = 73;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1868 = 1559863454;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f1869;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private fo f1870;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String[] f1871;

    public du(String str, String str2, JSONObject jSONObject) {
        this.f1869 = dy.m6705(str2);
        List listM7435 = kb.m7435(jSONObject.optJSONArray(m6697((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1559863455, (short) (24 - AndroidCharacter.getMirror('0')), 1504325491 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (byte) ((-99) - Color.blue(0)), (-73) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern()), new kb.a<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.du.5
            @Override // com.ironsource.adqualitysdk.sdk.i.kb.a
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ String mo5126(JSONArray jSONArray, int i10) {
                return dy.m6705(jSONArray.optString(i10));
            }
        });
        String[] strArr = new String[listM7435.size()];
        this.f1871 = strArr;
        listM7435.toArray(strArr);
        try {
            this.f1870 = new dr(str, str2).m6676(dt.m6695(str, str2, jSONObject.optString(m6697((-1559863449) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (short) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) - 92), 1504325493 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (byte) ((-13) - Color.argb(0, 0, 0, 0)), (-74) - Drawable.resolveOpacity(0, 0)).intern())));
        } catch (Throwable th) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6697((-1559863446) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (short) (14 - (Process.myPid() >> 22)), ExpandableListView.getPackedPositionGroup(0L) + 1504325464, (byte) (View.combineMeasuredStates(0, 0) - 115), (ViewConfiguration.getTouchSlop() >> 8) - 74).intern());
            sb2.append(this.f1869);
            co.m6212(str, sb2.toString(), th);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Map<String, Object> m6696(cq cqVar, List<Object> list, List<String> list2) {
        f1862 = (f1865 + 33) % 128;
        if (list.size() == list2.size()) {
            HashMap map = new HashMap();
            for (int i10 = 0; i10 < list.size(); i10++) {
                map.put(list2.get(i10), list.get(i10));
            }
            return map;
        }
        String strM6274 = cqVar.m6274();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1869);
        sb2.append(m6697(ExpandableListView.getPackedPositionChild(0L) - 1559863403, (short) (92 - TextUtils.getCapsMode("", 0, 0)), 1504325427 - Drawable.resolveOpacity(0, 0), (byte) ((-61) - View.MeasureSpec.getSize(0)), TextUtils.getTrimmedLength("") - 74).intern());
        sb2.append(list2.size());
        sb2.append(m6697(Color.green(0) - 1559863387, (short) ((-92) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 1504325427 - (ViewConfiguration.getEdgeSlop() >> 16), (byte) (Color.red(0) - 10), (-74) - TextUtils.indexOf("", "", 0)).intern());
        sb2.append(list.size());
        co.m6212(strM6274, sb2.toString(), null);
        int i11 = f1865 + 91;
        f1862 = i11 % 128;
        if (i11 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6697(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f1867;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f1863;
                    i14 = bArr != null ? (byte) (bArr[f1868 + i10] + i13) : (short) (f1864[f1868 + i10] + i13);
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f1868 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f1866);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f1863;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f1864;
                            int i17 = o.f2975;
                            o.f2975 = i17 - 1;
                            o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                        }
                        sb2.append(o.f2976);
                        o.f2978 = o.f2976;
                        o.f2974++;
                    }
                }
                string = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m6698() {
        int i10 = f1865;
        String str = this.f1869;
        int i11 = i10 + 77;
        f1862 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 6 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final dq m6699(ds dsVar, cq cqVar, List<Object> list) {
        ds dsVar2 = new ds(m6696(cqVar, list, Arrays.asList(this.f1871)), dsVar.m6685());
        fo foVar = this.f1870;
        if (foVar != null) {
            f1862 = (f1865 + 63) % 128;
            dq dqVarMo6772 = foVar.mo6772(dsVar2, cqVar);
            f1865 = (f1862 + 85) % 128;
            return dqVarMo6772;
        }
        String strM6274 = cqVar.m6274();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6697((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1559863426, (short) (KeyEvent.getDeadChar(0, 0) + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1504325472, (byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 89), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 74).intern());
        sb2.append(this.f1869);
        sb2.append(m6697(TextUtils.getOffsetBefore("", 0) - 1559863418, (short) ((ViewConfiguration.getEdgeSlop() >> 16) + 69), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1504325426, (byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) - 57), TextUtils.indexOf((CharSequence) "", '0') - 73).intern());
        co.m6212(strM6274, sb2.toString(), null);
        return null;
    }
}
