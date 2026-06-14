package com.mbridge.msdk.tracker;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class i implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static String f45681i = "CREATE TABLE IF NOT EXISTS %s (id INTEGER PRIMARY KEY,uuid TEXT,name TEXT,type INTEGER,time_stamp INTEGER,duration INTEGER,properties TEXT,priority INTEGER,state INTEGER,invalid_time INTEGER,ignore_max_timeout INTEGER,ignore_max_retry_times INTEGER,report_error_message TEXT,report_count INTEGER)";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static String f45682j = "DROP TABLE IF EXISTS %s";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f45683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f45686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f45687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45688f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f45689g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f45690h;

    public i(e eVar) {
        this.f45683a = eVar;
        this.f45686d = eVar.n();
    }

    public void a(boolean z10) {
        this.f45689g = z10;
    }

    public void b(boolean z10) {
        this.f45688f = z10;
    }

    public e d() {
        return this.f45683a;
    }

    public long g() {
        return this.f45687e;
    }

    public int h() {
        return this.f45684b;
    }

    public String i() {
        return this.f45690h;
    }

    public int j() {
        return this.f45685c;
    }

    public String k() {
        return this.f45686d;
    }

    public boolean l() {
        return this.f45689g;
    }

    public boolean m() {
        return this.f45688f;
    }

    public void a(int i10) {
        this.f45684b = i10;
    }

    public void b(int i10) {
        this.f45685c = i10;
    }

    public void a(long j10) {
        this.f45687e = j10;
    }

    public void a(String str) {
        this.f45690h = str;
    }
}
