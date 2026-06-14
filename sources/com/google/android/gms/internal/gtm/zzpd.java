package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.applovin.sdk.AppLovinEventParameters;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.ironsource.C3411b4;
import com.tapjoy.TJAdUnitConstants;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
@VisibleForTesting
public final class zzpd extends zzjv {
    private static final String zza = zza.UNIVERSAL_ANALYTICS.toString();
    private static final List<String> zzb = Arrays.asList(ProductAction.ACTION_DETAIL, "checkout", ProductAction.ACTION_CHECKOUT_OPTION, "click", ProductAction.ACTION_ADD, ProductAction.ACTION_REMOVE, ProductAction.ACTION_PURCHASE, ProductAction.ACTION_REFUND);
    private static final Pattern zzc = Pattern.compile("dimension(\\d+)");
    private static final Pattern zzd = Pattern.compile("metric(\\d+)");
    private static final Set<String> zze = CollectionUtils.setOf("", "0", TJAdUnitConstants.String.FALSE);
    private static final Map<String, String> zzf = CollectionUtils.mapOf("transactionId", "&ti", "transactionAffiliation", "&ta", "transactionTax", "&tt", "transactionShipping", "&ts", "transactionTotal", "&tr", "transactionCurrency", "&cu");
    private static final Map<String, String> zzg = CollectionUtils.mapOf("name", "&in", AppLovinEventParameters.PRODUCT_IDENTIFIER, "&ic", "category", "&iv", "price", "&ip", "quantity", "&iq", "currency", "&cu");
    private final zzjp zzh;
    private final zzhy zzi;
    private Map<String, Object> zzj;

    public zzpd(Context context, zzhy zzhyVar) {
        zzjp zzjpVar = new zzjp(context);
        this.zzi = zzhyVar;
        this.zzh = zzjpVar;
    }

