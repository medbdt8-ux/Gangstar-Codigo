package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import androidx.compose.material.MenuKt;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ironsource.adqualitysdk.sdk.i.jm;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class cq {

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private static int f1386 = 1;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static int f1387;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private JSONObject f1393;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private x f1394;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private cn f1395;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private jo f1396;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private ji f1397 = null;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private ch f1398;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private dc f1399;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private bg f1400;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private hr f1401;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private ds f1402;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static char[] f1391 = {58259, 60188, 62172, 63878, 49493, 51260, 55248, 57005, 42573, 44496, 46210, 48221, 35588, 37623, 39348, 24955, 26735, 30608, 32607, 17920, 19925, 21680, 23664, 11045, 13032, 14915, 276, '/', 2902, 985, 6673, 4436, 10625, 8363, 16160, 13929, 20150, 17674, 23639, 21650, 25565, 31276, 28963, 35262, 32997, 40782, 38797, 44751, 42323, 48225, 46256, 50164, 55869, 53969, 59779, 13011, 14964, 9136, 10490, 'w', 2257, 4382, 6732, 8847, 11247, 36372, 34493, 40821, 37915, 44282, 42382, 47696, 45838, 63867, 61894, 59452, 58203, 56223, 54005, 52489, 50302, 48315, 46865, 44633, 42684, 37339, 34863, 33647, 13345, 15494, 9538, 11784, 5876, 8099, 'f', 2348, 29156, 31329, 25350, 27602, 23698, 'j', 2251, 4388, 6727, 8873, 11254, 13370, 15725, 17827, 19980, 3515, 1324, 7401, 6051, 12139, 9792, 45277, 47207, 41400, 43738, 37437, 39753, 33929, 'a', 2267, 4356, 6779, 8852, 11257, 13348, 15725, 52748, 50819, 57163, 54286, 60635, 58865, 64122, 62259, 35820, 32848, 39181, 37320, 42631, 49014, 46201, 19680, 17834, 23045, 21145, 27531, 24666, 31038, 29175, 1761, 8038, 6099, 11411, 9540, 14858, 13029, 'a', 2268, 4399, 6732, 8841, 11243, 13344, 15716, 17825, 19969, 22357, 24460};

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static long f1390 = -6608979786421696328L;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static char f1389 = 46647;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static char f1388 = 5974;

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private static char f1385 = 35793;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static char f1392 = 62621;

    class a<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cq$a$1, reason: invalid class name */
        final class AnonymousClass1 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ r f1475;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ Object f1476;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f1477;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ Object f1478;

            AnonymousClass1(r rVar, JSONObject jSONObject, Object obj, Object obj2) {
                this.f1475 = rVar;
                this.f1477 = jSONObject;
                this.f1476 = obj;
                this.f1478 = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                this.f1475.mo6289(this.f1477, this.f1476, this.f1478);
            }
        }
    }

    class b<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cq$b$3, reason: invalid class name */
        final class AnonymousClass3 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ r f1479;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f1480;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ Object f1481;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ Object f1482;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ Object f1483;

            AnonymousClass3(r rVar, JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                this.f1479 = rVar;
                this.f1480 = jSONObject;
                this.f1483 = obj;
                this.f1482 = obj2;
                this.f1481 = obj3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                this.f1479.mo6294(this.f1480, this.f1483, this.f1482, this.f1481);
            }
        }
    }

    class c<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cq$c$2, reason: invalid class name */
        final class AnonymousClass2 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ Object f1484;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f1485;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ Object f1486;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ r f1487;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ Object f1488;

            AnonymousClass2(r rVar, JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                this.f1487 = rVar;
                this.f1485 = jSONObject;
                this.f1488 = obj;
                this.f1484 = obj2;
                this.f1486 = obj3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                this.f1487.mo6299(this.f1485, this.f1488, this.f1484, this.f1486);
            }
        }
    }

    class d<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cq$d$1, reason: invalid class name */
        final class AnonymousClass1 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ r f1489;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f1490;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ Object f1491;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ Object f1492;

            AnonymousClass1(r rVar, JSONObject jSONObject, Object obj, Object obj2) {
                this.f1489 = rVar;
                this.f1490 = jSONObject;
                this.f1492 = obj;
                this.f1491 = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                this.f1489.mo4855(this.f1490, this.f1492, this.f1491);
            }
        }
    }

    class e<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cq$e$3, reason: invalid class name */
        final class AnonymousClass3 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ Object f1493;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ r f1494;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f1495;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ Object f1496;

            AnonymousClass3(r rVar, JSONObject jSONObject, Object obj, Object obj2) {
                this.f1494 = rVar;
                this.f1495 = jSONObject;
                this.f1493 = obj;
                this.f1496 = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                this.f1494.mo4857(this.f1495, this.f1493, this.f1496);
            }
        }
    }

    class g<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cq$g$2, reason: invalid class name */
        final class AnonymousClass2 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ Object f1497;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f1498;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ r f1499;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ Object f1500;

            AnonymousClass2(r rVar, JSONObject jSONObject, Object obj, Object obj2) {
                this.f1499 = rVar;
                this.f1498 = jSONObject;
                this.f1500 = obj;
                this.f1497 = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                this.f1499.mo6293(this.f1498, this.f1500, this.f1497);
            }
        }
    }

    class i<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cq$i$2, reason: invalid class name */
        final class AnonymousClass2 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ Object f1501;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ Object f1502;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ r f1503;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f1504;

            AnonymousClass2(r rVar, JSONObject jSONObject, Object obj, Object obj2) {
                this.f1503 = rVar;
                this.f1504 = jSONObject;
                this.f1502 = obj;
                this.f1501 = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                this.f1503.mo6297(this.f1504, this.f1502, this.f1501);
            }
        }
    }

    class j<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cq$j$1, reason: invalid class name */
        final class AnonymousClass1 extends it {

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private /* synthetic */ JSONObject f1505;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private /* synthetic */ Object f1506;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private /* synthetic */ Object f1507;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private /* synthetic */ r f1508;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private /* synthetic */ Object f1509;

            AnonymousClass1(r rVar, JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                this.f1508 = rVar;
                this.f1505 = jSONObject;
                this.f1506 = obj;
                this.f1507 = obj2;
                this.f1509 = obj3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                this.f1508.mo6290(this.f1505, this.f1506, this.f1507, this.f1509);
            }
        }
    }

    protected cq(cn cnVar, dc dcVar, bg bgVar, hr hrVar, ds dsVar) {
        this.f1401 = hrVar;
        ds dsVar2 = new ds(new HashMap(), dsVar, true);
        this.f1402 = dsVar2;
        dsVar2.m6687(m6279().m6903());
        dsVar.m6689(hrVar.m6902(), this);
        this.f1399 = dcVar;
        this.f1400 = bgVar;
        this.f1398 = m6227();
        this.f1395 = cnVar;
        this.f1394 = new x();
        m6236(m6254((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1, (char) (58306 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), ((byte) KeyEvent.getModifierMetaStateMask()) + 28).intern(), new ArrayList());
        m6230();
    }

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private ji m6225() {
        ji jiVar = new ji() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.1
            @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                cq cqVar = cq.this;
                cqVar.m6284(ii.f2507, cq.m6256(cqVar, activity, (Bundle) null));
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                cq cqVar = cq.this;
                cqVar.m6284(ii.f2506, cq.m6256(cqVar, activity, (Bundle) null));
            }
        };
        int i10 = f1387 + 101;
        f1386 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 79 / 0;
        }
        return jiVar;
    }

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private void m6226() {
        f1386 = (f1387 + 25) % 128;
        this.f1394.m7651();
        int i10 = f1386 + 97;
        f1387 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private ch m6227() {
        ch chVar = new ch() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.5
            @Override // com.ironsource.adqualitysdk.sdk.i.ch
            /* JADX INFO: renamed from: ｋ */
            public final void mo6132(final String str, final List<Object> list) {
                final boolean z10 = true;
                final boolean z11 = false;
                cq.m6258(cq.this, str, true, false, list);
                cq.m6265(cq.this, new io() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.5.4
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        cq.m6258(cq.this, str, false, z11, list);
                    }
                }, false);
                cq.m6265(cq.this, new io() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.5.4
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        cq.m6258(cq.this, str, false, z10, list);
                    }
                }, true);
            }
        };
        int i10 = f1387 + 45;
        f1386 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 87 / 0;
        }
        return chVar;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private dp m6228() {
        int i10 = f1387 + 21;
        f1386 = i10 % 128;
        if (i10 % 2 != 0) {
            return m6277().m6196();
        }
        m6277().m6196();
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private void m6229() {
        int i10 = f1386 + 13;
        f1387 = i10 % 128;
        if (i10 % 2 == 0) {
            this.f1394.m7648();
        } else {
            this.f1394.m7648();
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private void m6230() {
        int i10 = f1386 + 21;
        f1387 = i10 % 128;
        if (i10 % 2 != 0) {
            m6279().m6898().iterator();
            throw null;
        }
        for (Cdo cdo : m6279().m6898()) {
            f1386 = (f1387 + 75) % 128;
            if (m6262(cdo)) {
                int i11 = f1387 + 83;
                f1386 = i11 % 128;
                int i12 = i11 % 2;
                m6246(cdo);
                if (i12 == 0) {
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private void m6231() {
        int i10 = f1387 + 81;
        f1386 = i10 % 128;
        if (i10 % 2 == 0) {
            this.f1394.m7645();
            int i11 = 86 / 0;
        } else {
            this.f1394.m7645();
        }
        f1386 = (f1387 + 33) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ ds m6242(cq cqVar) {
        int i10 = f1386;
        int i11 = i10 + 83;
        f1387 = i11 % 128;
        int i12 = i11 % 2;
        ds dsVar = cqVar.f1402;
        if (i12 != 0) {
            int i13 = 96 / 0;
        }
        f1387 = (i10 + 85) % 128;
        return dsVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m6256(cq cqVar, Activity activity, Bundle bundle) {
        int i10 = f1387 + 33;
        f1386 = i10 % 128;
        if (i10 % 2 == 0) {
            cqVar.m6237(activity, bundle);
            throw null;
        }
        JSONObject jSONObjectM6237 = cqVar.m6237(activity, bundle);
        f1387 = (f1386 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return jSONObjectM6237;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m6265(cq cqVar, io ioVar, boolean z10) {
        f1387 = (f1386 + 33) % 128;
        cqVar.m6259(ioVar, z10);
        f1387 = (f1386 + 95) % 128;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    protected final void m6269() {
        m6226();
        m6231();
        m6229();
        if (this.f1397 != null) {
            f1386 = (f1387 + 5) % 128;
            jg.m7241().m7245(this.f1397);
            this.f1397 = null;
        }
        jo joVar = this.f1396;
        if (joVar != null) {
            int i10 = f1386 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
            f1387 = i10 % 128;
            if (i10 % 2 != 0) {
                joVar.m7292();
                this.f1396 = null;
                throw null;
            }
            joVar.m7292();
            this.f1396 = null;
        }
        this.f1398 = null;
        int i11 = f1387 + 61;
        f1386 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 11 / 0;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final dc m6270() {
        int i10 = f1387 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        int i11 = i10 % 128;
        f1386 = i11;
        if (i10 % 2 == 0) {
            throw null;
        }
        dc dcVar = this.f1399;
        f1387 = (i11 + 51) % 128;
        return dcVar;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final ch m6271() {
        int i10 = (f1386 + 17) % 128;
        f1387 = i10;
        ch chVar = this.f1398;
        int i11 = i10 + 49;
        f1386 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 94 / 0;
        }
        return chVar;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final ds m6272() {
        int i10 = f1387 + 49;
        int i11 = i10 % 128;
        f1386 = i11;
        if (i10 % 2 == 0) {
            throw null;
        }
        ds dsVar = this.f1402;
        int i12 = i11 + 93;
        f1387 = i12 % 128;
        if (i12 % 2 == 0) {
            return dsVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final JSONObject m6273() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ii.f2541, m6277().m6208());
            jSONObject.put(ii.f2499, m6277().m6201());
            jSONObject.put(ii.f2498, m6277().m6207());
        } catch (JSONException e10) {
            String strIntern = m6255("ာ뾜앤৳臱벜㡒븊瀴䂶\u137dẢ㱚梿ኤ∩", View.resolveSize(0, 0) + 16).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6254(28 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (ImageFormat.getBitsPerPixel(0) + 2836), 27 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern());
            sb2.append(e10.getLocalizedMessage());
            k.m7411(strIntern, sb2.toString());
        }
        int i10 = f1387 + 47;
        f1386 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 0 / 0;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final String m6274() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6277().m6205());
        sb2.append(m6254(27 - ExpandableListView.getPackedPositionType(0L), (char) Color.argb(0, 0, 0, 0), 1 - TextUtils.indexOf("", "", 0, 0)).intern());
        sb2.append(m6279().m6902());
        String string = sb2.toString();
        int i10 = f1387 + 85;
        f1386 = i10 % 128;
        if (i10 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m6276(JSONObject jSONObject) {
        f1387 = (f1386 + 51) % 128;
        this.f1393 = kb.m7442(jSONObject, true);
        f1386 = (f1387 + 109) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final cn m6277() {
        int i10 = f1386 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1387 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1395;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m6258(cq cqVar, String str, boolean z10, boolean z11, List list) {
        f1386 = (f1387 + 85) % 128;
        cqVar.m6239(str, z10, z11, list);
        f1386 = (f1387 + 79) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final bg m6275() {
        bg bgVar;
        int i10 = f1387 + 81;
        int i11 = i10 % 128;
        f1386 = i11;
        if (i10 % 2 == 0) {
            bgVar = this.f1400;
            int i12 = 22 / 0;
        } else {
            bgVar = this.f1400;
        }
        f1387 = (i11 + 73) % 128;
        return bgVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m6278(in inVar) {
        int i10 = f1387 + 67;
        f1386 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f1395.m6197().m5389(inVar);
        } else {
            this.f1395.m6197().m5389(inVar);
            int i11 = 21 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final hr m6279() {
        int i10 = (f1387 + 9) % 128;
        f1386 = i10;
        hr hrVar = this.f1401;
        int i11 = i10 + 37;
        f1387 = i11 % 128;
        if (i11 % 2 == 0) {
            return hrVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject m6283() {
        int i10 = f1387 + 71;
        f1386 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1393;
        }
        int i11 = 74 / 0;
        return this.f1393;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        r4 = m6281(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        if (r4 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        m6260(r0, r2, r1, new com.ironsource.adqualitysdk.sdk.i.cq.AnonymousClass7(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        r0 = m6274();
        r1 = new java.lang.StringBuilder();
        r1.append(m6255("拹\uecae箱䢶\ue3f0⬞浂狳셜\uf28a㋭\udbf5岒⦀팃蚂칒芑䝢Ⓚ携꠶", android.graphics.Color.blue(0) + 22).intern());
        r1.append(r6);
        r1.append(m6255("鬰ᖱ募鴅诽媨\udafa픝猃愄", 10 - android.view.View.MeasureSpec.getMode(0)).intern());
        com.ironsource.adqualitysdk.sdk.i.co.m6212(r0, r1.toString(), null);
        com.ironsource.adqualitysdk.sdk.i.cq.f1386 = (com.ironsource.adqualitysdk.sdk.i.cq.f1387 + com.vungle.ads.internal.protos.Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x008e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008f, code lost:
    
        m6240(r0, r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0092, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L11;
     */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m6235(com.ironsource.adqualitysdk.sdk.i.Cdo r6) {
        /*
            r5 = this;
            org.json.JSONObject r0 = r6.m6615()
            org.json.JSONObject r0 = r5.m6245(r0)
            if (r0 == 0) goto L92
            int r1 = com.ironsource.adqualitysdk.sdk.i.cq.f1386
            int r1 = r1 + 31
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.cq.f1387 = r2
            int r1 = r1 % 2
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L2b
            java.lang.String r6 = r6.m6617()
            com.ironsource.adqualitysdk.sdk.i.p r1 = r5.m6252(r2)
            com.ironsource.adqualitysdk.sdk.i.p r2 = r5.m6252(r3)
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 != 0) goto L8f
            goto L3d
        L2b:
            java.lang.String r6 = r6.m6617()
            com.ironsource.adqualitysdk.sdk.i.p r1 = r5.m6252(r2)
            com.ironsource.adqualitysdk.sdk.i.p r2 = r5.m6252(r3)
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 != 0) goto L8f
        L3d:
            com.ironsource.adqualitysdk.sdk.i.du r4 = r5.m6281(r6)
            if (r4 == 0) goto L4c
            com.ironsource.adqualitysdk.sdk.i.cq$7 r6 = new com.ironsource.adqualitysdk.sdk.i.cq$7
            r6.<init>()
            r5.m6260(r0, r2, r1, r6)
            return
        L4c:
            java.lang.String r0 = r5.m6274()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = android.graphics.Color.blue(r3)
            int r2 = r2 + 22
            java.lang.String r4 = "拹\uecae箱䢶\ue3f0⬞浂狳셜\uf28a㋭\udbf5岒⦀팃蚂칒芑䝢Ⓚ携꠶"
            java.lang.String r2 = m6255(r4, r2)
            java.lang.String r2 = r2.intern()
            r1.append(r2)
            r1.append(r6)
            int r6 = android.view.View.MeasureSpec.getMode(r3)
            int r6 = 10 - r6
            java.lang.String r2 = "鬰ᖱ募鴅诽媨\udafa픝猃愄"
            java.lang.String r6 = m6255(r2, r6)
            java.lang.String r6 = r6.intern()
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r1 = 0
            com.ironsource.adqualitysdk.sdk.i.co.m6212(r0, r6, r1)
            int r6 = com.ironsource.adqualitysdk.sdk.i.cq.f1387
            int r6 = r6 + 115
            int r6 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.cq.f1386 = r6
            return
        L8f:
            r5.m6240(r0, r2, r1)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cq.m6235(com.ironsource.adqualitysdk.sdk.i.do):void");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6238(Cdo cdo) {
        f1387 = (f1386 + 55) % 128;
        JSONObject jSONObjectM6245 = m6245(cdo.m6615());
        if (jSONObjectM6245 != null) {
            int i10 = f1386 + 47;
            f1387 = i10 % 128;
            m6241(jSONObjectM6245, i10 % 2 != 0 ? m6264(true) : m6264(false), m6264(true));
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m6246(Cdo cdo) {
        int i10 = f1387 + 69;
        f1386 = i10 % 128;
        if (i10 % 2 != 0) {
            String strM6613 = cdo.m6613();
            byte b10 = -1;
            switch (strM6613.hashCode()) {
                case -1825565413:
                    if (strM6613.equals(m6255("אַᖭ\uede9\udf76ં芍\uf0b7⟧瀴䂶綗㔾㓅䒣跭㉥潳釻", 17 - Color.green(0)).intern())) {
                        b10 = 3;
                    }
                    break;
                case -1655966961:
                    if (strM6613.equals(m6255("אַᖭ\uede9\udf76ં芍\uf0b7⟧", 8 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern())) {
                        f1387 = (f1386 + 71) % 128;
                        b10 = 0;
                    }
                    break;
                case -787751952:
                    if (strM6613.equals(m6254(60 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 6 - Color.red(0)).intern())) {
                        b10 = 2;
                    }
                    break;
                case 3619493:
                    if (strM6613.equals(m6254(55 - Color.alpha(0), (char) (KeyEvent.getDeadChar(0, 0) + 12965), ((byte) KeyEvent.getModifierMetaStateMask()) + 5).intern())) {
                        f1387 = (f1386 + 49) % 128;
                        b10 = 1;
                    }
                    break;
                case 1144592183:
                    if (strM6613.equals(m6254(65 - TextUtils.getTrimmedLength(""), (char) (36469 - KeyEvent.normalizeMetaState(0)), 8 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern())) {
                        f1386 = (f1387 + 103) % 128;
                        b10 = 4;
                    }
                    break;
            }
            if (b10 == 0) {
                m6266(cdo);
                m6247(m6255("אַᖭ\uede9\udf76ં芍\uf0b7⟧", 8 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern(), cdo);
                return;
            }
            if (b10 == 1) {
                m6235(cdo);
                m6247(m6254(55 - View.combineMeasuredStates(0, 0), (char) (View.getDefaultSize(0, 0) + 12965), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 3).intern(), cdo);
                return;
            }
            if (b10 == 2) {
                m6238(cdo);
                m6247(m6254(59 - KeyEvent.getDeadChar(0, 0), (char) (ViewConfiguration.getTapTimeout() >> 16), 6 - ExpandableListView.getPackedPositionType(0L)).intern(), cdo);
                return;
            }
            if (b10 != 3) {
                if (b10 != 4) {
                    return;
                }
                this.f1396 = new jo(m6250(m6234(cdo.m6614())));
                return;
            } else {
                if (this.f1397 == null) {
                    int i11 = f1386 + 63;
                    f1387 = i11 % 128;
                    if (i11 % 2 != 0) {
                        this.f1397 = m6243(m6234(cdo.m6614()));
                        jg.m7241().m7247(this.f1397);
                        int i12 = 55 / 0;
                        return;
                    } else {
                        this.f1397 = m6243(m6234(cdo.m6614()));
                        jg.m7241().m7247(this.f1397);
                        return;
                    }
                }
                return;
            }
        }
        cdo.m6613().hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ boolean m6261(Activity activity, List list) {
        f1387 = (f1386 + 67) % 128;
        boolean zM6267 = m6267(activity, (List<String>) list);
        f1386 = (f1387 + 109) % 128;
        return zM6267;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m6266(Cdo cdo) {
        int i10 = f1386 + 21;
        f1387 = i10 % 128;
        iq iqVar = null;
        if (i10 % 2 == 0) {
            JSONObject jSONObjectM6245 = m6245(cdo.m6615());
            if (jSONObjectM6245 != null) {
                int i11 = f1386 + 105;
                f1387 = i11 % 128;
                if (i11 % 2 == 0) {
                    final String strM6612 = cdo.m6612();
                    if (!TextUtils.isEmpty(strM6612)) {
                        final du duVarM6281 = m6281(strM6612);
                        if (duVarM6281 != null) {
                            iqVar = new iq() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.3

                                /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                                private static int f1442 = 1;

                                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                                private static int f1443 = 195;

                                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                                private static int f1444;

                                @Override // com.ironsource.adqualitysdk.sdk.i.iq
                                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                                public final List<WebView> mo6324(Object obj) {
                                    int i12 = f1442 + 9;
                                    f1444 = i12 % 128;
                                    try {
                                        if (i12 % 2 == 0) {
                                            return (List) duVarM6281.m6699(cq.m6242(cq.this), cq.this, Collections.singletonList(obj)).m6629();
                                        }
                                        throw null;
                                    } catch (Exception unused) {
                                        String strIntern = m6323("\u000f\u0000ￜ\uffff\uffe7\u0004\u000e\u000f\u0000\t\u0000\r￭\u0000\b\n", 16 - TextUtils.getCapsMode("", 0, 0), false, KeyEvent.normalizeMetaState(0) + 12, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 296).intern();
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(m6323("\u0006\b\uffc1\u0013\u0010\u0013\u0013￦\uffc1\u000e\u0010\u0013\u0007\uffc1\u0014\u0018\u0006\n\ufff7\u0003\u0006\u0018\uffc1\b\u000f\n\u0015\u0015", 28 - View.MeasureSpec.getMode(0), true, (Process.myPid() >> 22) + 8, 289 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
                                        sb2.append(strM6612);
                                        k.m7411(strIntern, sb2.toString());
                                        return null;
                                    }
                                }

                                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                                private static String m6323(String str, int i12, boolean z10, int i13, int i14) {
                                    String str2;
                                    Object charArray = str;
                                    if (str != null) {
                                        charArray = str.toCharArray();
                                    }
                                    char[] cArr = (char[]) charArray;
                                    synchronized (com.ironsource.adqualitysdk.sdk.i.b.f640) {
                                        try {
                                            char[] cArr2 = new char[i12];
                                            com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                                            while (true) {
                                                int i15 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                                                if (i15 >= i12) {
                                                    break;
                                                }
                                                com.ironsource.adqualitysdk.sdk.i.b.f643 = cArr[i15];
                                                cArr2[com.ironsource.adqualitysdk.sdk.i.b.f641] = (char) (com.ironsource.adqualitysdk.sdk.i.b.f643 + i14);
                                                int i16 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                                                cArr2[i16] = (char) (cArr2[i16] - f1443);
                                                com.ironsource.adqualitysdk.sdk.i.b.f641 = i16 + 1;
                                            }
                                            if (i13 > 0) {
                                                com.ironsource.adqualitysdk.sdk.i.b.f642 = i13;
                                                char[] cArr3 = new char[i12];
                                                System.arraycopy(cArr2, 0, cArr3, 0, i12);
                                                int i17 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                                                System.arraycopy(cArr3, 0, cArr2, i12 - i17, i17);
                                                int i18 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                                                System.arraycopy(cArr3, i18, cArr2, 0, i12 - i18);
                                            }
                                            if (z10) {
                                                char[] cArr4 = new char[i12];
                                                com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                                                while (true) {
                                                    int i19 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                                                    if (i19 >= i12) {
                                                        break;
                                                    }
                                                    cArr4[i19] = cArr2[(i12 - i19) - 1];
                                                    com.ironsource.adqualitysdk.sdk.i.b.f641 = i19 + 1;
                                                }
                                                cArr2 = cArr4;
                                            }
                                            str2 = new String(cArr2);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    return str2;
                                }
                            };
                        } else {
                            String strM6274 = m6274();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(m6255("拹\uecae箱䢶\ue3f0⬞浂狳셜\uf28a㋭\udbf5岒⦀팃蚂칒芑䝢Ⓚ携꠶", (ViewConfiguration.getTapTimeout() >> 16) + 22).intern());
                            sb2.append(strM6612);
                            sb2.append(m6255("鬰ᖱ募鴅诽媨\udafa픝猃愄", TextUtils.getTrimmedLength("") + 10).intern());
                            co.m6212(strM6274, sb2.toString(), null);
                            f1386 = (f1387 + 97) % 128;
                        }
                    }
                    m6248(jSONObjectM6245, m6244(false), m6244(true), iqVar);
                    return;
                }
                TextUtils.isEmpty(cdo.m6612());
                throw null;
            }
            return;
        }
        m6245(cdo.m6615());
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Context m6280() {
        int i10 = f1386 + 71;
        f1387 = i10 % 128;
        if (i10 % 2 != 0) {
            m6277().m6199();
            throw null;
        }
        Context contextM6199 = m6277().m6199();
        int i11 = f1387 + 77;
        f1386 = i11 % 128;
        if (i11 % 2 != 0) {
            return contextM6199;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final du m6281(String str) {
        f1386 = (f1387 + 85) % 128;
        if (str == null) {
            return null;
        }
        du duVarM6899 = m6279().m6899(str);
        f1387 = (f1386 + 25) % 128;
        return duVarM6899;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6241(JSONObject jSONObject, v vVar, v vVar2) {
        f1387 = (f1386 + 109) % 128;
        this.f1394.m7647(jSONObject, m6253(vVar, vVar2));
        int i10 = f1386 + 49;
        f1387 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 96 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6240(JSONObject jSONObject, p pVar, p pVar2) {
        f1386 = (f1387 + 57) % 128;
        this.f1394.m7650(jSONObject, m6263(pVar, pVar2));
        f1386 = (f1387 + 99) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private JSONObject m6237(Activity activity, Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ii.f2541, m6277().m6208());
            jSONObject.put(ii.f2498, m6277().m6207());
            jSONObject.put(ii.f2499, m6277().m6201());
            jSONObject.put(m6254(117 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 45244), 7 - (Process.myTid() >> 22)).intern(), activity.getClass().getName());
            if (bundle != null) {
                jSONObject.put(m6254(124 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 9 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), true);
            }
            f1386 = (f1387 + 77) % 128;
        } catch (JSONException unused) {
            k.m7411(m6255("ာ뾜앤৳臱벜㡒븊瀴䂶\u137dẢ㱚梿ኤ∩", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 16).intern(), m6254(131 - TextUtils.indexOf((CharSequence) "", '0'), (char) (52809 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), ExpandableListView.getPackedPositionGroup(0L) + 30).intern());
        }
        int i10 = f1386 + 57;
        f1387 = i10 % 128;
        if (i10 % 2 == 0) {
            return jSONObject;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private JSONObject m6257(JSONObject jSONObject) {
        int i10 = f1386 + 93;
        f1387 = i10 % 128;
        if (i10 % 2 == 0) {
            JSONObject jSONObjectM6273 = m6273();
            kb.m7438(jSONObjectM6273, jSONObject);
            f1386 = (f1387 + 89) % 128;
            return jSONObjectM6273;
        }
        kb.m7438(m6273(), jSONObject);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m6260(JSONObject jSONObject, p pVar, p pVar2, iu iuVar) {
        int i10 = f1387 + 105;
        f1386 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f1394.m7646(jSONObject, m6263(pVar, pVar2), iuVar);
        } else {
            this.f1394.m7646(jSONObject, m6263(pVar, pVar2), iuVar);
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r5 != com.ironsource.adqualitysdk.sdk.ISAdQualityAdType.UNKNOWN) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r0.contains(r5) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.cq.f1386 = (com.ironsource.adqualitysdk.sdk.i.cq.f1387 + 69) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0021, code lost:
    
        if (r5 != com.ironsource.adqualitysdk.sdk.ISAdQualityAdType.UNKNOWN) goto L11;
     */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m6262(com.ironsource.adqualitysdk.sdk.i.Cdo r5) {
        /*
            com.ironsource.adqualitysdk.sdk.i.ap r0 = com.ironsource.adqualitysdk.sdk.i.ap.m5057()
            java.util.List r0 = r0.mo5058()
            com.ironsource.adqualitysdk.sdk.ISAdQualityAdType r5 = r5.m6616()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L38
            int r3 = com.ironsource.adqualitysdk.sdk.i.cq.f1386
            int r3 = r3 + 111
            int r4 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.cq.f1387 = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L24
            com.ironsource.adqualitysdk.sdk.ISAdQualityAdType r3 = com.ironsource.adqualitysdk.sdk.ISAdQualityAdType.UNKNOWN
            r4 = 15
            int r4 = r4 / r2
            if (r5 == r3) goto L38
            goto L28
        L24:
            com.ironsource.adqualitysdk.sdk.ISAdQualityAdType r3 = com.ironsource.adqualitysdk.sdk.ISAdQualityAdType.UNKNOWN
            if (r5 == r3) goto L38
        L28:
            boolean r5 = r0.contains(r5)
            if (r5 != 0) goto L37
            int r5 = com.ironsource.adqualitysdk.sdk.i.cq.f1387
            int r5 = r5 + 69
            int r5 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.cq.f1386 = r5
            return r1
        L37:
            return r2
        L38:
            int r5 = com.ironsource.adqualitysdk.sdk.i.cq.f1386
            int r5 = r5 + 47
            int r0 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.cq.f1387 = r0
            int r5 = r5 % 2
            if (r5 == 0) goto L47
            r5 = 27
            int r5 = r5 / r2
        L47:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cq.m6262(com.ironsource.adqualitysdk.sdk.i.do):boolean");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m6267(Activity activity, List<String> list) {
        int i10 = f1386 + 5;
        f1387 = i10 % 128;
        if (i10 % 2 != 0) {
            list.isEmpty();
            throw null;
        }
        if (!list.isEmpty()) {
            f1387 = (f1386 + 77) % 128;
            if (!list.contains(activity.getClass().getName())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6239(String str, boolean z10, boolean z11, List<Object> list) {
        try {
            dl dlVarM6900 = this.f1401.m6900(str);
            if (dlVarM6900 != null) {
                du duVarM6899 = this.f1401.m6899(dlVarM6900.m6596());
                if (duVarM6899 != null) {
                    f1387 = (f1386 + 5) % 128;
                    if (z10 == dlVarM6900.m6597()) {
                        f1386 = (f1387 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
                        if (z11 == dlVarM6900.m6595()) {
                            if (s.m7541().m7566()) {
                                int i10 = f1386 + 85;
                                f1387 = i10 % 128;
                                if (i10 % 2 != 0) {
                                    co.m6211(m6274(), str);
                                    int i11 = 44 / 0;
                                } else {
                                    co.m6211(m6274(), str);
                                }
                            }
                            duVarM6899.m6699(this.f1402, this, list);
                            return;
                        }
                    }
                } else {
                    String strM6274 = m6274();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m6255("拹\uecae箱䢶\ue3f0⬞浂狳셜\uf28a㋭\udbf5岒⦀팃蚂칒芑䝢Ⓚ携꠶", 21 - ExpandableListView.getPackedPositionChild(0L)).intern());
                    sb2.append(dlVarM6900.m6596());
                    sb2.append(m6255("鬰ᖱ募鴅诽媨\udafa픝猃愄", 9 - ExpandableListView.getPackedPositionChild(0L)).intern());
                    co.m6212(strM6274, sb2.toString(), null);
                }
            }
            f1387 = (f1386 + 85) % 128;
        } catch (Throwable th) {
            String strM62742 = m6274();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m6255("셵渊骳푨携꠶欄ꖑ猃愄괺캧궨䙃ᢨ\u2455\ud949럑䇝ᩇ\ud7a6致", View.resolveSize(0, 0) + 21).intern());
            sb3.append(str);
            co.m6212(strM62742, sb3.toString(), th);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m6268(String str) {
        int i10 = f1386 + 105;
        f1387 = i10 % 128;
        int i11 = i10 % 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        return str.endsWith(m6255("孬ꪛ霐\uabfeễ\uefa8", i11 != 0 ? 4 >> (jElapsedRealtime > 0L ? 1 : (jElapsedRealtime == 0L ? 0 : -1)) : (jElapsedRealtime > 0L ? 1 : (jElapsedRealtime == 0L ? 0 : -1)) + 5).intern());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String m6233(java.lang.String r11, org.json.JSONObject r12) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cq.m6233(java.lang.String, org.json.JSONObject):java.lang.String");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private v m6264(final boolean z10) {
        v vVar = new v() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.11

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f1407 = 1;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f1408 = 0;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f1409 = 0;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static long f1410 = 850139340939495963L;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static char f1411;

            @Override // com.ironsource.adqualitysdk.sdk.i.v, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final /* synthetic */ void mo6289(JSONObject jSONObject, WebView webView, View view) {
                int i10 = f1407 + 35;
                f1408 = i10 % 128;
                int i11 = i10 % 2;
                mo6289(jSONObject, webView, view);
                if (i11 != 0) {
                    throw null;
                }
                f1407 = (f1408 + 37) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.v, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final /* synthetic */ void mo6293(JSONObject jSONObject, WebView webView, View view) {
                int i10 = f1407 + 57;
                f1408 = i10 % 128;
                int i11 = i10 % 2;
                mo6293(jSONObject, webView, view);
                if (i11 != 0) {
                    throw null;
                }
                int i12 = f1408 + 57;
                f1407 = i12 % 128;
                if (i12 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.v, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final /* synthetic */ void mo6297(JSONObject jSONObject, WebView webView, View view) {
                int i10 = f1407 + 37;
                f1408 = i10 % 128;
                int i11 = i10 % 2;
                mo6297(jSONObject, webView, view);
                if (i11 != 0) {
                    throw null;
                }
                f1407 = (f1408 + 91) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.v, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo4855(JSONObject jSONObject, WebView webView, View view) {
                f1408 = (f1407 + 9) % 128;
                mo4855(jSONObject, webView, view);
                int i10 = f1407 + 9;
                f1408 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.v, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo4857(JSONObject jSONObject, WebView webView, View view) {
                f1408 = (f1407 + 17) % 128;
                mo4857(jSONObject, webView, view);
                f1407 = (f1408 + 55) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.v, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final /* synthetic */ void mo6290(JSONObject jSONObject, WebView webView, Object obj, View view) {
                f1408 = (f1407 + 71) % 128;
                mo6290(jSONObject, webView, obj, view);
                f1408 = (f1407 + 109) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.v, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final /* synthetic */ void mo6294(JSONObject jSONObject, WebView webView, Object obj, View view) {
                f1407 = (f1408 + 43) % 128;
                mo6294(jSONObject, webView, obj, view);
                int i10 = f1408 + 3;
                f1407 = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 32 / 0;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.v
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void mo6293(JSONObject jSONObject, WebView webView, View view) {
                f1408 = (f1407 + 79) % 128;
                m6285(m6286("㝎⭂쀾縇舥袐߶諻\uefcf\ua97e\ue2f2釄", (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), "訛\uf248䴹ௌ", Color.blue(0), "攬ධ更趭").intern(), jSONObject, webView, null, view);
                int i10 = f1407 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
                f1408 = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 0 / 0;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.v, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* synthetic */ void mo6299(JSONObject jSONObject, WebView webView, Object obj, View view) {
                f1408 = (f1407 + 53) % 128;
                mo6299(jSONObject, webView, obj, view);
                int i10 = f1408 + 67;
                f1407 = i10 % 128;
                if (i10 % 2 == 0) {
                    throw null;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.v
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void mo6289(JSONObject jSONObject, WebView webView, View view) {
                f1407 = (f1408 + 81) % 128;
                m6285(m6286("詧ꕂ䏩㐟㈋\u0a45찪부", (char) View.MeasureSpec.getMode(0), "訛\uf248䴹ௌ", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1, "\uef74蠽뗯๋").intern(), jSONObject, webView, null, view);
                f1408 = (f1407 + 77) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.v
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void mo4855(JSONObject jSONObject, WebView webView, View view) {
                f1408 = (f1407 + 51) % 128;
                m6285(m6286("\uf4e4⟶鮍⡤띓䝼电㮊ꊳ䥢琧邡ᒥ汅⍽䇩", (char) (662 - (ViewConfiguration.getTapTimeout() >> 16)), "訛\uf248䴹ௌ", ViewConfiguration.getKeyRepeatDelay() >> 16, "職㮐雰搂").intern(), jSONObject, webView, null, view);
                f1407 = (f1408 + 17) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.v
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void mo4857(JSONObject jSONObject, WebView webView, View view) {
                f1407 = (f1408 + 89) % 128;
                m6285(m6286("ꏛ䘌贯窱팦\u2ef5퉘㕵⧧ᔐ櫜", (char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), "訛\uf248䴹ௌ", (-1342489412) - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "밠לּ쎯쇇").intern(), jSONObject, webView, null, view);
                f1408 = (f1407 + 19) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.v
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void mo6290(JSONObject jSONObject, WebView webView, Object obj, View view) {
                char cIndexOf;
                int maximumFlingVelocity;
                int i10 = f1407 + 21;
                f1408 = i10 % 128;
                if (i10 % 2 != 0) {
                    cIndexOf = (char) ((-1) >>> TextUtils.indexOf((CharSequence) "", 'p', 1, 0));
                    maximumFlingVelocity = ViewConfiguration.getMaximumFlingVelocity() + MenuKt.InTransitionDuration;
                } else {
                    cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                    maximumFlingVelocity = ViewConfiguration.getMaximumFlingVelocity() >> 16;
                }
                m6285(m6286("Ⳟ䕋\ue23b듾其ꀋ쀹퀝朵Ծ錐䢛\uf8b1蝽鴋폏噒㤈뺓缼", cIndexOf, "訛\uf248䴹ௌ", maximumFlingVelocity, "櫌\uf4c2\ud82e䗫").intern(), jSONObject, webView, obj, view);
                f1408 = (f1407 + 57) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.v
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void mo6297(JSONObject jSONObject, WebView webView, View view) {
                char cLastIndexOf;
                int offsetAfter;
                int i10 = f1408 + 45;
                f1407 = i10 % 128;
                if (i10 % 2 == 0) {
                    cLastIndexOf = (char) (1 << TextUtils.lastIndexOf("", '\\', 0));
                    offsetAfter = TextUtils.getOffsetAfter("", 1);
                } else {
                    cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
                    offsetAfter = TextUtils.getOffsetAfter("", 0);
                }
                m6285(m6286("瑤㷌\uf32eꍉ篃臋\uec92甔씃ቓ閪", cLastIndexOf, "訛\uf248䴹ௌ", (-1231569266) - offsetAfter, "蹿鞾\ue7b6ḇ").intern(), jSONObject, webView, null, view);
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static String m6286(String str, char c10, String str2, int i10, String str3) {
                String str4;
                Object charArray = str3;
                if (str3 != null) {
                    charArray = str3.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                Object charArray2 = str2;
                if (str2 != null) {
                    charArray2 = str2.toCharArray();
                }
                char[] cArr2 = (char[]) charArray2;
                Object charArray3 = str;
                if (str != null) {
                    charArray3 = str.toCharArray();
                }
                char[] cArr3 = (char[]) charArray3;
                synchronized (com.ironsource.adqualitysdk.sdk.i.j.f2655) {
                    try {
                        char[] cArr4 = (char[]) cArr.clone();
                        char[] cArr5 = (char[]) cArr2.clone();
                        cArr4[0] = (char) (c10 ^ cArr4[0]);
                        cArr5[2] = (char) (cArr5[2] + ((char) i10));
                        int length = cArr3.length;
                        char[] cArr6 = new char[length];
                        com.ironsource.adqualitysdk.sdk.i.j.f2657 = 0;
                        while (true) {
                            int i11 = com.ironsource.adqualitysdk.sdk.i.j.f2657;
                            if (i11 < length) {
                                int i12 = (i11 + 2) % 4;
                                int i13 = (i11 + 3) % 4;
                                int i14 = cArr4[i11 % 4] * 32718;
                                char c11 = cArr5[i12];
                                char c12 = (char) ((i14 + c11) % 65535);
                                com.ironsource.adqualitysdk.sdk.i.j.f2656 = c12;
                                cArr5[i13] = (char) (((cArr4[i13] * 32718) + c11) / 65535);
                                cArr4[i13] = c12;
                                int i15 = com.ironsource.adqualitysdk.sdk.i.j.f2657;
                                cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f1410) ^ ((long) f1409)) ^ ((long) f1411));
                                com.ironsource.adqualitysdk.sdk.i.j.f2657 = i15 + 1;
                            } else {
                                str4 = new String(cArr6);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str4;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.v
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void mo6294(JSONObject jSONObject, WebView webView, Object obj, View view) {
                f1407 = (f1408 + 57) % 128;
                m6285(m6286("술轢偭谮徠\uf8cd\uf5db黒\udf6a", (char) ((Process.getThreadPriority(0) + 20) >> 6), "訛\uf248䴹ௌ", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 1677222089, "㜈ޟ芜\udab7").intern(), jSONObject, webView, obj, view);
                f1408 = (f1407 + 53) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.v
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void mo6299(JSONObject jSONObject, WebView webView, Object obj, View view) {
                f1407 = (f1408 + 89) % 128;
                m6285(m6286("녁댚Ȱ벓㙸㜣\uf5f6扻瑖㼃謌ჿ\ue873㎊狥", (char) (65194 - TextUtils.getOffsetAfter("", 0)), "訛\uf248䴹ௌ", KeyEvent.normalizeMetaState(0) + 2085998849, "ǃ嗑ꩼꋾ").intern(), jSONObject, webView, obj, view);
                f1407 = (f1408 + 47) % 128;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private void m6285(String str, JSONObject jSONObject, WebView webView, Object obj, View view) {
                cq cqVar = cq.this;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m6286("嗲쯖켰士ዽ£\ue2a4ꦅ顗璇\uda06㌉켛\uf1d2⾒띻禙", (char) (53395 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), "訛\uf248䴹ௌ", (-785642652) - (ViewConfiguration.getKeyRepeatTimeout() >> 16), "摎Ⰻ鏑诐").intern());
                sb2.append(str);
                cq.m6258(cqVar, sb2.toString(), z10, false, Arrays.asList(jSONObject, webView, obj, view));
                int i10 = f1407 + 85;
                f1408 = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 0 / 0;
                }
            }
        };
        int i10 = f1386 + 53;
        f1387 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 33 / 0;
        }
        return vVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private p m6263(final p pVar, final p pVar2) {
        f1386 = (f1387 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        if (pVar == null) {
            pVar = new p();
        }
        if (pVar2 == null) {
            pVar2 = new p();
        }
        p pVar3 = new p() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.19
            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo6289(JSONObject jSONObject, View view, Activity activity) {
                mo6289(jSONObject, view, activity);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻛ */
            public final /* bridge */ /* synthetic */ void mo6293(JSONObject jSONObject, View view, Activity activity) {
                mo6293(jSONObject, view, activity);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ｋ */
            public final /* bridge */ /* synthetic */ void mo6297(JSONObject jSONObject, View view, Activity activity) {
                mo6297(jSONObject, view, activity);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo4855(JSONObject jSONObject, View view, Activity activity) {
                mo4855(jSONObject, view, activity);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo4857(JSONObject jSONObject, View view, Activity activity) {
                mo4857(jSONObject, view, activity);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo6290(JSONObject jSONObject, View view, Object obj, Activity activity) {
                mo6290(jSONObject, view, obj, activity);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo6294(JSONObject jSONObject, View view, Object obj, Activity activity) {
                mo6294(jSONObject, view, obj, activity);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ｋ */
            public final void mo6290(JSONObject jSONObject, View view, Object obj, Activity activity) {
                pVar2.mo6290(jSONObject, view, obj, activity);
                t.m7577(new j.AnonymousClass1(pVar, jSONObject, view, obj, activity));
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo6299(JSONObject jSONObject, View view, Object obj, Activity activity) {
                mo6299(jSONObject, view, obj, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﾒ */
            public final void mo4855(JSONObject jSONObject, View view, Activity activity) {
                pVar2.mo4855(jSONObject, view, activity);
                t.m7577(new d.AnonymousClass1(pVar, jSONObject, view, activity));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﻐ */
            public final void mo4857(JSONObject jSONObject, View view, Activity activity) {
                pVar2.mo4857(jSONObject, view, activity);
                t.m7577(new e.AnonymousClass3(pVar, jSONObject, view, activity));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﻛ */
            public final void mo6293(JSONObject jSONObject, View view, Activity activity) {
                pVar2.mo6293(jSONObject, view, activity);
                t.m7577(new g.AnonymousClass2(pVar, jSONObject, view, activity));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﾇ */
            public final void mo6294(JSONObject jSONObject, View view, Object obj, Activity activity) {
                pVar2.mo6294(jSONObject, view, obj, activity);
                t.m7577(new b.AnonymousClass3(pVar, jSONObject, view, obj, activity));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ｋ */
            public final void mo6297(JSONObject jSONObject, View view, Activity activity) {
                pVar2.mo6297(jSONObject, view, activity);
                t.m7577(new i.AnonymousClass2(pVar, jSONObject, view, activity));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﻐ */
            public final void mo6299(JSONObject jSONObject, View view, Object obj, Activity activity) {
                pVar2.mo6299(jSONObject, view, obj, activity);
                t.m7577(new c.AnonymousClass2(pVar, jSONObject, view, obj, activity));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﾇ */
            public final void mo6289(JSONObject jSONObject, View view, Activity activity) {
                pVar2.mo6289(jSONObject, view, activity);
                t.m7577(new a.AnonymousClass1(pVar, jSONObject, view, activity));
            }
        };
        int i10 = f1387 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f1386 = i10 % 128;
        if (i10 % 2 != 0) {
            return pVar3;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private p m6252(final boolean z10) {
        p pVar = new p() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.15

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f1425 = 71;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f1426 = 1;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int f1427;

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo6289(JSONObject jSONObject, View view, Activity activity) {
                int i10 = f1426 + 77;
                f1427 = i10 % 128;
                int i11 = i10 % 2;
                mo6289(jSONObject, view, activity);
                if (i11 != 0) {
                    int i12 = 40 / 0;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻛ */
            public final /* bridge */ /* synthetic */ void mo6293(JSONObject jSONObject, View view, Activity activity) {
                f1426 = (f1427 + 67) % 128;
                mo6293(jSONObject, view, activity);
                f1426 = (f1427 + 79) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ｋ */
            public final /* bridge */ /* synthetic */ void mo6297(JSONObject jSONObject, View view, Activity activity) {
                int i10 = f1426 + 109;
                f1427 = i10 % 128;
                int i11 = i10 % 2;
                mo6297(jSONObject, view, activity);
                if (i11 != 0) {
                    throw null;
                }
                f1426 = (f1427 + 87) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo4855(JSONObject jSONObject, View view, Activity activity) {
                int i10 = f1426 + 43;
                f1427 = i10 % 128;
                int i11 = i10 % 2;
                mo4855(jSONObject, view, activity);
                if (i11 != 0) {
                    int i12 = 61 / 0;
                }
                int i13 = f1427 + 87;
                f1426 = i13 % 128;
                if (i13 % 2 == 0) {
                    int i14 = 31 / 0;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo4857(JSONObject jSONObject, View view, Activity activity) {
                f1426 = (f1427 + 75) % 128;
                mo4857(jSONObject, view, activity);
                f1426 = (f1427 + 77) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo6290(JSONObject jSONObject, View view, Object obj, Activity activity) {
                f1427 = (f1426 + 3) % 128;
                mo6290(jSONObject, view, obj, activity);
                int i10 = f1427 + 47;
                f1426 = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 78 / 0;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo6294(JSONObject jSONObject, View view, Object obj, Activity activity) {
                f1427 = (f1426 + 45) % 128;
                mo6294(jSONObject, view, obj, activity);
                int i10 = f1427 + 41;
                f1426 = i10 % 128;
                if (i10 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void mo6290(JSONObject jSONObject, View view, Object obj, Activity activity) {
                int i10 = f1427 + 3;
                f1426 = i10 % 128;
                m6312((i10 % 2 == 0 ? m6311("\u0011\uffff￼\uffdd\u0002\f\t\u0007\uffff\uffdd\u0006\u0003\uffff\b\u000e\uffdf\u0010\uffff\b\u000e", 99 / (ViewConfiguration.getFadingEdgeLength() >>> Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), false, 104 >> (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 2.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 2.0f ? 0 : -1)), 29747 / (ViewConfiguration.getMinimumFlingVelocity() / 24)) : m6311("\u0011\uffff￼\uffdd\u0002\f\t\u0007\uffff\uffdd\u0006\u0003\uffff\b\u000e\uffdf\u0010\uffff\b\u000e", 20 - (ViewConfiguration.getFadingEdgeLength() >> 16), false, 20 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173)).intern(), jSONObject, view, obj, activity);
                int i11 = f1427 + 19;
                f1426 = i11 % 128;
                if (i11 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.p, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo6299(JSONObject jSONObject, View view, Object obj, Activity activity) {
                f1427 = (f1426 + 55) % 128;
                mo6299(jSONObject, view, obj, activity);
                f1427 = (f1426 + 45) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void mo4855(JSONObject jSONObject, View view, Activity activity) {
                int i10 = f1426 + 97;
                f1427 = i10 % 128;
                m6312((i10 % 2 != 0 ? m6311("\ufffe\ufffb\ufffb\f\u000e\u0012\uffdf\ufffe\uffff\u0013\ufffb\u0006\n\r\u0003\uffde", 29 >> TextUtils.indexOf("", "", 0, 0), true, 2 << (Process.myPid() / 40), View.MeasureSpec.getMode(1) * 23640) : m6311("\ufffe\ufffb\ufffb\f\u000e\u0012\uffdf\ufffe\uffff\u0013\ufffb\u0006\n\r\u0003\uffde", TextUtils.indexOf("", "", 0, 0) + 16, true, (Process.myPid() >> 22) + 2, View.MeasureSpec.getMode(0) + TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173)).intern(), jSONObject, view, null, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void mo4857(JSONObject jSONObject, View view, Activity activity) {
                f1427 = (f1426 + 39) % 128;
                m6312(m6311("\u0003\r\n\u0006\ufffb\u0013\uffff\ufffe\ufffb\ufffe\uffde", 11 - (ViewConfiguration.getEdgeSlop() >> 16), false, '8' - AndroidCharacter.getMirror('0'), View.MeasureSpec.getMode(0) + TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173).intern(), jSONObject, view, null, activity);
                f1427 = (f1426 + 1) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void mo6293(JSONObject jSONObject, View view, Activity activity) {
                int i10 = f1426 + 51;
                f1427 = i10 % 128;
                m6312((i10 % 2 != 0 ? m6311("\u0002\ufffe\u0010ￚ\r\r\ufffa￼\u0001\ufffe�\u000f", (ViewConfiguration.getScrollBarFadeDuration() >> 19) + 93, true, 93 / (PointF.length(0.0f, 2.0f) > 0.0f ? 1 : (PointF.length(0.0f, 2.0f) == 0.0f ? 0 : -1)), 21640 >> View.MeasureSpec.makeMeasureSpec(0, 0)) : m6311("\u0002\ufffe\u0010ￚ\r\r\ufffa￼\u0001\ufffe�\u000f", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 12, false, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 11, 174 - View.MeasureSpec.makeMeasureSpec(0, 0))).intern(), jSONObject, view, null, activity);
                int i11 = f1427 + 55;
                f1426 = i11 % 128;
                if (i11 % 2 == 0) {
                    throw null;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void mo6297(JSONObject jSONObject, View view, Activity activity) {
                f1427 = (f1426 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
                m6312(m6311("\u0003\ufffa\u000bￚ\u0002\u0004\t\b\n\ufff8\t", 11 - View.getDefaultSize(0, 0), true, (ViewConfiguration.getScrollBarSize() >> 8) + 10, (ViewConfiguration.getWindowTouchSlop() >> 8) + 178).intern(), jSONObject, view, null, activity);
                f1426 = (f1427 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void mo6294(JSONObject jSONObject, View view, Object obj, Activity activity) {
                int i10 = f1426 + 67;
                f1427 = i10 % 128;
                m6312((i10 % 2 != 0 ? m6311("￡\n\u0007\u0001\t\u0003\u0002\uffff\u0002", 76 / (AudioTrack.getMinVolume() > 2.0f ? 1 : (AudioTrack.getMinVolume() == 2.0f ? 0 : -1)), true, Sdk.SDKError.Reason.TPAT_ERROR_VALUE << TextUtils.getCapsMode("", 1, 0), 24179 << (ViewConfiguration.getMinimumFlingVelocity() / 47)) : m6311("￡\n\u0007\u0001\t\u0003\u0002\uffff\u0002", 9 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), false, 7 - TextUtils.getCapsMode("", 0, 0), 169 - (ViewConfiguration.getMinimumFlingVelocity() >> 16))).intern(), jSONObject, view, obj, activity);
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private void m6312(String str, JSONObject jSONObject, View view, Object obj, Activity activity) {
                cq cqVar = cq.this;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m6311("\b\ufff5ￍ\u0011\u0004\r\u0004\u0013\u0012\b￫\u0003￠\u0016\u0004", KeyEvent.keyCodeFromString("") + 15, true, Process.getGidForName("") + 3, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 168).intern());
                sb2.append(str);
                cq.m6258(cqVar, sb2.toString(), z10, false, Arrays.asList(jSONObject, view, obj, activity));
                int i10 = f1426 + 41;
                f1427 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void mo6299(JSONObject jSONObject, View view, Object obj, Activity activity) {
                f1426 = (f1427 + 61) % 128;
                m6312(m6311("\u0007\u0001\t\u0003\u0002￤\u0010\r\u000b￨\u0011\uffff\u0002￡\n", 15 - (ViewConfiguration.getTapTimeout() >> 16), false, 11 - Color.green(0), 169 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), jSONObject, view, obj, activity);
                f1427 = (f1426 + 71) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.p
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void mo6289(JSONObject jSONObject, View view, Activity activity) {
                f1426 = (f1427 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
                m6312(m6311("\u0002\u0001\ufffe\u0001￠\t\f\u0010", 8 - View.MeasureSpec.getMode(0), false, 2 - View.combineMeasuredStates(0, 0), 171 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), jSONObject, view, null, activity);
                int i10 = f1427 + 95;
                f1426 = i10 % 128;
                if (i10 % 2 == 0) {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m6311(String str, int i10, boolean z11, int i11, int i12) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (com.ironsource.adqualitysdk.sdk.i.b.f640) {
                    try {
                        char[] cArr2 = new char[i10];
                        com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                        while (true) {
                            int i13 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                            if (i13 >= i10) {
                                break;
                            }
                            com.ironsource.adqualitysdk.sdk.i.b.f643 = cArr[i13];
                            cArr2[com.ironsource.adqualitysdk.sdk.i.b.f641] = (char) (com.ironsource.adqualitysdk.sdk.i.b.f643 + i12);
                            int i14 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                            cArr2[i14] = (char) (cArr2[i14] - f1425);
                            com.ironsource.adqualitysdk.sdk.i.b.f641 = i14 + 1;
                        }
                        if (i11 > 0) {
                            com.ironsource.adqualitysdk.sdk.i.b.f642 = i11;
                            char[] cArr3 = new char[i10];
                            System.arraycopy(cArr2, 0, cArr3, 0, i10);
                            int i15 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                            System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                            int i16 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                            System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                        }
                        if (z11) {
                            char[] cArr4 = new char[i10];
                            com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                            while (true) {
                                int i17 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                                if (i17 >= i10) {
                                    break;
                                }
                                cArr4[i17] = cArr2[(i10 - i17) - 1];
                                com.ironsource.adqualitysdk.sdk.i.b.f641 = i17 + 1;
                            }
                            cArr2 = cArr4;
                        }
                        str2 = new String(cArr2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        };
        f1387 = (f1386 + 39) % 128;
        return pVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private l m6251(final l lVar, final l lVar2) {
        int i10 = f1386 + 25;
        f1387 = i10 % 128;
        if (i10 % 2 == 0) {
            if (lVar == null) {
                lVar = new l();
            }
            if (lVar2 == null) {
                lVar2 = new l();
                f1386 = (f1387 + 51) % 128;
            }
            return new l() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.14
                @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
                /* JADX INFO: renamed from: ﻐ */
                public final /* synthetic */ void mo6289(JSONObject jSONObject, WebView webView, Activity activity) {
                    mo6289(jSONObject, webView, activity);
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
                /* JADX INFO: renamed from: ﻛ */
                public final /* synthetic */ void mo6293(JSONObject jSONObject, WebView webView, Activity activity) {
                    mo6293(jSONObject, webView, activity);
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
                /* JADX INFO: renamed from: ｋ */
                public final /* synthetic */ void mo6297(JSONObject jSONObject, WebView webView, Activity activity) {
                    mo6297(jSONObject, webView, activity);
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
                /* JADX INFO: renamed from: ﾇ */
                public final /* synthetic */ void mo4855(JSONObject jSONObject, WebView webView, Activity activity) {
                    mo4855(jSONObject, webView, activity);
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
                /* JADX INFO: renamed from: ﾒ */
                public final /* synthetic */ void mo4857(JSONObject jSONObject, WebView webView, Activity activity) {
                    mo4857(jSONObject, webView, activity);
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
                /* JADX INFO: renamed from: ﻐ */
                public final /* synthetic */ void mo6290(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                    mo6290(jSONObject, webView, obj, activity);
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
                /* JADX INFO: renamed from: ﻛ */
                public final /* synthetic */ void mo6294(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                    mo6294(jSONObject, webView, obj, activity);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ironsource.adqualitysdk.sdk.i.l
                /* JADX INFO: renamed from: ｋ */
                public final void mo6289(JSONObject jSONObject, WebView webView, Activity activity) {
                    lVar2.mo6289(jSONObject, webView, activity);
                    t.m7577(new a.AnonymousClass1(lVar, jSONObject, webView, activity));
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
                /* JADX INFO: renamed from: ﾇ */
                public final /* synthetic */ void mo6299(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                    mo6299(jSONObject, webView, obj, activity);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ironsource.adqualitysdk.sdk.i.l
                /* JADX INFO: renamed from: ﾒ */
                public final void mo4855(JSONObject jSONObject, WebView webView, Activity activity) {
                    lVar2.mo4855(jSONObject, webView, activity);
                    t.m7577(new d.AnonymousClass1(lVar, jSONObject, webView, activity));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ironsource.adqualitysdk.sdk.i.l
                /* JADX INFO: renamed from: ﻐ */
                public final void mo6293(JSONObject jSONObject, WebView webView, Activity activity) {
                    lVar2.mo6293(jSONObject, webView, activity);
                    t.m7577(new g.AnonymousClass2(lVar, jSONObject, webView, activity));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ironsource.adqualitysdk.sdk.i.l
                /* JADX INFO: renamed from: ﻛ */
                public final void mo4857(JSONObject jSONObject, WebView webView, Activity activity) {
                    lVar2.mo4857(jSONObject, webView, activity);
                    t.m7577(new e.AnonymousClass3(lVar, jSONObject, webView, activity));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ironsource.adqualitysdk.sdk.i.l
                /* JADX INFO: renamed from: ﾇ */
                public final void mo6294(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                    lVar2.mo6294(jSONObject, webView, obj, activity);
                    t.m7577(new b.AnonymousClass3(lVar, jSONObject, webView, obj, activity));
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.l
                /* JADX INFO: renamed from: ﾒ */
                public final void mo6299(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                    lVar2.mo6299(jSONObject, webView, obj, activity);
                    t.m7577(new c.AnonymousClass2(lVar, jSONObject, webView, obj, activity));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ironsource.adqualitysdk.sdk.i.l
                /* JADX INFO: renamed from: ﻛ */
                public final void mo6290(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                    lVar2.mo6290(jSONObject, webView, obj, activity);
                    t.m7577(new j.AnonymousClass1(lVar, jSONObject, webView, obj, activity));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ironsource.adqualitysdk.sdk.i.l
                /* JADX INFO: renamed from: ﾇ */
                public final void mo6297(JSONObject jSONObject, WebView webView, Activity activity) {
                    lVar2.mo6297(jSONObject, webView, activity);
                    t.m7577(new i.AnonymousClass2(lVar, jSONObject, webView, activity));
                }
            };
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m6284(String str, JSONObject jSONObject) {
        f1386 = (f1387 + 95) % 128;
        if (str.equals(m6254(TextUtils.lastIndexOf("", '0', 0) + 163, (char) KeyEvent.keyCodeFromString(""), 12 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern())) {
            this.f1395.m6197().m5390(jSONObject);
        } else if (str.equals(m6255("쾟욊\uf65c\ue32e熨랓㊜\ue2ddⷆ鯖", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 8).intern())) {
            int i10 = f1386 + 69;
            f1387 = i10 % 128;
            if (i10 % 2 != 0) {
                this.f1395.m6197().m5388(jSONObject);
                throw null;
            }
            this.f1395.m6197().m5388(jSONObject);
        }
        JSONObject jSONObjectM7436 = kb.m7436(m6257(jSONObject));
        if (str.equals(ii.f2504)) {
            this.f1395.m6197().m5384(jSONObjectM7436);
            return;
        }
        if (str.equals(ii.f2502)) {
            this.f1395.m6197().m5386(jSONObjectM7436);
            return;
        }
        if (str.equals(ii.f2506)) {
            int i11 = f1387 + 97;
            f1386 = i11 % 128;
            if (i11 % 2 != 0) {
                this.f1395.m6197().m5383(jSONObjectM7436);
                return;
            } else {
                this.f1395.m6197().m5383(jSONObjectM7436);
                throw null;
            }
        }
        if (str.equals(ii.f2507)) {
            f1386 = (f1387 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
            this.f1395.m6197().m5380(jSONObjectM7436);
            return;
        }
        if (str.equals(ii.f2501)) {
            this.f1395.m6197().m5378(jSONObjectM7436);
            return;
        }
        if (!str.equals(ii.f2505)) {
            if (str.equals(ii.f2503)) {
                f1386 = (f1387 + 83) % 128;
                this.f1395.m6197().m5379(jSONObjectM7436);
                f1387 = (f1386 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
                return;
            }
            this.f1395.m6197().m5382(str, jSONObject);
            return;
        }
        this.f1395.m6197().m5377(jSONObjectM7436);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private List<String> m6234(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            int i10 = f1386 + 35;
            f1387 = i10 % 128;
            if (i10 % 2 == 0) {
                String next = it.next();
                if (m6268(next)) {
                    String strM6232 = m6232(next);
                    if (strM6232 != null) {
                        int i11 = f1386 + 101;
                        f1387 = i11 % 128;
                        if (i11 % 2 != 0) {
                            arrayList.add(strM6232);
                            throw null;
                        }
                        arrayList.add(strM6232);
                    } else {
                        continue;
                    }
                } else {
                    arrayList.add(next);
                }
            } else {
                m6268(it.next());
                throw null;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m6248(JSONObject jSONObject, l lVar, l lVar2, iq iqVar) {
        int i10 = f1387 + 103;
        f1386 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f1394.m7649(jSONObject, m6251(lVar, lVar2), m6225(), iqVar);
        } else {
            this.f1394.m7649(jSONObject, m6251(lVar, lVar2), m6225(), iqVar);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m6247(String str, Cdo cdo) {
        f1387 = (f1386 + 91) % 128;
        JSONObject jSONObjectM6245 = m6245(cdo.m6615());
        if (jSONObjectM6245 == null || !jSONObjectM6245.has(m6255("僡搾똏㔆ꥈ룵Ϫ풴뭽䗏\uede9\udf76뭈㥹꿕뭲\u0ecf鏹", ImageFormat.getBitsPerPixel(0) + 19).intern())) {
            return;
        }
        jm.c cVarM7284 = jm.c.m7284(jSONObjectM6245.optString(m6255("僡搾똏㔆ꥈ룵Ϫ풴뭽䗏\uede9\udf76뭈㥹꿕뭲\u0ecf鏹", TextUtils.lastIndexOf("", '0') + 19).intern(), null));
        String strM6233 = m6233(str, jSONObjectM6245);
        if (cVarM7284 != null) {
            jm.m7278().m7283(strM6233, cVarM7284);
            f1387 = (f1386 + 33) % 128;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.adqualitysdk.sdk.i.v m6253(final com.ironsource.adqualitysdk.sdk.i.v r3, final com.ironsource.adqualitysdk.sdk.i.v r4) {
        /*
            r2 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.cq.f1386
            int r0 = r0 + 81
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cq.f1387 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L13
            r0 = 60
            int r0 = r0 / 0
            if (r3 != 0) goto L22
            goto L15
        L13:
            if (r3 != 0) goto L22
        L15:
            com.ironsource.adqualitysdk.sdk.i.v r3 = new com.ironsource.adqualitysdk.sdk.i.v
            r3.<init>()
            int r0 = com.ironsource.adqualitysdk.sdk.i.cq.f1386
            int r0 = r0 + 103
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cq.f1387 = r0
        L22:
            if (r4 != 0) goto L29
            com.ironsource.adqualitysdk.sdk.i.v r4 = new com.ironsource.adqualitysdk.sdk.i.v
            r4.<init>()
        L29:
            com.ironsource.adqualitysdk.sdk.i.cq$12 r0 = new com.ironsource.adqualitysdk.sdk.i.cq$12
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cq.m6253(com.ironsource.adqualitysdk.sdk.i.v, com.ironsource.adqualitysdk.sdk.i.v):com.ironsource.adqualitysdk.sdk.i.v");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private ji m6243(final List<String> list) {
        ji jiVar = new ji() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.6

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static int f1456 = -821699267;

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static byte[] f1457 = {-9, -10, -7, 6, -3, 11, 2, -13, 3, 41, -41, 27, -16, -1, -9, -4, -3, 1, 15, 19, -30, 0, 47, -45, -1, -17, -1, -15, 19, -4, -13, 47, -54, 5, 11, -13, 13, -11, 17, 34, -45, -1, -17, -1, -15, 2, 17, -19, 33, -38, 5, 11, -13, 13, -11, 17, 34, -45, -1, -17, -1, -8, -8, 2, 14, 19, -39, 5, 11, -13, 13, -11, 17, 34, -45, -1, -7, -15, 19, -19, 33, -18, 2, -11, 13, -19, 1, 5, 37, -28, -17, 21, 14, -38, 5, 11, -13, 13, -11, 17, 34, -45, -1, -16, -55, -7, 9, -22, 22, -2, -1, -3, 29, -45, 5, 11, -13, 13, -11, 17, 34};

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f1458 = 1;

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static short[] f1459 = null;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f1460 = 0;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f1461 = 34;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static long f1462 = -9117880612850955678L;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f1463 = -649433805;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private void m6328(final String str, final List<Object> list2) {
                m6327(str, true, list2);
                t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.6.1
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        AnonymousClass6.m6331(AnonymousClass6.this, str, list2);
                    }
                });
                int i10 = f1460 + 83;
                f1458 = i10 % 128;
                if (i10 % 2 == 0) {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            static /* synthetic */ void m6331(AnonymousClass6 anonymousClass6, String str, List list2) {
                int i10 = f1460 + 29;
                f1458 = i10 % 128;
                int i11 = i10 % 2;
                anonymousClass6.m6327(str, false, (List<Object>) list2);
                int i12 = f1458 + 111;
                f1460 = i12 % 128;
                if (i12 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                int i10 = f1460 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
                f1458 = i10 % 128;
                if (i10 % 2 == 0) {
                    cq.m6261(activity, list);
                    throw null;
                }
                if (cq.m6261(activity, list)) {
                    m6326(m6325((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 649433830, (short) (ViewConfiguration.getWindowTouchSlop() >> 8), 821699378 - (ViewConfiguration.getTapTimeout() >> 16), (byte) (KeyEvent.getMaxKeyCode() >> 16), (-36) - TextUtils.lastIndexOf("", '0')).intern(), activity, bundle);
                    f1458 = (f1460 + 19) % 128;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                int i10 = f1458 + 95;
                f1460 = i10 % 128;
                if (i10 % 2 != 0) {
                    cq.m6261(activity, list);
                    throw null;
                }
                if (cq.m6261(activity, list)) {
                    m6329(m6330("\ue5c0\ue5af口\ued57픖姯戮쩓찼恠퍭鷑뚤\u0ee8談ꝅ餫항籹仇䎙\ue304埗", Color.red(0)).intern(), activity);
                    f1458 = (f1460 + 55) % 128;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                int i10 = f1460 + 91;
                f1458 = i10 % 128;
                if (i10 % 2 == 0) {
                    cq.m6261(activity, list);
                    throw null;
                }
                if (cq.m6261(activity, list)) {
                    m6329(m6330("ᓵᒚ洴᪸\uda69朸\u0e3d씬㴉康⒂銮䞑〿紼\ua83e栘\uebbd讁䆳", View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), activity);
                    f1460 = (f1458 + 81) % 128;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                f1458 = (f1460 + 41) % 128;
                if (cq.m6261(activity, list)) {
                    m6329(m6325(649433864 - (ViewConfiguration.getJumpTapTimeout() >> 16), (short) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 821699378 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (byte) ExpandableListView.getPackedPositionGroup(0L), (-36) - TextUtils.lastIndexOf("", '0', 0)).intern(), activity);
                    f1458 = (f1460 + 97) % 128;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                int i10 = f1458 + 101;
                f1460 = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 30 / 0;
                    if (!cq.m6261(activity, list)) {
                        return;
                    }
                } else if (!cq.m6261(activity, list)) {
                    return;
                }
                f1460 = (f1458 + 75) % 128;
                m6326(m6325(649433881 - View.MeasureSpec.makeMeasureSpec(0, 0), (short) ((-1) - ExpandableListView.getPackedPositionChild(0L)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 821699378, (byte) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (-35) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), activity, bundle);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                int i10 = f1458 + 37;
                f1460 = i10 % 128;
                if (i10 % 2 != 0) {
                    cq.m6261(activity, list);
                    throw null;
                }
                if (!(!cq.m6261(activity, list))) {
                    m6329(m6325(649433847 - View.combineMeasuredStates(0, 0), (short) (ViewConfiguration.getScrollDefaultDelay() >> 16), 821699378 - (ViewConfiguration.getTouchSlop() >> 8), (byte) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (-35) - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern(), activity);
                    f1460 = (f1458 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                int i10 = f1458 + 83;
                f1460 = i10 % 128;
                if (i10 % 2 != 0) {
                    cq.m6261(activity, list);
                    throw null;
                }
                if (cq.m6261(activity, list)) {
                    m6329(m6330("펽폒˻㮢訔ࣷ⼧镑敏ㅸ֘싓胙忰尥\uf856꽊葱ꪎᇏ痹", TextUtils.getCapsMode("", 0, 0)).intern(), activity);
                }
                int i11 = f1460 + 19;
                f1458 = i11 % 128;
                if (i11 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ji, com.ironsource.adqualitysdk.sdk.i.jh
            /* JADX INFO: renamed from: ﻐ */
            public final void mo4967(Activity activity) {
                int i10 = f1458 + 97;
                f1460 = i10 % 128;
                int i11 = i10 % 2;
                m6329(m6330("\uf55f\uf530鉬鷊\uf043顠襏\uef15\udca7ꇕꏣ뢃\ua63b콊况舷覦ᓵ\u0cfd殚匍⊁❛㕫㪓", TextUtils.getCapsMode("", 0, 0)).intern(), activity);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.ji, com.ironsource.adqualitysdk.sdk.i.jh
            /* JADX INFO: renamed from: ｋ */
            public final void mo4968(Activity activity) {
                f1458 = (f1460 + 103) % 128;
                m6329(m6325(649433805 - (Process.myPid() >> 22), (short) (TextUtils.indexOf((CharSequence) "", '0') + 1), (ViewConfiguration.getFadingEdgeLength() >> 16) + 821699378, (byte) Drawable.resolveOpacity(0, 0), (-35) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), activity);
                int i10 = f1458 + 15;
                f1460 = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 55 / 0;
                }
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private void m6326(String str, Activity activity, Bundle bundle) {
                f1460 = (f1458 + 25) % 128;
                m6328(str, Arrays.asList(activity, bundle));
                f1458 = (f1460 + 101) % 128;
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private void m6329(String str, Activity activity) {
                int i10 = f1458 + 99;
                f1460 = i10 % 128;
                int i11 = i10 % 2;
                m6328(str, Collections.singletonList(activity));
                if (i11 != 0) {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m6330(String str, int i10) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (h.f2260) {
                    try {
                        char[] cArrM6828 = h.m6828(f1462, cArr, i10);
                        h.f2262 = 4;
                        while (true) {
                            int i11 = h.f2262;
                            if (i11 < cArrM6828.length) {
                                h.f2261 = i11 - 4;
                                cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f1462));
                                h.f2262++;
                            } else {
                                str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private void m6327(String str, boolean z10, List<Object> list2) {
                cq cqVar = cq.this;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m6325(ExpandableListView.getPackedPositionType(0L) + 649433908, (short) Drawable.resolveOpacity(0, 0), ExpandableListView.getPackedPositionType(0L) + 821699332, (byte) ((-1) - TextUtils.lastIndexOf("", '0')), KeyEvent.getDeadChar(0, 0) - 35).intern());
                sb2.append(str);
                cq.m6258(cqVar, sb2.toString(), z10, false, list2);
                int i10 = f1458 + 3;
                f1460 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m6325(int i10, short s10, int i11, byte b10, int i12) {
                String string;
                synchronized (o.f2973) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        int i13 = f1461;
                        int i14 = i12 + i13;
                        int i15 = i14 == -1 ? 1 : 0;
                        if (i15 != 0) {
                            byte[] bArr = f1457;
                            if (bArr != null) {
                                i14 = (byte) (bArr[f1463 + i10] + i13);
                            } else {
                                i14 = (short) (f1459[f1463 + i10] + i13);
                            }
                        }
                        if (i14 > 0) {
                            o.f2975 = ((i10 + i14) - 2) + f1463 + i15;
                            o.f2977 = b10;
                            char c10 = (char) (i11 + f1456);
                            o.f2976 = c10;
                            sb2.append(c10);
                            o.f2978 = o.f2976;
                            o.f2974 = 1;
                            while (o.f2974 < i14) {
                                byte[] bArr2 = f1457;
                                if (bArr2 != null) {
                                    int i16 = o.f2975;
                                    o.f2975 = i16 - 1;
                                    o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                                } else {
                                    short[] sArr = f1459;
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
        };
        f1386 = (f1387 + 79) % 128;
        return jiVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private JSONObject m6245(JSONObject jSONObject) {
        dp dpVarM6228;
        f1387 = (f1386 + 75) % 128;
        String strOptString = jSONObject.optString(m6255("쾳㱤ࠡ厉셜\uf28a钘貺", 8 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern());
        jSONObject.remove(m6255("쾳㱤ࠡ厉셜\uf28a钘貺", '8' - AndroidCharacter.getMirror('0')).intern());
        if (jSONObject.optBoolean(m6255("㋭\udbf5ᶰꬥῧ\ue0fd委홱", 8 - TextUtils.getCapsMode("", 0, 0)).intern()) && (dpVarM6228 = m6228()) != null) {
            if (!TextUtils.isEmpty(dpVarM6228.m6623())) {
                jSONObject.remove(m6255("㋭\udbf5ᶰꬥῧ\ue0fd委홱", 8 - (KeyEvent.getMaxKeyCode() >> 16)).intern());
                try {
                    String strIntern = m6254((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 100, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), 10 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strOptString);
                    sb2.append(dpVarM6228.m6623());
                    jSONObject.put(strIntern, sb2.toString());
                } catch (JSONException unused) {
                }
            }
            if (dpVarM6228.m6622()) {
                try {
                    jSONObject.put(m6255("㌪옟ത暦⧁첋筎\uf22b委홱", 10 - ExpandableListView.getPackedPositionGroup(0L)).intern(), true);
                } catch (JSONException unused2) {
                }
            }
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            if (!m6249(jSONObject, itKeys.next())) {
                int i10 = f1387 + 95;
                f1386 = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 5 / 0;
                }
                return null;
            }
        }
        f1387 = (f1386 + 37) % 128;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private jn m6250(final List<String> list) {
        jn jnVar = new jn() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.2

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f1433 = 1;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f1436;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static char[] f1435 = {63125, 6153, 11142, 15682, 19693, 24478, 24871, 28925, 33405, 38156, 42156, 42537, 18613, 31546, 28158, 7249, 3874, 12699, 8287, 53963, 50608, 62480, 59030, 35176, 48090, 43700, 62308, 7624, 11887, 14516, 18750, 23127, 25854, 29981, 34689, 37065, 41332, 46062, 56348, 61106, 65494, 2148, 6875};

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static long f1434 = -2617546123457532259L;

            @Override // com.ironsource.adqualitysdk.sdk.i.jn
            /* JADX INFO: renamed from: ﻛ */
            public final void mo4979(Activity activity) {
                int iResolveSize;
                char minimumFlingVelocity;
                int fadingEdgeLength;
                int i10 = f1433 + 85;
                f1436 = i10 % 128;
                if (i10 % 2 != 0) {
                    iResolveSize = View.resolveSize(0, 0);
                    minimumFlingVelocity = (char) (63226 / (ViewConfiguration.getMinimumFlingVelocity() / 91));
                    fadingEdgeLength = 71 << (ViewConfiguration.getFadingEdgeLength() << 72);
                } else {
                    iResolveSize = View.resolveSize(0, 0);
                    minimumFlingVelocity = (char) (63226 - (ViewConfiguration.getMinimumFlingVelocity() >> 16));
                    fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 11;
                }
                m6322(m6321(iResolveSize, minimumFlingVelocity, fadingEdgeLength).intern(), activity, list);
                f1436 = (f1433 + 69) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.jn
            /* JADX INFO: renamed from: ﾒ */
            public final void mo4980(Activity activity) {
                int packedPositionType;
                char keyRepeatTimeout;
                int doubleTapTimeout;
                int i10 = f1433 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
                f1436 = i10 % 128;
                if (i10 % 2 != 0) {
                    packedPositionType = 58 >> ExpandableListView.getPackedPositionType(0L);
                    keyRepeatTimeout = (char) (42566 >>> (ViewConfiguration.getKeyRepeatTimeout() + 30));
                    doubleTapTimeout = 41 - (ViewConfiguration.getDoubleTapTimeout() / Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
                } else {
                    packedPositionType = ExpandableListView.getPackedPositionType(0L) + 11;
                    keyRepeatTimeout = (char) (42566 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                    doubleTapTimeout = 15 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                }
                m6322(m6321(packedPositionType, keyRepeatTimeout, doubleTapTimeout).intern(), activity, list);
                f1436 = (f1433 + 1) % 128;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private void m6322(String str, final Activity activity, List<String> list2) {
                f1436 = (f1433 + 93) % 128;
                if (cq.m6261(activity, list2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m6321(25 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) (ExpandableListView.getPackedPositionType(0L) + 62245), 17 - ExpandableListView.getPackedPositionGroup(0L)).intern());
                    sb2.append(str);
                    final String string = sb2.toString();
                    cq.m6258(cq.this, string, true, false, Collections.singletonList(activity));
                    t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.2.1
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            cq.m6258(cq.this, string, false, false, Collections.singletonList(activity));
                        }
                    });
                }
                int i10 = f1433 + 95;
                f1436 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m6321(int i10, char c10, int i11) {
                String str;
                synchronized (com.ironsource.adqualitysdk.sdk.i.d.f1646) {
                    try {
                        char[] cArr = new char[i11];
                        com.ironsource.adqualitysdk.sdk.i.d.f1647 = 0;
                        while (true) {
                            int i12 = com.ironsource.adqualitysdk.sdk.i.d.f1647;
                            if (i12 < i11) {
                                cArr[i12] = (char) ((((long) f1435[i10 + i12]) ^ (((long) i12) * f1434)) ^ ((long) c10));
                                com.ironsource.adqualitysdk.sdk.i.d.f1647 = i12 + 1;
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
        };
        int i10 = f1387 + 9;
        f1386 = i10 % 128;
        if (i10 % 2 != 0) {
            return jnVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String m6232(String str) {
        f1387 = (f1386 + 83) % 128;
        Class clsM5405 = m6275().m5405(ka.m7413(str, m6255("孬ꪛ霐\uabfeễ\uefa8", 5 - TextUtils.lastIndexOf("", '0', 0, 0)).intern()));
        if (clsM5405 == null) {
            return null;
        }
        f1387 = (f1386 + 109) % 128;
        return clsM5405.getName();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    protected final void m6282(String str, List<Object> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6255("ώ偵\u2e6b\uda56霐\uabfe溏돹\ue717ꆮ잋쫚缝疿세惭", 16 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
        sb2.append(str);
        m6236(sb2.toString(), list);
        f1386 = (f1387 + 69) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m6259(final io ioVar, boolean z10) {
        f1386 = (f1387 + 59) % 128;
        try {
            if (z10) {
                t.m7584(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.9
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        t.m7586(ioVar);
                    }
                });
                return;
            }
            t.m7586(ioVar);
            int i10 = f1386 + 73;
            f1387 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 63 / 0;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m6236(final String str, final List<Object> list) {
        t.m7577(new io() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.4
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                cq.m6258(cq.this, str, false, false, list);
            }
        });
        t.m7582(new io() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.10
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                cq.m6258(cq.this, str, true, false, list);
            }
        });
        m6259(new io() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.8
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                cq.m6258(cq.this, str, false, true, list);
            }
        }, true);
        f1387 = (f1386 + 81) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6254(int i10, char c10, int i11) {
        String str;
        synchronized (com.ironsource.adqualitysdk.sdk.i.d.f1646) {
            try {
                char[] cArr = new char[i11];
                com.ironsource.adqualitysdk.sdk.i.d.f1647 = 0;
                while (true) {
                    int i12 = com.ironsource.adqualitysdk.sdk.i.d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1391[i10 + i12]) ^ (((long) i12) * f1390)) ^ ((long) c10));
                        com.ironsource.adqualitysdk.sdk.i.d.f1647 = i12 + 1;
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean m6249(JSONObject jSONObject, String str) {
        Object objOpt = jSONObject.opt(str);
        try {
            if (objOpt instanceof String) {
                String str2 = (String) objOpt;
                if (m6268(str2)) {
                    String strM6232 = m6232(str2);
                    if (strM6232 != null) {
                        jSONObject.put(str, strM6232);
                    } else {
                        String strM6274 = m6274();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m6254(111 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (3576 - ExpandableListView.getPackedPositionType(0L)), TextUtils.indexOf("", "") + 6).intern());
                        sb2.append(str2);
                        sb2.append(m6255("鬰ᖱ募鴅诽媨\udafa픝猃愄퐨枿呎칎匪埾䝜鐝㋭\udbf5芦⡔괺캧\u137dẢ㱚梿ኤ∩琦\ueecfϪ풴쫏\ue09e", 35 - TextUtils.lastIndexOf("", '0')).intern());
                        co.m6211(strM6274, sb2.toString());
                        int i10 = f1386 + 87;
                        f1387 = i10 % 128;
                        if (i10 % 2 == 0) {
                            return false;
                        }
                        throw null;
                    }
                }
            } else if (objOpt instanceof JSONArray) {
                jSONObject.put(str, new JSONArray((Collection) m6234(kb.m7434((JSONArray) objOpt))));
            }
        } catch (JSONException unused) {
        }
        int i11 = f1386 + 95;
        f1387 = i11 % 128;
        if (i11 % 2 == 0) {
            return true;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6255(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f1389)) ^ ((c11 >>> 5) + f1385)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f1388) ^ ((c12 + i12) ^ ((c12 << 4) + f1392))));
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private l m6244(final boolean z10) {
        l lVar = new l() { // from class: com.ironsource.adqualitysdk.sdk.i.cq.13

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f1417 = 0;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static long f1418 = 2265233613004357203L;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f1419 = 1;

            @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo6289(JSONObject jSONObject, WebView webView, Activity activity) {
                f1419 = (f1417 + 1) % 128;
                mo6289(jSONObject, webView, activity);
                int i10 = f1417 + 95;
                f1419 = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 40 / 0;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo6293(JSONObject jSONObject, WebView webView, Activity activity) {
                f1419 = (f1417 + 89) % 128;
                mo6293(jSONObject, webView, activity);
                f1419 = (f1417 + 55) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo6297(JSONObject jSONObject, WebView webView, Activity activity) {
                f1419 = (f1417 + 53) % 128;
                mo6297(jSONObject, webView, activity);
                int i10 = f1419 + 15;
                f1417 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo4855(JSONObject jSONObject, WebView webView, Activity activity) {
                f1419 = (f1417 + 55) % 128;
                mo4855(jSONObject, webView, activity);
                int i10 = f1417 + 71;
                f1419 = i10 % 128;
                if (i10 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo4857(JSONObject jSONObject, WebView webView, Activity activity) {
                int i10 = f1417 + 91;
                f1419 = i10 % 128;
                int i11 = i10 % 2;
                mo4857(jSONObject, webView, activity);
                if (i11 == 0) {
                    int i12 = 76 / 0;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo6290(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                f1419 = (f1417 + 69) % 128;
                mo6290(jSONObject, webView, obj, activity);
                int i10 = f1417 + 97;
                f1419 = i10 % 128;
                if (i10 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo6294(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                f1419 = (f1417 + 45) % 128;
                mo6294(jSONObject, webView, obj, activity);
                f1419 = (f1417 + 13) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.l
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void mo6289(JSONObject jSONObject, WebView webView, Activity activity) {
                int i10 = f1417 + 39;
                f1419 = i10 % 128;
                m6301(m6302("虹瞦蘘䦑뜦쯃朖\udd83罚䁊슱팷", i10 % 2 == 0 ? 1 >>> (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) : (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern(), jSONObject, webView, null, activity);
                f1419 = (f1417 + 91) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.l, com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo6299(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                int i10 = f1419 + 77;
                f1417 = i10 % 128;
                int i11 = i10 % 2;
                mo6299(jSONObject, webView, obj, activity);
                if (i11 != 0) {
                    throw null;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.l
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void mo4855(JSONObject jSONObject, WebView webView, Activity activity) {
                int i10 = f1417 + 105;
                f1419 = i10 % 128;
                m6301((i10 % 2 == 0 ? m6302("ꕘ햕ꔹ\ueba2犩๋\uf74a䷚屧\ue27aܷ䍮垹\ue51bᷳ媞仄ￖᩑ凶", 1 >>> (KeyEvent.getMaxKeyCode() + 30)) : m6302("ꕘ햕ꔹ\ueba2犩๋\uf74a䷚屧\ue27aܷ䍮垹\ue51bᷳ媞仄ￖᩑ凶", 1 - (KeyEvent.getMaxKeyCode() >> 16))).intern(), jSONObject, webView, null, activity);
                f1417 = (f1419 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.l
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void mo6293(JSONObject jSONObject, WebView webView, Activity activity) {
                long packedPositionForChild;
                long j10;
                int i10 = f1417 + 57;
                f1419 = i10 % 128;
                if (i10 % 2 == 0) {
                    packedPositionForChild = ExpandableListView.getPackedPositionForChild(1, 0);
                    j10 = 1;
                } else {
                    packedPositionForChild = ExpandableListView.getPackedPositionForChild(0, 0);
                    j10 = 0;
                }
                m6301(m6302("鸉鸘鹿ꀢ꣱퐲\u0e62듬朄꧳\udd77멆泲꺛잪ꎗ", -(packedPositionForChild > j10 ? 1 : (packedPositionForChild == j10 ? 0 : -1))).intern(), jSONObject, webView, null, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.l
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void mo4857(JSONObject jSONObject, WebView webView, Activity activity) {
                char c10;
                int i10;
                int i11 = f1419 + 35;
                f1417 = i11 % 128;
                if (i11 % 2 != 0) {
                    c10 = '7';
                    i10 = 1;
                } else {
                    c10 = '0';
                    i10 = 0;
                }
                m6301(m6302("ꎶ켍ꏗ\uf13a麗蕪呂\ueed2媉\uf8e2谖\ue066兗ﾃ雒", -TextUtils.indexOf("", c10, i10)).intern(), jSONObject, webView, null, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.l
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void mo6294(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                String strM6302;
                int i10 = f1417 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
                f1419 = i10 % 128;
                if (i10 % 2 == 0) {
                    TextUtils.getOffsetAfter("", 0);
                    strM6302 = m6302("\u0bde⨔ிᐣ덥쾀ꋞᡋ\uf2fbᷨ웼\u16fe濫", 0);
                } else {
                    strM6302 = m6302("\u0bde⨔ிᐣ덥쾀ꋞᡋ\uf2fbᷨ웼\u16fe濫", 1 - TextUtils.getOffsetAfter("", 0));
                }
                m6301(strM6302.intern(), jSONObject, webView, obj, activity);
                int i11 = f1417 + 85;
                f1419 = i11 % 128;
                if (i11 % 2 == 0) {
                    int i12 = 28 / 0;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.l
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void mo6299(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                f1417 = (f1419 + 79) % 128;
                m6301(m6302("嚽犠囜䲗ᝲ殗\u0b0e놛꾘䕜拫뼮ꑁ䈍砾꛰봴壝羋", TextUtils.indexOf("", "", 0, 0) + 1).intern(), jSONObject, webView, obj, activity);
                f1419 = (f1417 + 71) % 128;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m6302(String str, int i10) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (h.f2260) {
                    try {
                        char[] cArrM6828 = h.m6828(f1418, cArr, i10);
                        h.f2262 = 4;
                        while (true) {
                            int i11 = h.f2262;
                            if (i11 < cArrM6828.length) {
                                h.f2261 = i11 - 4;
                                cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f1418));
                                h.f2262++;
                            } else {
                                str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.l
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            public final void mo6290(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                String strM6302;
                int i10 = f1419 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
                f1417 = i10 % 128;
                if (i10 % 2 != 0) {
                    View.MeasureSpec.makeMeasureSpec(1, 1);
                    strM6302 = m6302("㻢\u0bff㺕㗉\udbe7ꜣ俾\uf544쟆㰒깺ﯖ찟㭗뒵\ue206핣↦댙\ue966\udba4⠙멟\uefa3", 0);
                } else {
                    strM6302 = m6302("㻢\u0bff㺕㗉\udbe7ꜣ俾\uf544쟆㰒깺ﯖ찟㭗뒵\ue206핣↦댙\ue966\udba4⠙멟\uefa3", 1 - View.MeasureSpec.makeMeasureSpec(0, 0));
                }
                m6301(strM6302.intern(), jSONObject, webView, obj, activity);
                f1419 = (f1417 + 11) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ironsource.adqualitysdk.sdk.i.l
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void mo6297(JSONObject jSONObject, WebView webView, Activity activity) {
                int i10 = f1419 + 71;
                f1417 = i10 % 128;
                int i11 = i10 % 2;
                long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                if (i11 == 0) {
                    m6301(m6302("媎鳰嫭ꋖﾨ荽Ⱊ隗ꎭꬂ訟頩ꡳ걵郢", (jCurrentThreadTimeMillis > (-1L) ? 1 : (jCurrentThreadTimeMillis == (-1L) ? 0 : -1))).intern(), jSONObject, webView, null, activity);
                } else {
                    m6301(m6302("媎鳰嫭ꋖﾨ荽Ⱊ隗ꎭꬂ訟頩ꡳ걵郢", (jCurrentThreadTimeMillis > (-1L) ? 1 : (jCurrentThreadTimeMillis == (-1L) ? 0 : -1))).intern(), jSONObject, webView, null, activity);
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private void m6301(String str, JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                cq cqVar = cq.this;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m6302("\uef1b\ue53f\uef5a\udb0f峕 뀊ચᘡ틉⥓ж᷂햰㎧ᷲҌ콼㐺ᚹ\u0a4e웎㴭", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern());
                sb2.append(str);
                cq.m6258(cqVar, sb2.toString(), z10, false, Arrays.asList(jSONObject, webView, obj, activity));
                f1417 = (f1419 + 31) % 128;
            }
        };
        f1386 = (f1387 + 11) % 128;
        return lVar;
    }
}
