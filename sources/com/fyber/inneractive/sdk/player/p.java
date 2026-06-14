package com.fyber.inneractive.sdk.player;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements com.fyber.inneractive.sdk.player.controller.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.measurement.f f18255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18256b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18257c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18258d = false;

    public p(com.fyber.inneractive.sdk.measurement.f fVar) {
        this.f18255a = fVar;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void a(com.fyber.inneractive.sdk.player.mediaplayer.o oVar) {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void c(boolean z10) {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void d() {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void a(com.fyber.inneractive.sdk.player.enums.b bVar) {
        IAlog.a("MeasurementHelper onPlayerStateChanged=%s mBuffering=%s mPrepared=%s", bVar, String.valueOf(this.f18256b), String.valueOf(this.f18258d));
        if (this.f18255a != null) {
            int i10 = o.f18254a[bVar.ordinal()];
            if (i10 == 1) {
                this.f18258d = true;
                return;
            }
            if (i10 == 2) {
                if (this.f18258d) {
                    com.fyber.inneractive.sdk.measurement.f fVar = this.f18255a;
                    if (fVar.f16039c != null) {
                        IAlog.a("%s bufferStart", "OMVideo");
                        try {
                            fVar.f16039c.bufferStart();
                        } catch (Throwable th) {
                            fVar.a(th);
                        }
                    }
                    this.f18256b = true;
                    return;
                }
                return;
            }
            if (i10 != 3) {
                if (i10 == 4) {
                    com.fyber.inneractive.sdk.measurement.f fVar2 = this.f18255a;
                    if (fVar2.f16039c != null) {
                        IAlog.a("%s pause", "OMVideo");
                        try {
                            fVar2.f16039c.pause();
                        } catch (Throwable th2) {
                            fVar2.a(th2);
                        }
                    }
                    this.f18257c = true;
                    return;
                }
                if (i10 != 5) {
                    return;
                }
                com.fyber.inneractive.sdk.measurement.f fVar3 = this.f18255a;
                if (fVar3.f16039c != null) {
                    IAlog.a("%s complete", "OMVideo");
                    try {
                        fVar3.f16039c.complete();
                        return;
                    } catch (Throwable th3) {
                        fVar3.a(th3);
                        return;
                    }
                }
                return;
            }
            if (this.f18256b) {
                this.f18256b = false;
                com.fyber.inneractive.sdk.measurement.f fVar4 = this.f18255a;
                if (fVar4.f16039c != null) {
                    IAlog.a("%s bufferEnd", "OMVideo");
                    try {
                        fVar4.f16039c.bufferFinish();
                        return;
                    } catch (Throwable th4) {
                        fVar4.a(th4);
                        return;
                    }
                }
                return;
            }
            if (this.f18257c) {
                com.fyber.inneractive.sdk.measurement.f fVar5 = this.f18255a;
                if (fVar5.f16039c != null) {
                    IAlog.a("%s resume", "OMVideo");
                    try {
                        fVar5.f16039c.resume();
                    } catch (Throwable th5) {
                        fVar5.a(th5);
                    }
                }
                this.f18257c = false;
            }
        }
    }
}
