package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.ExpandableListView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class js {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f2858 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f2859 = 15833;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f2860 = 33297;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f2861 = 60262;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f2862 = 42045;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2863;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m7314(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (n.f2972) {
            try {
                char[] cArr2 = new char[cArr.length];
                n.f2971 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i11 = n.f2971;
                    if (i11 < cArr.length) {
                        cArr3[0] = cArr[i11];
                        cArr3[1] = cArr[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr3[1];
                            char c11 = cArr3[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2861)) ^ ((c11 >>> 5) + f2860)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2859) ^ ((c12 + i12) ^ ((c12 << 4) + f2862))));
                            i12 -= 40503;
                        }
                        int i14 = n.f2971;
                        cArr2[i14] = cArr3[0];
                        cArr2[i14 + 1] = cArr3[1];
                        n.f2971 = i14 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static JSONObject m7315(String str, at atVar, boolean z10, ar arVar) {
        JSONObject jSONObject = new JSONObject();
        if (z10) {
            f2863 = (f2858 + 97) % 128;
            try {
                jSONObject.put(m7314("ꨈ꒵", 1 - TextUtils.lastIndexOf("", '0')).intern(), true);
            } catch (JSONException e10) {
                k.m7410(m7314("帋ʳ䰔ꇇ鯠▩嗓铬\ue6ffʸ\ue751蟃뛇יִ幑⭋쩩녜幑⭋⹝ﶪ↼蓰\udc5d㸸", 26 - ExpandableListView.getPackedPositionGroup(0L)).intern(), m7314("\uf8d9듪筆⭅輺ꏫ䃥ꌼ纝꼖䐀흠ฤ䔲煚᫅胸墵∊ᤀ棊ᯊ\uec80䬽东辻㔣\udcbf臄늴\u0dd7\u0a5d집턴矋닅樖宾錏\u1943ﶜᴭ\ueffbᢃ㓶箐㪾ᘵ嚓\uf461\ue1be\ue294", 51 - TextUtils.indexOf("", "", 0, 0)).intern(), e10);
            }
        }
        if (arVar.m5135()) {
            f2858 = (f2863 + 11) % 128;
            jSONObject.put(m7314("둆䗭즸퇓炸퓊", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 4).intern(), true);
            f2863 = (f2858 + 99) % 128;
        }
        jSONObject.put(m7314("៷¹\uf66e路", KeyEvent.getDeadChar(0, 0) + 4).intern(), str);
        kb.m7438(jSONObject, atVar.m5217());
        kb.m7438(jSONObject, atVar.m5219());
        return jSONObject;
    }
}
