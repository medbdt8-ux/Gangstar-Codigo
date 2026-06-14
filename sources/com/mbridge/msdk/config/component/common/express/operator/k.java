package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f40601b = Arrays.asList("mathabs", "mathCeil", "mathFloor", "mathRound", "mathPow", "mathSqrt", "mathAtan2", "randomNumber");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f40602a;

    public k(com.mbridge.msdk.config.component.common.express.operator.parts.c cVar) {
        this.f40602a = cVar;
    }

    private Object a(double d10) {
        return (Double.isNaN(d10) || Double.isInfinite(d10)) ? Double.valueOf(d10) : d10 == Math.floor(d10) ? Integer.valueOf((int) d10) : Double.valueOf(b(d10));
    }

    private double b(double d10) {
        return new BigDecimal(d10).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:116)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:71)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085 A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091 A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5 A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9 A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3 A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00db A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0112 A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0133 A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0141 A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014e A[Catch: Exception -> 0x008e, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015b A[Catch: Exception -> 0x008e, TRY_LEAVE, TryCatch #1 {Exception -> 0x008e, blocks: (B:44:0x007d, B:45:0x0081, B:74:0x00d8, B:75:0x00db, B:79:0x00e4, B:81:0x00f9, B:84:0x0100, B:85:0x010d, B:87:0x0112, B:90:0x0121, B:91:0x012e, B:93:0x0133, B:95:0x0141, B:97:0x014e, B:99:0x015b, B:47:0x0085, B:52:0x0091, B:55:0x009b, B:58:0x00a5, B:61:0x00af, B:64:0x00b9, B:67:0x00c3, B:70:0x00cd), top: B:105:0x007d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(java.lang.String r12, java.lang.Object r13, java.util.List<java.lang.Object> r14) {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.config.component.common.express.operator.k.b(java.lang.String, java.lang.Object, java.util.List):com.mbridge.msdk.config.component.common.express.operator.parts.a");
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String str, Object obj, List<Object> list) {
        if (TextUtils.isEmpty(str)) {
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
        }
        Iterator<String> it = f40601b.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return b(str, obj, list);
            }
        }
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }
}
