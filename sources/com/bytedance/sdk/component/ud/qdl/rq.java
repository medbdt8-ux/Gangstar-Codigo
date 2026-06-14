package com.bytedance.sdk.component.ud.qdl;

import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class rq implements Cloneable {
    public TimeUnit lnr;
    public long mml;
    public long mo;
    public TimeUnit mzz;
    public List<jpc> qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    public long f12342ud;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    public TimeUnit f12343wd;

    public rq(qdl qdlVar) {
        this.f12342ud = qdlVar.f12344ud;
        this.mml = qdlVar.mml;
        this.mo = qdlVar.mo;
        List<jpc> list = qdlVar.qdl;
        this.lnr = qdlVar.lnr;
        this.mzz = qdlVar.mzz;
        this.f12343wd = qdlVar.f12345wd;
        this.qdl = list;
    }

    public abstract mml qdl();

    public abstract ud qdl(fs fsVar);

    public qdl ud() {
        return new qdl(this);
    }

    public static final class qdl {
        public TimeUnit lnr;
        public long mml;
        public long mo;
        public TimeUnit mzz;
        public final List<jpc> qdl;

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        public long f12344ud;

        /* JADX INFO: renamed from: wd, reason: collision with root package name */
        public TimeUnit f12345wd;

        public qdl() {
            this.qdl = new ArrayList();
            this.f12344ud = WorkRequest.MIN_BACKOFF_MILLIS;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.lnr = timeUnit;
            this.mml = WorkRequest.MIN_BACKOFF_MILLIS;
            this.mzz = timeUnit;
            this.mo = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f12345wd = timeUnit;
        }

        public qdl lnr(long j10, TimeUnit timeUnit) {
            this.mo = j10;
            this.f12345wd = timeUnit;
            return this;
        }

        public qdl qdl(long j10, TimeUnit timeUnit) {
            this.f12344ud = j10;
            this.lnr = timeUnit;
            return this;
        }

        public qdl ud(long j10, TimeUnit timeUnit) {
            this.mml = j10;
            this.mzz = timeUnit;
            return this;
        }

        public qdl qdl(jpc jpcVar) {
            this.qdl.add(jpcVar);
            return this;
        }

        public rq qdl() {
            return com.bytedance.sdk.component.ud.qdl.qdl.qdl.qdl(this);
        }

        public qdl(String str) {
            this.qdl = new ArrayList();
            this.f12344ud = WorkRequest.MIN_BACKOFF_MILLIS;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.lnr = timeUnit;
            this.mml = WorkRequest.MIN_BACKOFF_MILLIS;
            this.mzz = timeUnit;
            this.mo = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f12345wd = timeUnit;
        }

        public qdl(rq rqVar) {
            this.qdl = new ArrayList();
            this.f12344ud = WorkRequest.MIN_BACKOFF_MILLIS;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.lnr = timeUnit;
            this.mml = WorkRequest.MIN_BACKOFF_MILLIS;
            this.mzz = timeUnit;
            this.mo = WorkRequest.MIN_BACKOFF_MILLIS;
            this.f12345wd = timeUnit;
            this.f12344ud = rqVar.f12342ud;
            this.lnr = rqVar.lnr;
            this.mml = rqVar.mml;
            this.mzz = rqVar.mzz;
            this.mo = rqVar.mo;
            this.f12345wd = rqVar.f12343wd;
        }
    }
}
