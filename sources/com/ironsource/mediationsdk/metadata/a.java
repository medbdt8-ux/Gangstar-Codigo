package com.ironsource.mediationsdk.metadata;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f38139a = "do_not_sell";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f38140b = "is_child_directed";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f38141c = "is_deviceid_optout";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f38142d = "google_family_self_certified_sdks";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f38143e = "iiqf";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f38144f = "is_test_suite";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f38145g = "true";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final String f38146h = "false";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f38147i = "google_water_mark";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f38148j = "enable";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Set<String> f38149k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final Set<String> f38150l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final Set<String> f38151m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f38152n = 2048;

    static {
        HashSet hashSet = new HashSet(Arrays.asList(f38140b, f38141c, f38144f, f38142d, f38143e));
        f38149k = hashSet;
        f38150l = new HashSet(Arrays.asList(f38141c, f38142d, f38144f, f38143e));
        HashSet hashSet2 = new HashSet(hashSet);
        f38151m = hashSet2;
        hashSet2.add(f38139a);
    }
}
