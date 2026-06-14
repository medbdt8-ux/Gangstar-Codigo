package com.ironsource;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.V5;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class X5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f36045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3497g5 f36046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final W5 f36047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lb f36048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC3805y7 f36049e = Ib.U().i();

    public X5(Context context, C3497g5 c3497g5, W5 w52, Lb lb2) {
        this.f36045a = context;
        this.f36046b = c3497g5;
        this.f36047c = w52;
        this.f36048d = lb2;
    }

    public void b(C3823z8 c3823z8) throws Exception {
        if (c3823z8.exists()) {
            ArrayList<C3823z8> filesInFolderRecursive = IronSourceStorageUtils.getFilesInFolderRecursive(c3823z8);
            if (!IronSourceStorageUtils.deleteFolderContentRecursive(c3823z8) || !c3823z8.delete()) {
                throw new Exception("Failed to delete folder");
            }
            this.f36048d.a(filesInFolderRecursive);
        }
    }

    public JSONObject c(C3823z8 c3823z8) throws Exception {
        if (c3823z8.exists()) {
            return IronSourceStorageUtils.buildFilesMapOfDirectory(c3823z8, this.f36048d.b());
        }
        throw new Exception("Folder does not exist");
    }

    public long d(C3823z8 c3823z8) throws Exception {
        if (c3823z8.exists()) {
            return IronSourceStorageUtils.getTotalSizeOfDir(c3823z8);
        }
        throw new Exception("Folder does not exist");
    }

    public void a(C3823z8 c3823z8, String str, int i10, int i11, Lc lc2) throws Exception {
        if (TextUtils.isEmpty(str)) {
            throw new Exception(V5.a.f35891a);
        }
        if (this.f36049e.a(this.f36046b.a()) <= 0) {
            throw new Exception(C3445d4.A);
        }
        if (!X3.h(this.f36045a)) {
            throw new Exception(C3445d4.C);
        }
        this.f36047c.a(c3823z8.getPath(), new a(lc2));
        if (!c3823z8.exists()) {
            this.f36046b.a(c3823z8, str, i10, i11, this.f36047c);
            return;
        }
        Message message = new Message();
        message.obj = c3823z8;
        message.what = 1015;
        this.f36047c.sendMessage(message);
    }

    class a implements Lc {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lc f36050a;

        /* JADX INFO: renamed from: com.ironsource.X5$a$a, reason: collision with other inner class name */
        class C0425a extends JSONObject {
            C0425a() throws JSONException {
                put("lastReferencedTime", System.currentTimeMillis());
            }
        }

        a(Lc lc2) {
            this.f36050a = lc2;
        }

        @Override // com.ironsource.Lc
        public void a(C3823z8 c3823z8) {
            this.f36050a.a(c3823z8);
            try {
                X5.this.f36048d.a(c3823z8.getName(), new C0425a());
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @Override // com.ironsource.Lc
        public void a(C3823z8 c3823z8, C3687r8 c3687r8) {
            this.f36050a.a(c3823z8, c3687r8);
        }
    }

    public void a(C3823z8 c3823z8) throws Exception {
        if (c3823z8.exists()) {
            if (c3823z8.delete()) {
                this.f36048d.a(c3823z8.getName());
                return;
            }
            throw new Exception("Failed to delete file");
        }
    }

    public void a(C3823z8 c3823z8, JSONObject jSONObject) throws Exception {
        if (jSONObject != null) {
            if (c3823z8.exists()) {
                if (!this.f36048d.b(c3823z8.getName(), jSONObject)) {
                    throw new Exception("Failed to update attribute");
                }
                return;
            }
            throw new Exception("File does not exist");
        }
        throw new Exception("Missing attributes to update");
    }
}
