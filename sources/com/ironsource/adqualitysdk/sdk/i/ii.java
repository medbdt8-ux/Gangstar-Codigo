package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class ii {

    /* JADX INFO: renamed from: პ, reason: contains not printable characters */
    private static int f2483 = 0;

    /* JADX INFO: renamed from: Ꮭ, reason: contains not printable characters */
    private static int f2484 = 1;

    /* JADX INFO: renamed from: ᓮ, reason: contains not printable characters */
    private static long f2485;

    /* JADX INFO: renamed from: ᔱ, reason: contains not printable characters */
    private static char f2486;

    /* JADX INFO: renamed from: ᔲ, reason: contains not printable characters */
    private static char f2487;

    /* JADX INFO: renamed from: ᔹ, reason: contains not printable characters */
    private static char f2488;

    /* JADX INFO: renamed from: ᔺ, reason: contains not printable characters */
    private static char f2489;

    /* JADX INFO: renamed from: ᔽ, reason: contains not printable characters */
    public static final List<String> f2490;

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static String f2491;

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static String f2492;

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static String f2493;

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static String f2494;

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static String f2495;

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static String f2496;

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static String f2497;

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static String f2498;

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static String f2499;

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static String f2500;

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static String f2501;

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static String f2502;

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static String f2503;

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static String f2504;

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static String f2505;

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static String f2506;

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static String f2507;

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static String f2508;

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static String f2509;

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static String f2510;

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static String f2511;

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static String f2512;

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static String f2513;

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static String f2514;

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static String f2515;

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static String f2516;

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static String f2517;

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static String f2518;

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static String f2519;

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static String f2520;

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static String f2521;

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static String f2522;

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static String f2523;

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static String f2524;

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static String f2525;

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static String f2526;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static String f2527;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static String f2528;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static String f2529;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static String f2530;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static String f2531;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static String f2532;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static String f2533;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static String f2534;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static String f2535;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static String f2536;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static String f2537;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static String f2538;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static String f2539;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static String f2540;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String f2541;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static String f2542;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static String f2543;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String f2544;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String f2545;

    static {
        m7083();
        f2541 = m7084("宕ͪ\ue02f邏\ue601嚠豓씪靾蹽\udbc1늖", 11 - (ViewConfiguration.getScrollBarSize() >> 8)).intern();
        f2545 = m7084("宕ͪ㍮쫨", 3 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern();
        f2544 = m7082("葸⨏\ud8b9輧", 44651 - TextUtils.getOffsetAfter("", 0)).intern();
        f2543 = m7082("葩䙃\u0002싼賄了", 49711 - KeyEvent.keyCodeFromString("")).intern();
        f2542 = m7084("䗧䦴啲㫓旞若", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 5).intern();
        f2538 = m7082("葼攄", Drawable.resolveOpacity(0, 0) + 57727).intern();
        f2536 = m7084("䗵ᏺⰢ\uf49f뙭⽞", 6 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern();
        f2537 = m7082("葺៸ꍆ㻞쨮斄\uf115赯", 37781 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern();
        f2540 = m7082("葿㮤ﯵ묵筕㭱荒뫌稃", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 49102).intern();
        f2539 = m7084("浢纬볞遱‒죺훌놷", 8 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern();
        f2533 = m7082("葥꠴\udcceū㔃姑", AndroidCharacter.getMirror('0') + 11305).intern();
        f2531 = m7084("䩙齆㇆⁋퐭⍽ꑁ쨰扙⮠", 10 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
        f2534 = m7082("葩\udd29㛴辮\ue178", TextUtils.lastIndexOf("", '0', 0, 0) + 22854).intern();
        f2532 = m7084("䗧䦴겾舱\uf5cd◙", KeyEvent.normalizeMetaState(0) + 5).intern();
        f2535 = m7084("䗧䦴겾舱蓎糮", 6 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern();
        f2528 = m7084("축嬗\uf385䉚鵭崩യ۴", TextUtils.getCapsMode("", 0, 0) + 7).intern();
        f2526 = m7082("葮臸轔钢鈀龠ꗬꍋ", (Process.myTid() >> 22) + 1433).intern();
        f2530 = m7082("葫툹⣛蝼\udd17⮌艔\ud8ef", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 22109).intern();
        f2529 = m7084("\uecd7嚝稢簛累\udf07", (ViewConfiguration.getTapTimeout() >> 16) + 6).intern();
        f2527 = m7082("葫夁㺄ᰫ\uf185휉뒃", (ViewConfiguration.getScrollBarSize() >> 8) + 56701).intern();
        f2523 = m7082("葭긤탂煮ⵄ埦", 10831 - (Process.myTid() >> 22)).intern();
        f2521 = m7084("蒜讎ꓜￊ뙭⽞蓎糮", TextUtils.getTrimmedLength("") + 7).intern();
        f2522 = m7084("꽑禡➭ᶥ뙭⽞蓎糮", 7 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern();
        f2525 = m7082("葾緼睖梪戎摵巕", 63900 - MotionEvent.axisFromString("")).intern();
        f2524 = m7084("씐襳Ⱒ\uf49f뙭⽞蓎糮", TextUtils.getTrimmedLength("") + 7).intern();
        f2519 = m7082("葡﹪灱\uea50汆\ue62f堡", 31247 - ExpandableListView.getPackedPositionType(0L)).intern();
        f2520 = m7084("Ⲑ\udabc祱\ud9d6ع櫎", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 6).intern();
        f2516 = m7084("ᚧ\u05fa蒜讎ᧇ듊", (KeyEvent.getMaxKeyCode() >> 16) + 5).intern();
        f2517 = m7084("ᚧ\u05fa䧉賛\udbc1늖", 5 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern();
        f2518 = m7082("葡\ue9ad忭촹㍼", Color.rgb(0, 0, 0) + 16805313).intern();
        f2514 = m7084("ᚧ\u05fa뒋\ued18\ue82e묅", 5 - TextUtils.indexOf("", "", 0, 0)).intern();
        f2512 = m7082("葡薇螿膭", 490 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern();
        f2515 = m7084("ᚧ\u05fa䗧䦴ᧇ듊", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 6).intern();
        f2513 = m7084("ᚧ\u05fa탱\ueff8", View.MeasureSpec.makeMeasureSpec(0, 0) + 4).intern();
        f2511 = m7082("葡屃㐵ೱ\ue4c2벇镡洱", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 55344).intern();
        f2509 = m7082("葡겛햅ﺝ➺䢿熱骹", MotionEvent.axisFromString("") + 10488).intern();
        f2510 = m7082("葥쬌᪷樎맘ॺ壴꾐３", TextUtils.getOffsetAfter("", 0) + 20333).intern();
        f2508 = m7082("葍\uf2cb椇\ue079庨헓䱓몘㇅\ua83c❬鶪ᐐ", View.resolveSize(0, 0) + 30389).intern();
        f2507 = m7082("葀謶骕ꨁ릤줒\ud887\ue802ﾕ༛", 3967 - Color.alpha(0)).intern();
        f2506 = m7084("ꔦ\uf1c0蒜讎ﮗ䴰阣\udabf浢纬\uf2a9簻", MotionEvent.axisFromString("") + 12).intern();
        f2504 = m7084("ꔦ\uf1c0蒜讎ꪨ\ue1bc듸폒\ue02f邏\uf2a9簻", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 12).intern();
        f2502 = m7082("葀ﲲ疝\uee8d枷\ud89b冋쪧䎤쒾㶢", 30971 - (ViewConfiguration.getEdgeSlop() >> 16)).intern();
        f2501 = m7082("葀런\ue319ὗ䪿蛡눱\uee77ᦰ嗬腖", 13240 - ImageFormat.getBitsPerPixel(0)).intern();
        f2503 = m7084("ꔦ\uf1c0蒜讎u鬚\uf385䉚藴⽝뷈\uf44d\uf2a9簻", 13 - View.combineMeasuredStates(0, 0)).intern();
        f2505 = m7084("ꔦ\uf1c0蒜讎ሒ䗧袚㪸䩓嚕蓼쯊\ue02f邏", (Process.myPid() >> 22) + 14).intern();
        f2497 = m7082("葽숂࢟圑鶥\ue43b⊸椨", 18040 - ExpandableListView.getPackedPositionChild(0L)).intern();
        f2500 = m7084("鯾㷳蚑郇蒜讎犵\ue21fᚧ\u05fa", 10 - (Process.myTid() >> 22)).intern();
        f2498 = m7084("\ue00c귫", 1 - TextUtils.lastIndexOf("", '0', 0, 0)).intern();
        f2499 = m7082("葻ᖌꞤ", 37356 - TextUtils.lastIndexOf("", '0')).intern();
        f2496 = m7082("葩鿭덝", 7058 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern();
        f2493 = m7084("皥脬咐㚳嗡乆嚂솦時౯袚㪸쳚뀝", 14 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern();
        f2492 = m7084("浢纬涞쯢┸䃦蓼쯊", 8 - TextUtils.getOffsetBefore("", 0)).intern();
        f2495 = m7084("뒋\ued18ᧇ듊", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2).intern();
        f2491 = m7084("㦦䙁䡫甊", Drawable.resolveOpacity(0, 0) + 3).intern();
        f2494 = m7084("씐襳틺伔", 4 - KeyEvent.getDeadChar(0, 0)).intern();
        f2490 = Arrays.asList(m7084("䗧䦴㖳ꙥ㝠શ什蜘\uf2a9簻", 8 - Process.getGidForName("")).intern());
        f2484 = (f2483 + 29) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static void m7083() {
        f2489 = (char) 14927;
        f2487 = (char) 32239;
        f2486 = (char) 8205;
        f2488 = (char) 28134;
        f2485 = -2156132805414583288L;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7084(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2489)) ^ ((c11 >>> 5) + f2486)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2487) ^ ((c12 + i12) ^ ((c12 << 4) + f2488))));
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
    private static String m7082(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.f2026) {
            try {
                f.f2028 = i10;
                char[] cArr2 = new char[cArr.length];
                f.f2027 = 0;
                while (true) {
                    int i11 = f.f2027;
                    if (i11 < cArr.length) {
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2485);
                        f.f2027++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
