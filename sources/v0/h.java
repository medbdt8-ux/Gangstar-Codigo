package v0;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t0.d f82815c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t0.a f82816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f1.a f82817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.digitalturbine.ignite.authenticator.parsers.b f82818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t0.c f82819h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x0.a f82820i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f82821j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f82822k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f82823l;

    public h(a aVar, boolean z10, boolean z11, y0.a aVar2, t0.a aVar3) {
        super(aVar, aVar2);
        this.f82821j = false;
        this.f82822k = false;
        this.f82823l = new AtomicBoolean(false);
        this.f82816e = aVar3;
        this.f82821j = z10;
        this.f82818g = new com.digitalturbine.ignite.authenticator.parsers.b();
        this.f82817f = new f1.a(aVar.g());
        this.f82822k = z11;
        if (z11) {
            this.f82815c = new t0.d(aVar.g(), this, this);
        }
    }

    @Override // v0.f, v0.a
    public final void a(ComponentName componentName, IBinder iBinder) {
        y0.a aVar;
        boolean zJ = this.f82813a.j();
        if (!zJ && (aVar = this.f82814b) != null) {
            aVar.onOdtUnsupported();
        }
        if (this.f82815c != null && this.f82813a.j() && this.f82822k) {
            this.f82815c.a();
        }
        if (zJ || this.f82821j) {
            super.a(componentName, iBinder);
        }
    }

    @Override // v0.f, v0.a
    public final void b() {
        if (this.f82819h == null) {
            Object[] objArr = {"OneDTAuthenticator"};
            a1.a aVar = com.digitalturbine.ignite.authenticator.logger.a.f13519b.f13520a;
            if (aVar != null) {
                aVar.i("%s : initializing new Ignite authentication session", objArr);
            }
            f1.a aVar2 = this.f82817f;
            aVar2.getClass();
            try {
                aVar2.f54679b.a();
            } catch (IOException e10) {
                e = e10;
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (InvalidAlgorithmParameterException e11) {
                e = e11;
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (InvalidKeyException e12) {
                e = e12;
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (KeyStoreException e13) {
                e = e13;
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (NoSuchAlgorithmException e14) {
                e = e14;
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (NoSuchProviderException e15) {
                e = e15;
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (UnrecoverableEntryException e16) {
                e = e16;
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (CertificateException e17) {
                e = e17;
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (NoSuchPaddingException e18) {
                e = e18;
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            } catch (Exception e19) {
                com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ENCRYPTION_EXCEPTION, com.digitalturbine.ignite.authenticator.utils.events.a.a(e19, com.digitalturbine.ignite.authenticator.events.c.FAILED_INIT_ENCRYPTION));
            }
            String strA = this.f82817f.a();
            this.f82818g.getClass();
            t0.c cVarA = com.digitalturbine.ignite.authenticator.parsers.b.a(strA);
            this.f82819h = cVarA;
            if (cVarA.f82589b > TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis())) {
                com.digitalturbine.ignite.authenticator.logger.a.a("%s : One DT resolved from cache", "OneDTAuthenticator");
                t0.c cVar = this.f82819h;
                t0.a aVar3 = this.f82816e;
                if (aVar3 != null) {
                    com.digitalturbine.ignite.authenticator.logger.a.a("%s : setting one dt entity", "IgniteManager");
                    aVar3.f82586b = cVar;
                }
            } else {
                this.f82823l.set(true);
            }
        }
        if (this.f82822k && this.f82815c == null) {
            com.digitalturbine.ignite.authenticator.logger.a.b("%s : unable to authenticate: authenticator destroyed", "OneDTAuthenticator");
            a("Unable to authenticate: authenticator destroyed");
            return;
        }
        if (!this.f82821j && !this.f82823l.get()) {
            if (this.f82822k) {
                this.f82815c.a();
            }
        } else {
            Object[] objArr2 = {"OneDTAuthenticator"};
            a1.a aVar4 = com.digitalturbine.ignite.authenticator.logger.a.f13519b.f13520a;
            if (aVar4 != null) {
                aVar4.i("%s : will try to authenticate with Ignite if didn't done yet", objArr2);
            }
            this.f82813a.b();
        }
    }

    @Override // v0.f, v0.a
    public final void c(String str) {
        super.c(str);
        if (this.f82813a.h() && this.f82823l.get() && this.f82813a.j()) {
            this.f82823l.set(false);
            m();
        }
    }

    @Override // v0.f, v0.a
    public final String d() {
        a aVar = this.f82813a;
        if (aVar instanceof f) {
            return aVar.d();
        }
        return null;
    }

    @Override // v0.f, v0.a
    public final void destroy() {
        this.f82816e = null;
        t0.d dVar = this.f82815c;
        if (dVar != null) {
            b1.a aVar = dVar.f82590a;
            if (aVar != null && aVar.f4878b) {
                dVar.f82591b.unregisterReceiver(aVar);
                dVar.f82590a.f4878b = false;
            }
            b1.a aVar2 = dVar.f82590a;
            if (aVar2 != null) {
                aVar2.f4877a = null;
                dVar.f82590a = null;
            }
            dVar.f82592c = null;
            dVar.f82591b = null;
            dVar.f82593d = null;
            this.f82815c = null;
        }
        x0.a aVar3 = this.f82820i;
        if (aVar3 != null) {
            u0.b bVar = aVar3.f83202b;
            if (bVar != null) {
                bVar.f82709c.clear();
                aVar3.f83202b = null;
            }
            aVar3.f83203c = null;
            aVar3.f83201a = null;
            this.f82820i = null;
        }
        this.f82814b = null;
        this.f82813a.destroy();
    }

    @Override // v0.f, v0.a
    public final String i() {
        a aVar = this.f82813a;
        if (aVar instanceof f) {
            return aVar.i();
        }
        return null;
    }

    @Override // v0.f, v0.a
    public final boolean j() {
        return this.f82813a.j();
    }

    @Override // v0.f, v0.a
    public final void l() {
        b();
    }

    public final void m() {
        IIgniteServiceAPI iIgniteServiceAPIK = this.f82813a.k();
        if (iIgniteServiceAPIK == null) {
            com.digitalturbine.ignite.authenticator.logger.a.b("%s : service is unavailable", "OneDTAuthenticator");
            com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_REQUEST_ERROR, "error_code", com.digitalturbine.ignite.authenticator.events.c.IGNITE_SERVICE_UNAVAILABLE.a());
            return;
        }
        if (this.f82820i == null) {
            this.f82820i = new x0.a(iIgniteServiceAPIK, this);
        }
        if (TextUtils.isEmpty(this.f82813a.e())) {
            com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_REQUEST_ERROR, "error_code", com.digitalturbine.ignite.authenticator.events.c.IGNITE_SERVICE_INVALID_SESSION.a());
            com.digitalturbine.ignite.authenticator.logger.a.b("%s : service session is unavailable", "OneDTAuthenticator");
            return;
        }
        x0.a aVar = this.f82820i;
        String strE = this.f82813a.e();
        aVar.getClass();
        try {
            Bundle bundle = new Bundle();
            bundle.putString("clientToken", strE);
            aVar.f83203c.getProperty("onedtid", bundle, new Bundle(), aVar.f83202b);
        } catch (RemoteException e10) {
            com.digitalturbine.ignite.authenticator.events.b.a(com.digitalturbine.ignite.authenticator.events.d.ONE_DT_REQUEST_ERROR, e10);
            com.digitalturbine.ignite.authenticator.logger.a.b("%s : request failed : %s", "OneDTPropertyHandler", e10.toString());
        }
    }
}
