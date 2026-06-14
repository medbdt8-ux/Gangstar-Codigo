package com.bykv.vk.openvk.preload.geckox.statistic;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.ironsource.C3740ua;
import com.ironsource.N6;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static void a(com.bykv.vk.openvk.preload.geckox.b bVar, com.bykv.vk.openvk.preload.geckox.buffer.a.a aVar) {
        IStatisticMonitor iStatisticMonitorQ = bVar.q();
        if (iStatisticMonitorQ != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("params_for_special", "gecko");
                jSONObject.put("device_id", bVar.r());
                jSONObject.put(N6.F, 0);
                jSONObject.put("app_version", bVar.o());
                jSONObject.put("api_version", "v3");
                jSONObject.put(C3740ua.f39571b, bVar.k());
                jSONObject.put("x_tt_logid", aVar.f11380e);
                jSONObject.put("http_status", aVar.f11382g);
                jSONObject.put("err_msg", aVar.f11379d);
                if (TextUtils.isEmpty(aVar.f11380e)) {
                    jSONObject.put("deployments_info", aVar.f11377b);
                    jSONObject.put("local_info", aVar.f11376a);
                    jSONObject.put("custom_info", aVar.f11378c);
                } else {
                    jSONObject.put("deployments_info", "");
                    jSONObject.put("local_info", "");
                    jSONObject.put("custom_info", "");
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Build.VERSION.SDK_INT);
                jSONObject.put("os_version", sb2.toString());
                jSONObject.put("device_platform", "android");
                jSONObject.put("device_model", Build.MODEL);
                jSONObject.put(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, aVar.f11381f);
                iStatisticMonitorQ.upload("geckosdk_query_pkgs", jSONObject);
            } catch (Throwable th) {
                GeckoLogger.w("gecko-debug-tag", "UploadStatistic.upload:", th);
            }
        }
    }

    private static List<StatisticModel.PackageStatisticModel.DownloadFailRecords> b(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list;
    }

    private static Integer a(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return Integer.valueOf(list.size());
    }

    private static void a(com.bykv.vk.openvk.preload.geckox.statistic.model.a aVar, List<StatisticModel.PackageStatisticModel> list) {
        if (aVar.f11495z && aVar.A) {
            StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel);
            packageStatisticModel.statsType = 0;
            packageStatisticModel.accessKey = aVar.f11470a;
            packageStatisticModel.groupName = aVar.f11471b;
            packageStatisticModel.channel = aVar.f11472c;
            packageStatisticModel.f11468ac = aVar.f11483n;
            packageStatisticModel.f11469id = aVar.f11485p;
            packageStatisticModel.downloadRetryTimes = a(aVar.f11490u);
            packageStatisticModel.downloadUrl = aVar.f11489t;
            packageStatisticModel.downloadFailRecords = b(aVar.f11490u);
            packageStatisticModel.downloadDuration = Long.valueOf(aVar.f11492w - aVar.f11491v);
            if (aVar.B) {
                StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                list.add(packageStatisticModel2);
                packageStatisticModel2.accessKey = aVar.f11470a;
                packageStatisticModel2.groupName = aVar.f11471b;
                packageStatisticModel2.statsType = 2;
                packageStatisticModel2.f11469id = aVar.f11485p;
                packageStatisticModel2.channel = aVar.f11472c;
                packageStatisticModel2.activeCheckDuration = Long.valueOf(aVar.f11493x - aVar.f11492w);
                packageStatisticModel2.applyDuration = Long.valueOf(aVar.f11494y - aVar.f11493x);
                return;
            }
            StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel3);
            packageStatisticModel3.statsType = 3;
            packageStatisticModel3.accessKey = aVar.f11470a;
            packageStatisticModel3.groupName = aVar.f11471b;
            packageStatisticModel3.errCode = "500";
            packageStatisticModel3.f11469id = aVar.f11485p;
            packageStatisticModel3.channel = aVar.f11472c;
            packageStatisticModel3.errMsg = aVar.D;
            return;
        }
        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
        list.add(packageStatisticModel4);
        packageStatisticModel4.statsType = 1;
        packageStatisticModel4.accessKey = aVar.f11470a;
        packageStatisticModel4.groupName = aVar.f11471b;
        packageStatisticModel4.channel = aVar.f11472c;
        packageStatisticModel4.f11468ac = aVar.f11483n;
        packageStatisticModel4.f11469id = aVar.f11485p;
        packageStatisticModel4.downloadRetryTimes = a(aVar.f11490u);
        packageStatisticModel4.downloadUrl = aVar.f11489t;
        packageStatisticModel4.downloadFailRecords = b(aVar.f11490u);
        if (!aVar.f11495z) {
            packageStatisticModel4.errCode = "300";
            List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list2 = aVar.f11490u;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            packageStatisticModel4.errMsg = aVar.f11490u.get(0).reason;
            return;
        }
        if (aVar.A) {
            return;
        }
        packageStatisticModel4.errCode = "450";
        packageStatisticModel4.errMsg = aVar.C;
    }

    public static void a(final com.bykv.vk.openvk.preload.geckox.b bVar, a aVar) {
        StatisticModel statisticModel;
        ArrayList arrayList = new ArrayList();
        for (com.bykv.vk.openvk.preload.geckox.statistic.model.a aVar2 : aVar.a()) {
            if (aVar2.f11473d != null || aVar2.f11475f != 0) {
                if (aVar2.f11477h && aVar2.f11478i) {
                    StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel);
                    packageStatisticModel.statsType = 100;
                    packageStatisticModel.groupName = aVar2.f11471b;
                    packageStatisticModel.accessKey = aVar2.f11470a;
                    packageStatisticModel.channel = aVar2.f11472c;
                    packageStatisticModel.f11468ac = aVar2.f11483n;
                    packageStatisticModel.f11469id = aVar2.f11485p;
                    packageStatisticModel.patchId = aVar2.f11484o;
                    packageStatisticModel.downloadRetryTimes = a(aVar2.f11474e);
                    packageStatisticModel.downloadUrl = aVar2.f11473d;
                    packageStatisticModel.downloadFailRecords = b(aVar2.f11474e);
                    packageStatisticModel.downloadDuration = Long.valueOf(aVar2.f11476g - aVar2.f11475f);
                    if (!aVar2.f11479j) {
                        StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel2);
                        packageStatisticModel2.statsType = 100;
                        packageStatisticModel2.channel = aVar2.f11472c;
                        packageStatisticModel2.errCode = "403";
                        packageStatisticModel2.errMsg = aVar2.f11487r;
                        packageStatisticModel2.f11468ac = aVar2.f11483n;
                        packageStatisticModel2.patchId = aVar2.f11484o;
                        packageStatisticModel2.f11469id = aVar2.f11485p;
                        packageStatisticModel2.downloadRetryTimes = a(aVar2.f11474e);
                        packageStatisticModel2.downloadUrl = aVar2.f11473d;
                        packageStatisticModel2.downloadFailRecords = b(aVar2.f11474e);
                    } else if (aVar2.f11480k) {
                        StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel3);
                        packageStatisticModel3.accessKey = aVar2.f11470a;
                        packageStatisticModel3.groupName = aVar2.f11471b;
                        packageStatisticModel3.statsType = 102;
                        packageStatisticModel3.patchId = aVar2.f11484o;
                        packageStatisticModel3.f11469id = aVar2.f11485p;
                        packageStatisticModel3.channel = aVar2.f11472c;
                        packageStatisticModel3.activeCheckDuration = Long.valueOf(aVar2.f11481l - aVar2.f11476g);
                        packageStatisticModel3.applyDuration = Long.valueOf(aVar2.f11482m - aVar2.f11481l);
                    } else {
                        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel4);
                        packageStatisticModel4.accessKey = aVar2.f11470a;
                        packageStatisticModel4.groupName = aVar2.f11471b;
                        packageStatisticModel4.statsType = 103;
                        packageStatisticModel4.errCode = "501";
                        packageStatisticModel4.channel = aVar2.f11472c;
                        packageStatisticModel4.patchId = aVar2.f11484o;
                        packageStatisticModel4.f11469id = aVar2.f11485p;
                        packageStatisticModel4.errMsg = aVar2.f11488s;
                        a(aVar2, arrayList);
                    }
                } else {
                    StatisticModel.PackageStatisticModel packageStatisticModel5 = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel5);
                    packageStatisticModel5.statsType = 101;
                    packageStatisticModel5.accessKey = aVar2.f11470a;
                    packageStatisticModel5.groupName = aVar2.f11471b;
                    packageStatisticModel5.channel = aVar2.f11472c;
                    packageStatisticModel5.f11468ac = aVar2.f11483n;
                    packageStatisticModel5.patchId = aVar2.f11484o;
                    packageStatisticModel5.f11469id = aVar2.f11485p;
                    packageStatisticModel5.downloadRetryTimes = a(aVar2.f11474e);
                    packageStatisticModel5.downloadUrl = aVar2.f11473d;
                    packageStatisticModel5.downloadFailRecords = b(aVar2.f11474e);
                    if (!aVar2.f11477h) {
                        packageStatisticModel5.errCode = "301";
                        List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list = aVar2.f11474e;
                        if (list != null && !list.isEmpty()) {
                            packageStatisticModel5.errMsg = aVar2.f11474e.get(0).reason;
                        }
                    } else if (!aVar2.f11478i) {
                        packageStatisticModel5.errCode = "402";
                        packageStatisticModel5.errMsg = aVar2.f11486q;
                    }
                    a(aVar2, arrayList);
                }
            }
            a(aVar2, arrayList);
        }
        Context contextA = bVar.a();
        arrayList.addAll(com.bykv.vk.openvk.preload.geckox.a.a.a(contextA));
        if (arrayList.isEmpty()) {
            statisticModel = null;
        } else {
            Common common = new Common(bVar.k(), bVar.o(), bVar.r(), com.bykv.vk.openvk.preload.geckox.utils.a.b(contextA), e.a(contextA), bVar.l(), bVar.m());
            StatisticModel statisticModel2 = new StatisticModel();
            statisticModel2.common = common;
            statisticModel2.packages = arrayList;
            String string = UUID.randomUUID().toString();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((StatisticModel.PackageStatisticModel) it.next()).logId = string;
            }
            statisticModel = statisticModel2;
        }
        if (statisticModel == null || statisticModel.packages == null) {
            return;
        }
        IStatisticMonitor iStatisticMonitorQ = bVar.q();
        if (iStatisticMonitorQ != null) {
            try {
                for (StatisticModel.PackageStatisticModel packageStatisticModel6 : statisticModel.packages) {
                    Common common2 = statisticModel.common;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("params_for_special", "gecko");
                    jSONObject.put("region", common2.region);
                    jSONObject.put("err_code", packageStatisticModel6.errCode);
                    jSONObject.put("err_msg", packageStatisticModel6.errMsg);
                    jSONObject.put("sdk_version", common2.sdkVersion);
                    jSONObject.put("access_key", packageStatisticModel6.accessKey);
                    jSONObject.put("stats_type", packageStatisticModel6.statsType);
                    jSONObject.put("device_id", common2.deviceId);
                    Long l10 = packageStatisticModel6.patchId;
                    jSONObject.put("patch_id", l10 == null ? 0L : l10.longValue());
                    jSONObject.put("group_name", packageStatisticModel6.groupName);
                    jSONObject.put(N6.F, common2.os);
                    jSONObject.put("app_version", common2.appVersion);
                    jSONObject.put("device_model", common2.deviceModel);
                    jSONObject.put("channel", packageStatisticModel6.channel);
                    Long l11 = packageStatisticModel6.f11469id;
                    jSONObject.put("id", l11 == null ? 0L : l11.longValue());
                    jSONObject.put(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, common2.f11453ac);
                    Integer num = packageStatisticModel6.downloadRetryTimes;
                    jSONObject.put("download_retry_times", num == null ? 0 : num.intValue());
                    String str = packageStatisticModel6.downloadUrl;
                    Object obj = "";
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put(DownloadModel.DOWNLOAD_URL, str);
                    jSONObject.put("download_duration", packageStatisticModel6.downloadDuration);
                    List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list2 = packageStatisticModel6.downloadFailRecords;
                    if (list2 != null) {
                        obj = list2;
                    }
                    jSONObject.put("download_fail_records", obj);
                    jSONObject.put("log_id", packageStatisticModel6.logId);
                    Long l12 = packageStatisticModel6.activeCheckDuration;
                    jSONObject.put("active_check_duration", l12 == null ? 0L : l12.longValue());
                    Long l13 = packageStatisticModel6.applyDuration;
                    jSONObject.put("apply_duration", l13 == null ? 0L : l13.longValue());
                    iStatisticMonitorQ.upload("geckosdk_update_stats", jSONObject);
                }
            } catch (Throwable th) {
                GeckoLogger.w("gecko-debug-tag", "UploadStatistic.upload:", th);
            }
        }
        if (bVar.c()) {
            try {
                final String json = statisticModel.toJson();
                if (TextUtils.isEmpty(json)) {
                    return;
                }
                final String str2 = "https://" + bVar.j() + "/gecko/server/packages/stats";
                com.bykv.vk.openvk.preload.geckox.b.g().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        for (int i10 = 0; i10 < 3; i10++) {
                            try {
                                Response responseDoPost = bVar.i().doPost(str2, json);
                                if (responseDoPost.code != 200) {
                                    throw new NetworkErrorException("net work get failed, code: " + responseDoPost.code + ", url:" + str2);
                                }
                                if (new JSONObject(responseDoPost.body).getInt("status") == 0) {
                                    return;
                                }
                            } catch (Exception e10) {
                                GeckoLogger.w("gecko-debug-tag", "upload statistic:", e10);
                            }
                        }
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }
}