    private static final Map<String, String> zzb(zzqw<?> zzqwVar) {
        Preconditions.checkNotNull(zzqwVar);
        Preconditions.checkArgument(zzqwVar instanceof zzre);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zzri.zze(zzqwVar);
        Object objZzg = zzri.zzg(zzqwVar);
        Preconditions.checkState(objZzg instanceof Map);
        for (Map.Entry entry : ((Map) objZzg).entrySet()) {
            linkedHashMap.put(entry.getKey().toString(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    private static final Double zzc(Object obj) {
        if (obj instanceof String) {
            try {
                return Double.valueOf((String) obj);
            } catch (NumberFormatException e10) {
                String strValueOf = String.valueOf(e10.getMessage());
                throw new RuntimeException(strValueOf.length() != 0 ? "Cannot convert the object to Double: ".concat(strValueOf) : new String("Cannot convert the object to Double: "));
            }
        }
        if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        String strValueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(strValueOf2.length() != 0 ? "Cannot convert the object to Double: ".concat(strValueOf2) : new String("Cannot convert the object to Double: "));
    }

    private static final Integer zze(Object obj) {
        if (obj instanceof String) {
            try {
                return Integer.valueOf((String) obj);
            } catch (NumberFormatException e10) {
                String strValueOf = String.valueOf(e10.getMessage());
                throw new RuntimeException(strValueOf.length() != 0 ? "Cannot convert the object to Integer: ".concat(strValueOf) : new String("Cannot convert the object to Integer: "));
            }
        }
        if (obj instanceof Double) {
            return Integer.valueOf(((Double) obj).intValue());
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        String strValueOf2 = String.valueOf(obj.toString());
        throw new RuntimeException(strValueOf2.length() != 0 ? "Cannot convert the object to Integer: ".concat(strValueOf2) : new String("Cannot convert the object to Integer: "));
    }

    private static final Map<String, String> zzf(zzqw<?> zzqwVar) {
        Map<String, String> mapZzb = zzb(zzqwVar);
        String str = mapZzb.get("&aip");
        if (str != null && zze.contains(str.toLowerCase())) {
            mapZzb.remove("&aip");
        }
        return mapZzb;
    }

    private static final Product zzg(Map<String, Object> map) {
        Product product = new Product();
        Object obj = map.get("id");
        if (obj != null) {
            product.setId(String.valueOf(obj));
        }
        Object obj2 = map.get("name");
        if (obj2 != null) {
            product.setName(String.valueOf(obj2));
        }
        Object obj3 = map.get("brand");
        if (obj3 != null) {
            product.setBrand(String.valueOf(obj3));
        }
        Object obj4 = map.get("category");
        if (obj4 != null) {
            product.setCategory(String.valueOf(obj4));
        }
        Object obj5 = map.get("variant");
        if (obj5 != null) {
            product.setVariant(String.valueOf(obj5));
        }
        Object obj6 = map.get("coupon");
        if (obj6 != null) {
            product.setCouponCode(String.valueOf(obj6));
        }
        Object obj7 = map.get(C3411b4.i.L);
        if (obj7 != null) {
            product.setPosition(zze(obj7).intValue());
        }
        Object obj8 = map.get("price");
        if (obj8 != null) {
            product.setPrice(zzc(obj8).doubleValue());
        }
        Object obj9 = map.get("quantity");
        if (obj9 != null) {
            product.setQuantity(zze(obj9).intValue());
        }
        for (String str : map.keySet()) {
            Matcher matcher = zzc.matcher(str);
            if (matcher.matches()) {
                try {
                    product.setCustomDimension(Integer.parseInt(matcher.group(1)), String.valueOf(map.get(str)));
                } catch (NumberFormatException unused) {
                    String strValueOf = String.valueOf(str);
                    zzhl.zze(strValueOf.length() != 0 ? "illegal number in custom dimension value: ".concat(strValueOf) : new String("illegal number in custom dimension value: "));
                }
            } else {
                Matcher matcher2 = zzd.matcher(str);
                if (matcher2.matches()) {
                    try {
                        product.setCustomMetric(Integer.parseInt(matcher2.group(1)), zze(map.get(str)).intValue());
                    } catch (NumberFormatException unused2) {
                        String strValueOf2 = String.valueOf(str);
                        zzhl.zze(strValueOf2.length() != 0 ? "illegal number in custom metric value: ".concat(strValueOf2) : new String("illegal number in custom metric value: "));
                    }
                }
            }
        }
        return product;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x021f, code lost:
    
        r6 = (java.util.Map) r9.get(r5);
        r0 = (java.util.List) r6.get("products");
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x022e, code lost:
    
        if (r0 == null) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0230, code lost:
    
        r7 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0238, code lost:
    
        if (r7.hasNext() == false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0240, code lost:
    
        r2.addProduct(zzg((java.util.Map) r7.next()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0248, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0249, code lost:
    
        r0 = java.lang.String.valueOf(r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0255, code lost:
    
        if (r0.length() != 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0257, code lost:
    
        r0 = "Failed to extract a product from event data. ".concat(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x025c, code lost:
    
        r0 = new java.lang.String("Failed to extract a product from event data. ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0261, code lost:
    
        com.google.android.gms.internal.gtm.zzhl.zza(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0269, code lost:
    
        if (r6.containsKey("actionField") == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x026b, code lost:
    
        r0 = (java.util.Map) r6.get("actionField");
        r3 = new com.google.android.gms.analytics.ecommerce.ProductAction(r5);
        r4 = r0.get("id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x027a, code lost:
    
        if (r4 == null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x027c, code lost:
    
        r3.setTransactionId(java.lang.String.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0284, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0287, code lost:
    
        r4 = r0.get("affiliation");
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x028d, code lost:
    
        if (r4 == null) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x028f, code lost:
    
        r3.setTransactionAffiliation(java.lang.String.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0296, code lost:
    
        r4 = r0.get("coupon");
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x029c, code lost:
    
        if (r4 == null) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x029e, code lost:
    
        r3.setTransactionCouponCode(java.lang.String.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02a5, code lost:
    
        r4 = r0.get("list");
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02a9, code lost:
    
        if (r4 == null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02ab, code lost:
    
        r3.setProductActionList(java.lang.String.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02b2, code lost:
    
        r4 = r0.get("option");
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02b8, code lost:
    
        if (r4 == null) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02ba, code lost:
    
        r3.setCheckoutOptions(java.lang.String.valueOf(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02c1, code lost:
    
        r4 = r0.get("revenue");
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02c7, code lost:
    
        if (r4 == null) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02c9, code lost:
    
        r3.setTransactionRevenue(zzc(r4).doubleValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02d4, code lost:
    
        r4 = r0.get("tax");
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02da, code lost:
    
        if (r4 == null) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02dc, code lost:
    
        r3.setTransactionTax(zzc(r4).doubleValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02e7, code lost:
    
        r4 = r0.get("shipping");
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02ed, code lost:
    
        if (r4 == null) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02ef, code lost:
    
        r3.setTransactionShipping(zzc(r4).doubleValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x02fa, code lost:
    
        r0 = r0.get("step");
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0300, code lost:
    
        if (r0 == null) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0302, code lost:
    
        r3.setCheckoutStep(zze(r0).intValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x030e, code lost:
    
        r3 = new com.google.android.gms.analytics.ecommerce.ProductAction(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0313, code lost:
    
        r2.setProductAction(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0317, code lost:
    
        r0 = java.lang.String.valueOf(r0.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0325, code lost:
    
        if (r0.length() != 0) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0327, code lost:
    
        r0 = "Failed to extract a product action from event data. ".concat(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x032c, code lost:
    
        r0 = new java.lang.String("Failed to extract a product action from event data. ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0331, code lost:
    
        com.google.android.gms.internal.gtm.zzhl.zza(r0);
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0213 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:7:0x001c, B:9:0x0030, B:15:0x0041, B:19:0x004e, B:23:0x0056, B:27:0x005e, B:31:0x006b, B:35:0x0078, B:40:0x0084, B:42:0x008e, B:44:0x0097, B:48:0x009e, B:50:0x00a3, B:54:0x00aa, B:56:0x00af, B:60:0x00b8, B:63:0x00d4, B:65:0x00e6, B:67:0x00f6, B:69:0x00fa, B:71:0x0104, B:73:0x010e, B:74:0x0111, B:77:0x011f, B:78:0x0125, B:80:0x012b, B:81:0x0131, B:84:0x0140, B:86:0x014e, B:88:0x0158, B:87:0x0153, B:89:0x015c, B:92:0x0164, B:100:0x0189, B:101:0x018d, B:103:0x0193, B:104:0x0199, B:106:0x01a6, B:109:0x01ac, B:111:0x01b4, B:112:0x01b7, B:114:0x01c1, B:115:0x01c4, B:117:0x01ce, B:118:0x01d1, B:120:0x01d5, B:122:0x01e5, B:124:0x01ef, B:123:0x01ea, B:125:0x01f3, B:128:0x01fb, B:129:0x0202, B:130:0x0207, B:131:0x020d, B:133:0x0213, B:135:0x021f, B:137:0x0230, B:138:0x0234, B:140:0x023a, B:141:0x0240, B:144:0x0249, B:146:0x0257, B:148:0x0261, B:147:0x025c, B:150:0x0265, B:152:0x026b, B:154:0x027c, B:157:0x0287, B:159:0x028f, B:160:0x0296, B:162:0x029e, B:163:0x02a5, B:165:0x02ab, B:166:0x02b2, B:168:0x02ba, B:169:0x02c1, B:171:0x02c9, B:172:0x02d4, B:174:0x02dc, B:175:0x02e7, B:177:0x02ef, B:178:0x02fa, B:180:0x0302, B:182:0x0313, B:181:0x030e, B:184:0x0317, B:186:0x0327, B:188:0x0331, B:187:0x032c, B:93:0x0171, B:95:0x0177, B:189:0x0334, B:66:0x00ef, B:191:0x033e, B:193:0x0344, B:194:0x034c, B:196:0x0352, B:198:0x035e, B:199:0x0364, B:200:0x0369, B:202:0x0376, B:206:0x0380, B:207:0x0388, B:209:0x038e, B:211:0x03a2, B:212:0x03ac, B:226:0x03de, B:227:0x03e2, B:229:0x03e8, B:231:0x03f4, B:232:0x03fb, B:234:0x040f, B:236:0x0416, B:237:0x041e, B:239:0x0424, B:241:0x0434, B:242:0x0442, B:235:0x0412, B:243:0x0448, B:244:0x044c, B:246:0x0452, B:215:0x03bb, B:217:0x03bf, B:218:0x03c5, B:220:0x03cb, B:223:0x03d4, B:224:0x03db, B:247:0x045c, B:248:0x0463, B:205:0x037c, B:249:0x0464, B:250:0x046b, B:41:0x0087, B:37:0x007d, B:32:0x006e, B:28:0x0061, B:24:0x0059, B:20:0x0051, B:16:0x0044, B:12:0x0037), top: B:258:0x001c, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0452 A[Catch: all -> 0x0033, IllegalArgumentException -> 0x0379, LOOP:7: B:244:0x044c->B:246:0x0452, LOOP_END, TryCatch #5 {IllegalArgumentException -> 0x0379, blocks: (B:200:0x0369, B:202:0x0376, B:206:0x0380, B:207:0x0388, B:209:0x038e, B:211:0x03a2, B:212:0x03ac, B:226:0x03de, B:227:0x03e2, B:229:0x03e8, B:231:0x03f4, B:232:0x03fb, B:234:0x040f, B:236:0x0416, B:237:0x041e, B:239:0x0424, B:241:0x0434, B:242:0x0442, B:235:0x0412, B:243:0x0448, B:244:0x044c, B:246:0x0452, B:215:0x03bb, B:217:0x03bf, B:218:0x03c5, B:220:0x03cb, B:223:0x03d4, B:224:0x03db, B:247:0x045c, B:248:0x0463, B:205:0x037c), top: B:265:0x0369, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0334 A[EDGE_INSN: B:275:0x0334->B:189:0x0334 BREAK  A[LOOP:2: B:131:0x020d->B:277:?], SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzjv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final com.google.android.gms.internal.gtm.zzqw<?> zza(com.google.android.gms.internal.gtm.zzib r19, com.google.android.gms.internal.gtm.zzqw<?>... r20) {
        /*
            Method dump skipped, instruction units count: 1146
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzpd.zza(com.google.android.gms.internal.gtm.zzib, com.google.android.gms.internal.gtm.zzqw[]):com.google.android.gms.internal.gtm.zzqw");
    }
}
