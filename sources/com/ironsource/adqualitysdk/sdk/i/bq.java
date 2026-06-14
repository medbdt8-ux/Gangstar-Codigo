package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.inmobi.ads.AdContainer;
import com.inmobi.ads.AdUnit;
import com.inmobi.media.ads.network.common.model.Ad;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.media.ads.network.common.model.AdSet;
import com.inmobi.media.ads.network.common.model.ContextData;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class bq extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f976 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f979 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int[] f978 = {431226961, 1635340987, -549452946, 1082978394, -880991296, -2126613384, 1079292018, -1608771790, -2036353619, 222694372, 2003139915, 356464024, -630838985, -683927, 1532855158, -777608983, 955054483, -2130892269};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f977 = 7;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f980 = {'c', 'o', 'm', '.', 'i', 'n', 'b', 'r', 'e', 'd', 'g', 'I', 'M', 'A', 't', 'v', 'y', 'C', 'a', 'P', 'l', 'T', 'p', 's', 'S', 'k', 'R', 'q', 'u', 'U', 'E', 'L', 'V', 'x', 'D', 'w', '_', 'K', 'Y', 'N', 'H', 'f', 'h', 'j', 'z', '{', '|', '}', '~'};

    public bq(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    static /* synthetic */ Enum m5669(String str) {
        int i10 = f979 + 21;
        f976 = i10 % 128;
        if (i10 % 2 == 0) {
            return m5674(str);
        }
        m5674(str);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.Enum m5671(java.lang.String r5) {
        /*
            int r0 = r5.hashCode()
            r1 = -1097819034(0xffffffffbe909c66, float:-0.28244323)
            java.lang.String r2 = ""
            r3 = 1
            if (r0 == r1) goto L3f
            r1 = 1554700484(0x5caad8c4, float:3.8471266E17)
            if (r0 == r1) goto L12
            goto L5a
        L12:
            r0 = 12
            int[] r0 = new int[r0]
            r0 = {x007e: FILL_ARRAY_DATA , data: [-477867886, 1430437434, -263873142, 60866761, 59811811, 781364059, -1862202404, -1883561779, -352975144, 807930634, -101468815, 745304044} // fill-array
            r1 = 48
            r4 = 0
            int r1 = android.text.TextUtils.indexOf(r2, r1, r4)
            int r1 = r1 + 22
            java.lang.String r0 = m5696(r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r5 = r5.equals(r0)
            if (r5 == r3) goto L31
            goto L5a
        L31:
            int r5 = com.ironsource.adqualitysdk.sdk.i.bq.f979
            int r5 = r5 + 125
            int r0 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.bq.f976 = r0
            int r5 = r5 % 2
            if (r5 == 0) goto L65
        L3d:
            r4 = r3
            goto L65
        L3f:
            r0 = 14
            int[] r0 = new int[r0]
            r0 = {x009a: FILL_ARRAY_DATA , data: [-477867886, 1430437434, -263873142, 60866761, 59811811, 781364059, 218547726, -1657867749, -908821242, -217495358, 747616953, -1013479150, -690673372, 1130910000} // fill-array
            int r1 = android.os.Process.getGidForName(r2)
            int r1 = r1 + 26
            java.lang.String r0 = m5696(r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r5 = r5.equals(r0)
            if (r5 == r3) goto L5c
        L5a:
            r4 = -1
            goto L65
        L5c:
            int r5 = com.ironsource.adqualitysdk.sdk.i.bq.f979
            int r5 = r5 + 93
            int r5 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.bq.f976 = r5
            goto L3d
        L65:
            if (r4 == 0) goto L7b
            r5 = 0
            if (r4 == r3) goto L6b
            return r5
        L6b:
            com.inmobi.ads.AdContainer$RenderingProperties$PlacementType r0 = com.inmobi.ads.AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN
            int r1 = com.ironsource.adqualitysdk.sdk.i.bq.f979
            int r1 = r1 + 91
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.bq.f976 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L7a
            return r0
        L7a:
            throw r5
        L7b:
            com.inmobi.ads.AdContainer$RenderingProperties$PlacementType r5 = com.inmobi.ads.AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bq.m5671(java.lang.String):java.lang.Enum");
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ Enum m5672(String str) {
        f976 = (f979 + 81) % 128;
        Enum enumM5675 = m5675(str);
        f976 = (f979 + 71) % 128;
        return enumM5675;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.Enum m5674(java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bq.m5674(java.lang.String):java.lang.Enum");
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static Enum m5675(String str) {
        int i10 = f976 + 43;
        f979 = i10 % 128;
        if (i10 % 2 == 0) {
            str.hashCode();
            throw null;
        }
        int iHashCode = str.hashCode();
        byte b10 = -1;
        if (iHashCode != 556003820) {
            if (iHashCode != 556062505) {
                if (iHashCode == 1382961856 && str.equals(m5696(new int[]{-1394583691, 939549176, 1422532252, 173993161, -176630796, -896883647, 2083983892, 2023881554, 440306889, 1429589904, -1880416566, 1902741681}, 22 - View.getDefaultSize(0, 0)).intern())) {
                    f979 = (f976 + 47) % 128;
                    b10 = 2;
                }
            } else if (str.equals(m5696(new int[]{-1394583691, 939549176, 1422532252, 173993161, -176630796, -896883647, -1862202404, -1883561779, 1501717740, -773406897, -1987795384, -2103262503}, TextUtils.indexOf("", "", 0) + 23).intern())) {
                f976 = (f979 + 97) % 128;
                b10 = 1;
            }
        } else if (str.equals(m5687("\u0014)(\b\f\u001b$\u001e\u000f(\u0018#\u0010!'\b(\u000b%)\u001a\u0007\u0099", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 23, (byte) (View.MeasureSpec.getSize(0) + 77)).intern())) {
            f979 = (f976 + 41) % 128;
            b10 = 0;
        }
        if (b10 == 0) {
            return AdUnit.AdMarkupType.AD_MARKUP_TYPE_INM_HTML;
        }
        if (b10 == 1) {
            return AdUnit.AdMarkupType.AD_MARKUP_TYPE_INM_JSON;
        }
        if (b10 != 2) {
            return null;
        }
        AdUnit.AdMarkupType adMarkupType = AdUnit.AdMarkupType.AD_MARKUP_TYPE_UNKNOWN;
        f976 = (f979 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return adMarkupType;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Object m5677(Ad ad2) {
        int i10 = f979 + 31;
        f976 = i10 % 128;
        int i11 = i10 % 2;
        Object objM5676 = m5676(ad2);
        if (i11 != 0) {
            int i12 = 11 / 0;
        }
        f976 = (f979 + 59) % 128;
        return objM5676;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ Object m5680(AdContainer adContainer) {
        int i10 = f976 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f979 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5691(adContainer);
        }
        m5691(adContainer);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ Object m5684(Ad ad2) {
        int i10 = f976 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f979 = i10 % 128;
        int i11 = i10 % 2;
        Object objM5688 = m5688(ad2);
        if (i11 == 0) {
            int i12 = 77 / 0;
        }
        int i13 = f976 + 5;
        f979 = i13 % 128;
        if (i13 % 2 != 0) {
            return objM5688;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ Object m5689(AdResponse adResponse) {
        f979 = (f976 + 9) % 128;
        Object objM5693 = m5693(adResponse);
        int i10 = f976 + 71;
        f979 = i10 % 128;
        if (i10 % 2 != 0) {
            return objM5693;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Enum m5690(String str) {
        int i10 = f976 + 17;
        f979 = i10 % 128;
        if (i10 % 2 == 0) {
            m5671(str);
            throw null;
        }
        Enum enumM5671 = m5671(str);
        int i11 = f979 + 59;
        f976 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 87 / 0;
        }
        return enumM5671;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static Object m5670(Ad ad2) {
        int i10 = f979 + 33;
        f976 = i10 % 128;
        if (i10 % 2 != 0) {
            ad2.getWebVast();
            throw null;
        }
        String webVast = ad2.getWebVast();
        f979 = (f976 + 109) % 128;
        return webVast;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static Object m5673(Ad ad2) {
        int i10 = f979 + 93;
        f976 = i10 % 128;
        if (i10 % 2 != 0) {
            ad2.getCreativeId();
            throw null;
        }
        String creativeId = ad2.getCreativeId();
        int i11 = f976 + 91;
        f979 = i11 % 128;
        if (i11 % 2 != 0) {
            return creativeId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Object m5678(AdResponse adResponse) {
        f976 = (f979 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        Object objM5682 = m5682(adResponse);
        f976 = (f979 + 81) % 128;
        return objM5682;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ Object m5681(Ad ad2) {
        int i10 = f979 + 33;
        f976 = i10 % 128;
        int i11 = i10 % 2;
        Object objM5670 = m5670(ad2);
        if (i11 != 0) {
            int i12 = 21 / 0;
        }
        return objM5670;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ Object m5685(AdSet adSet) {
        f976 = (f979 + 13) % 128;
        Object objM5694 = m5694(adSet);
        f979 = (f976 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return objM5694;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Object m5692(Ad ad2) {
        int i10 = f976 + 105;
        f979 = i10 % 128;
        if (i10 % 2 == 0) {
            m5673(ad2);
            throw null;
        }
        Object objM5673 = m5673(ad2);
        f976 = (f979 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return objM5673;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5687("\u000b\t\u000f\u0014\u000e\u0013\u0001\u0007\u0001\t\u0000\u0013\u0017\u000e\u001d\u000f!\u0002\u001e\u0000", 21 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (byte) (124 - View.MeasureSpec.makeMeasureSpec(0, 0))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5690((String) list.get(0));
            }
        });
        map.put(m5696(new int[]{1738448586, 5321521, -842668633, 1058504137, -1360769139, 1901402113, 1118457578, -1945579195, 1641887064, 1706286751}, 19 - View.resolveSize(0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5672((String) list.get(0));
            }
        });
        map.put(m5696(new int[]{-1301937942, -1559629184, -2092722506, -64385446, -491609709, 1450169125}, (-16777204) - Color.rgb(0, 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5680((AdContainer) list.get(0));
            }
        });
        map.put(m5687("\u000b\t\u0014\u0007\n\u0010\b\t\u0013\u000f\u0001\u0012\u0007\u0016\u000f\u0017Ð", Drawable.resolveOpacity(0, 0) + 17, (byte) (ExpandableListView.getPackedPositionType(0L) + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5669((String) list.get(0));
            }
        });
        map.put(m5696(new int[]{1147482939, 1144114544, 865174971, -949470392, 1827939416, -609188866, 1549931590, -1715834219}, (ViewConfiguration.getJumpTapTimeout() >> 16) + 14).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5678((AdResponse) list.get(0));
            }
        });
        map.put(m5696(new int[]{1738448586, 5321521, 1066124570, -471178603, -1445243334, 1564125318}, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 9).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5689((AdResponse) list.get(0));
            }
        });
        map.put(m5687("\u0002\u0019\u0016\f'\u000e\b\n\t\n", TextUtils.indexOf("", "") + 10, (byte) (15 - (ViewConfiguration.getTapTimeout() >> 16))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.14
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5685((AdSet) list.get(0));
            }
        });
        map.put(m5687("\u000b\t\u0014\u0007\u0010\u001e", 5 - TextUtils.indexOf((CharSequence) "", '0', 0), (byte) (View.resolveSizeAndState(0, 0, 0) + 32)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.12
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5679((AdSet) list.get(0));
            }
        });
        map.put(m5687("\u000b\t\u000f\u0012\u0002\u0006\u000f\u0007\u001c\u0013 \u0014\u000f\u0013", 14 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (byte) (77 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.13
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5684((Ad) list.get(0));
            }
        });
        map.put(m5696(new int[]{1638639968, -1362081979, -1603305299, -679213213, -569607151, 1143578737}, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 10).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5677((Ad) list.get(0));
            }
        });
        map.put(m5696(new int[]{947443877, 1224328334, 364678712, 888849319, 751683999, 1846950746}, 10 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5681((Ad) list.get(0));
            }
        });
        map.put(m5687("\u000b\t\u000f\u0012\b\t\u0013\u000f\u0001\u0012\t\f¬", 13 - View.MeasureSpec.makeMeasureSpec(0, 0), (byte) (72 - TextUtils.getTrimmedLength(""))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5692((Ad) list.get(0));
            }
        });
        map.put(m5687("\u000b\t\u0014\u0007\b\u0010\t\b\u0012\u0000\u0016\t\n\u0010\u0002\u0006\u000f\u0007\u0000\u0013", 20 - Color.argb(0, 0, 0, 0), (byte) (3 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bq.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bq.m5686((ContextData) list.get(0));
            }
        });
        f976 = (f979 + 105) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Object m5679(AdSet adSet) {
        f979 = (f976 + 73) % 128;
        Object objM5683 = m5683(adSet);
        int i10 = f979 + 37;
        f976 = i10 % 128;
        if (i10 % 2 == 0) {
            return objM5683;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Object m5682(AdResponse adResponse) {
        f976 = (f979 + 47) % 128;
        Long lValueOf = Long.valueOf(adResponse.getPlacementId());
        f976 = (f979 + 97) % 128;
        return lValueOf;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ Object m5686(ContextData contextData) {
        f976 = (f979 + 105) % 128;
        Object objM5695 = m5695(contextData);
        int i10 = f976 + 63;
        f979 = i10 % 128;
        if (i10 % 2 != 0) {
            return objM5695;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Object m5691(AdContainer adContainer) {
        f979 = (f976 + 33) % 128;
        Object dataModel = adContainer.getDataModel();
        int i10 = f979 + 1;
        f976 = i10 % 128;
        if (i10 % 2 == 0) {
            return dataModel;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Object m5683(AdSet adSet) {
        f976 = (f979 + 15) % 128;
        LinkedList ads = adSet.getAds();
        int i10 = f976 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f979 = i10 % 128;
        if (i10 % 2 != 0) {
            return ads;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Object m5693(AdResponse adResponse) {
        f979 = (f976 + 53) % 128;
        List adSets = adResponse.getAdSets();
        int i10 = f979 + 53;
        f976 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 14 / 0;
        }
        return adSets;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03a4  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r25) {
        /*
            Method dump skipped, instruction units count: 1476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bq.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Object m5694(AdSet adSet) {
        int i10 = f976 + 47;
        f979 = i10 % 128;
        int i11 = i10 % 2;
        Boolean boolValueOf = Boolean.valueOf(adSet.isRewarded());
        if (i11 == 0) {
            int i12 = 59 / 0;
        }
        f976 = (f979 + 55) % 128;
        return boolValueOf;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Object m5695(ContextData contextData) {
        f976 = (f979 + 51) % 128;
        String advertisedContent = contextData.getAdvertisedContent();
        f979 = (f976 + 61) % 128;
        return advertisedContent;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5696(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f978.clone();
                e.f1913 = 0;
                while (true) {
                    int i11 = e.f1913;
                    if (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        char c10 = (char) (i12 >> 16);
                        cArr[0] = c10;
                        char c11 = (char) i12;
                        cArr[1] = c11;
                        char c12 = (char) (iArr[i11 + 1] >> 16);
                        cArr[2] = c12;
                        char c13 = (char) iArr[i11 + 1];
                        cArr[3] = c13;
                        e.f1915 = (c10 << 16) + c11;
                        e.f1912 = (c12 << 16) + c13;
                        e.m6722(iArr2);
                        for (int i13 = 0; i13 < 16; i13++) {
                            int i14 = e.f1915 ^ iArr2[i13];
                            e.f1915 = i14;
                            e.f1912 = e.m6723(i14) ^ e.f1912;
                            int i15 = e.f1915;
                            e.f1915 = e.f1912;
                            e.f1912 = i15;
                        }
                        int i16 = e.f1915;
                        e.f1915 = e.f1912;
                        e.f1912 = i16;
                        e.f1912 = i16 ^ iArr2[16];
                        e.f1915 ^= iArr2[17];
                        int i17 = e.f1913;
                        int i18 = e.f1915;
                        cArr[0] = (char) (i18 >>> 16);
                        cArr[1] = (char) i18;
                        int i19 = e.f1912;
                        cArr[2] = (char) (i19 >>> 16);
                        cArr[3] = (char) i19;
                        e.m6722(iArr2);
                        int i20 = e.f1913;
                        cArr2[i20 << 1] = cArr[0];
                        cArr2[(i20 << 1) + 1] = cArr[1];
                        cArr2[(i20 << 1) + 2] = cArr[2];
                        cArr2[(i20 << 1) + 3] = cArr[3];
                        e.f1913 = i20 + 2;
                    } else {
                        str = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static Object m5676(Ad ad2) {
        f976 = (f979 + 71) % 128;
        Map rewards = ad2.getRewards();
        int i10 = f976 + 71;
        f979 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 48 / 0;
        }
        return rewards;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Object m5688(Ad ad2) {
        int i10 = f976 + 73;
        f979 = i10 % 128;
        if (i10 % 2 == 0) {
            ad2.getContextData();
            throw null;
        }
        ContextData contextData = ad2.getContextData();
        int i11 = f976 + 73;
        f979 = i11 % 128;
        if (i11 % 2 != 0) {
            return contextData;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        f979 = (f976 + 79) % 128;
        String version = InMobiSdk.getVersion();
        int i10 = f976 + 101;
        f979 = i10 % 128;
        if (i10 % 2 != 0) {
            return version;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5687(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f980;
                char c10 = f977;
                char[] cArr3 = new char[i10];
                if (i10 % 2 != 0) {
                    i10--;
                    cArr3[i10] = (char) (cArr[i10] - b10);
                }
                if (i10 > 1) {
                    g.f2130 = 0;
                    while (true) {
                        int i11 = g.f2130;
                        if (i11 >= i10) {
                            break;
                        }
                        g.f2127 = cArr[i11];
                        g.f2128 = cArr[g.f2130 + 1];
                        if (g.f2127 == g.f2128) {
                            cArr3[g.f2130] = (char) (g.f2127 - b10);
                            cArr3[g.f2130 + 1] = (char) (g.f2128 - b10);
                        } else {
                            g.f2129 = g.f2127 / c10;
                            g.f2125 = g.f2127 % c10;
                            g.f2131 = g.f2128 / c10;
                            g.f2126 = g.f2128 % c10;
                            if (g.f2125 == g.f2126) {
                                g.f2129 = ((g.f2129 + c10) - 1) % c10;
                                g.f2131 = ((g.f2131 + c10) - 1) % c10;
                                int i12 = (g.f2129 * c10) + g.f2125;
                                int i13 = (g.f2131 * c10) + g.f2126;
                                int i14 = g.f2130;
                                cArr3[i14] = cArr2[i12];
                                cArr3[i14 + 1] = cArr2[i13];
                            } else if (g.f2129 == g.f2131) {
                                g.f2125 = ((g.f2125 + c10) - 1) % c10;
                                g.f2126 = ((g.f2126 + c10) - 1) % c10;
                                int i15 = (g.f2129 * c10) + g.f2125;
                                int i16 = (g.f2131 * c10) + g.f2126;
                                int i17 = g.f2130;
                                cArr3[i17] = cArr2[i15];
                                cArr3[i17 + 1] = cArr2[i16];
                            } else {
                                int i18 = (g.f2129 * c10) + g.f2126;
                                int i19 = (g.f2131 * c10) + g.f2125;
                                int i20 = g.f2130;
                                cArr3[i20] = cArr2[i18];
                                cArr3[i20 + 1] = cArr2[i19];
                            }
                        }
                        g.f2130 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
