package com.fyber.inneractive.sdk.external;

import com.fyber.inneractive.sdk.flow.i;
import com.fyber.inneractive.sdk.network.t;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class InneractiveInfrastructureError extends InneractiveError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InneractiveErrorCode f15522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f15523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f15524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Exception f15525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f15526e;

    public InneractiveInfrastructureError(InneractiveErrorCode inneractiveErrorCode, i iVar) {
        this(inneractiveErrorCode, iVar, null);
    }

    public void addReportedError(t tVar) {
        this.f15526e.add(tVar);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveError
    public String description() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f15522a);
        if (this.f15524c != null) {
            sb2.append(" : ");
            sb2.append(this.f15524c);
        }
        return sb2.toString();
    }

    public Throwable getCause() {
        Exception exc = this.f15525d;
        return exc == null ? this.f15524c : exc;
    }

    public InneractiveErrorCode getErrorCode() {
        return this.f15522a;
    }

    public i getFyberMarketplaceAdLoadFailureReason() {
        return this.f15523b;
    }

    public boolean isErrorAlreadyReported(t tVar) {
        return this.f15526e.contains(tVar);
    }

    public void setCause(Exception exc) {
        this.f15525d = exc;
    }

    public InneractiveInfrastructureError(InneractiveErrorCode inneractiveErrorCode, i iVar, Throwable th) {
        this.f15526e = new ArrayList();
        this.f15522a = inneractiveErrorCode;
        this.f15523b = iVar;
        this.f15524c = th;
    }
}
