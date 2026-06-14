package com.mbridge.msdk.config.component.midi;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.ironsource.C3411b4;
import com.mbridge.msdk.config.component.base.d;
import com.mbridge.msdk.config.component.midi.monitor.c;
import com.mbridge.msdk.config.dynamic.baseview.cusview.CusPlayerView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class MidiCpt extends com.mbridge.msdk.config.component.base.a implements com.mbridge.msdk.config.component.vc.inter.a, d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.config.component.midi.model.a f40984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CusPlayerView f40985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.mbridge.msdk.config.dynamic.baseview.video.a f40986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.mbridge.msdk.config.component.midi.monitor.a f40987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.mbridge.msdk.config.component.midi.monitor.b f40988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f40989m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f40990n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f40991o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f40992p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f40993q;

    class a implements com.mbridge.msdk.config.component.midi.monitor.a {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(String str) {
            MidiCpt.this.f40993q = str;
            MidiCpt.this.j();
            MidiCpt.this.g();
        }

        @Override // com.mbridge.msdk.config.component.midi.monitor.a
        public void b(final String str) {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new Runnable() { // from class: com.mbridge.msdk.config.component.midi.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f40996a.c(str);
                }
            });
        }

        @Override // com.mbridge.msdk.config.component.midi.monitor.a
        public void a(String str) {
            MidiCpt.this.c(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(int i10, int i11) {
        return (int) ((i10 / i11) * 100.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> i() {
        HashMap map = new HashMap();
        CusPlayerView cusPlayerView = this.f40985i;
        if (cusPlayerView == null) {
            q0.b("PlayerComponent", "mbPlayerView is null in createProgressEventData");
            return map;
        }
        int iCeil = this.f40991o;
        if (iCeil == 0) {
            iCeil = (int) Math.ceil(((double) cusPlayerView.getCurPosition()) / 1000.0d);
        }
        int duration = this.f40992p;
        if (duration == 0) {
            duration = this.f40985i.getDuration();
        }
        int iA = this.f40990n;
        if (iA == 0) {
            iA = a(iCeil, duration);
        }
        map.put("percent", Integer.valueOf(iA));
        map.put("progress", Integer.valueOf(iCeil));
        map.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, this.f40985i.isSilent() ? "1" : "0");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j() {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.config.component.midi.MidiCpt.j():void");
    }

    private void k() {
        com.mbridge.msdk.config.component.midi.model.a aVar;
        com.mbridge.msdk.config.component.midi.model.a aVar2;
        if (this.f40988l == null && (aVar2 = this.f40984h) != null && aVar2.c() == 1) {
            this.f40988l = new com.mbridge.msdk.config.component.midi.monitor.b();
        }
        if (this.f40989m != null || (aVar = this.f40984h) == null) {
            return;
        }
        this.f40989m = new c(aVar.g(), this.f40984h.i());
    }

    private void l() {
        if (this.f40987k == null) {
            this.f40987k = new a();
        }
        if (this.f40986j == null) {
            this.f40986j = new b();
        }
    }

    private void m() {
        CusPlayerView cusPlayerView = this.f40985i;
        if (cusPlayerView != null) {
            cusPlayerView.pause();
        }
        b("904003", i());
    }

    private void n() {
        if (this.f40984h == null || this.f40985i == null) {
            c("play params is null");
            return;
        }
        if (TextUtils.isEmpty(this.f40993q)) {
            c("Video URL is empty");
            return;
        }
        if (!TextUtils.isEmpty(this.f40984h.e())) {
            try {
                this.f40985i.setMixWithOtherAudio(Integer.valueOf(this.f40984h.e()).intValue());
            } catch (NumberFormatException e10) {
                q0.b("PlayerComponent", "Invalid mixWithOtherAudio value: " + this.f40984h.e(), e10);
            }
        }
        if (this.f40985i.getCurPosition() > 1) {
            p();
            return;
        }
        int iA = this.f40984h.a();
        if (iA >= 0) {
            this.f40985i.initBufferIngParam(iA);
        }
        CusPlayerView cusPlayerView = this.f40985i;
        String str = this.f40993q;
        cusPlayerView.initVFPData(str, str, this.f40986j);
        this.f40985i.playVideo();
        b("904004", i());
    }

    private void p() {
        CusPlayerView cusPlayerView = this.f40985i;
        if (cusPlayerView != null) {
            cusPlayerView.resumeStart();
        }
        b("904004", i());
    }

    public void o() {
        try {
            CusPlayerView cusPlayerView = this.f40985i;
            if (cusPlayerView != null) {
                cusPlayerView.stop();
                this.f40985i.release();
                this.f40985i = null;
            }
            c cVar = this.f40989m;
            if (cVar != null) {
                cVar.b();
                this.f40989m = null;
            }
            if (this.f40988l != null) {
                this.f40988l = null;
            }
            if (this.f40984h != null) {
                this.f40984h = null;
            }
            this.f40986j = null;
            this.f40987k = null;
        } catch (Exception e10) {
            q0.b("PlayerComponent", "Error in release", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        CusPlayerView cusPlayerView = this.f40985i;
        if (cusPlayerView == null || this.f40984h == null) {
            q0.b("PlayerComponent", "check mute params is null");
            return;
        }
        if ((cusPlayerView.isSilent() ? "1" : "0").equals(this.f40984h.f())) {
            return;
        }
        if ("0".equals(this.f40984h.f())) {
            this.f40985i.openSound();
        } else {
            this.f40985i.closeSound();
        }
        b("904006", i());
    }

    private void h() {
        CusPlayerView cusPlayerView = this.f40985i;
        if (cusPlayerView != null) {
            cusPlayerView.stop();
        }
        b("904009", i());
        o();
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        super.d();
        try {
            q0.b("PlayerComponent", "execute " + this);
            l();
            c cVar = this.f40989m;
            if (cVar != null) {
                cVar.a(this.f40987k);
                this.f40989m.f();
            } else {
                c("timeOutPlayerMonitor 为 null，无法启动监控");
            }
        } catch (Exception e10) {
            q0.b("PlayerComponent", "Error in execute", e10);
            c("Error in execute: " + e10.getMessage());
        }
    }

    class b implements com.mbridge.msdk.config.dynamic.baseview.video.a {
        b() {
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void a(long j10) {
            if (MidiCpt.this.f40989m != null) {
                MidiCpt.this.f40989m.e();
            }
            MidiCpt midiCpt = MidiCpt.this;
            midiCpt.b("904002", (Map<String, Object>) midiCpt.i());
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void onBufferingEnd() {
            q0.b("BufferState", "缓冲结束");
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void onBufferingStart() {
            q0.b("BufferState", "开始缓冲");
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void onBufferingTimeOut(String str) {
            q0.b("BufferState", "缓冲超时");
            MidiCpt.this.a("904010", str);
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void onPlayCompleted() {
            MidiCpt midiCpt = MidiCpt.this;
            midiCpt.b("904007", (Map<String, Object>) midiCpt.i());
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void onPlayError(String str) {
            MidiCpt.this.a("904008", str);
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void a(long j10, long j11) {
            MidiCpt.this.f40991o = Math.toIntExact(j10);
            MidiCpt.this.f40992p = Math.toIntExact(j11);
            MidiCpt midiCpt = MidiCpt.this;
            midiCpt.f40990n = midiCpt.a(midiCpt.f40991o, MidiCpt.this.f40992p);
            HashMap map = new HashMap();
            map.put("percent", Integer.valueOf(MidiCpt.this.f40990n));
            map.put("progress", Long.valueOf(j10));
            map.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, MidiCpt.this.f40985i.isSilent() ? "1" : "0");
            MidiCpt.this.b("904005", map);
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void c(Map<String, Object> map) {
        com.mbridge.msdk.config.component.midi.model.a aVar = this.f40984h;
        if (aVar == null) {
            q0.b("PlayerComponent", "playerModel is null, cannot parse event config");
        } else {
            aVar.b(map);
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> map) {
        this.f40509f = "904001";
        this.f40984h = new com.mbridge.msdk.config.component.midi.model.a(map);
        try {
            ViewGroup viewGroupE = e();
            if (viewGroupE != null) {
                if (!TextUtils.isEmpty(this.f40984h.h())) {
                    this.f40985i = (CusPlayerView) e().findViewWithTag(this.f40984h.h());
                } else {
                    this.f40985i = (CusPlayerView) com.mbridge.msdk.config.dynamic.utils.d.a(viewGroupE, CusPlayerView.class);
                }
            }
            CusPlayerView cusPlayerView = this.f40985i;
            if (cusPlayerView == null) {
                q0.b("PlayerComponent", "Failed to get CusPlayerView from root view");
            } else {
                this.f40984h.a(cusPlayerView);
            }
        } catch (Exception e10) {
            q0.b("PlayerComponent", "Error getting CusPlayerView", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        b("904005", map);
        o();
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void a() {
        super.a();
        k();
    }

    @Override // com.mbridge.msdk.config.component.base.d
    public boolean a(Map<?, ?> map) {
        if (map != null && !map.isEmpty() && (map.get("componentConfig") instanceof Map)) {
            Object obj = map.get("url");
            if (obj instanceof String) {
                String strValueOf = String.valueOf(obj);
                if (!TextUtils.isEmpty(strValueOf)) {
                    return strValueOf.equals(this.f40984h.i());
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, Map<String, Object> map) {
        a(a(str, map));
        com.mbridge.msdk.config.component.midi.monitor.b bVar = this.f40988l;
        if (bVar != null) {
            bVar.a(str, this.f40507d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        Map<String, Object> mapI = i();
        mapI.put("reason", str2);
        mapI.put("code", "4001");
        b(str, mapI);
        o();
    }

    @Override // com.mbridge.msdk.config.component.vc.inter.a
    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            q0.b("PlayerComponent", "eventName is null");
            return;
        }
        str.hashCode();
        if (str.equals("onStop")) {
            m();
        } else if (str.equals(C3411b4.i.f36683u0)) {
            p();
        }
    }
}
