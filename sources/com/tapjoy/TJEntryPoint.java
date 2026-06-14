package com.tapjoy;

import com.ironsource.C3411b4;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes8.dex */
public enum TJEntryPoint {
    ENTRY_POINT_UNKNOWN(null),
    ENTRY_POINT_OTHER("other"),
    ENTRY_POINT_MAIN_MENU("main_menu"),
    ENTRY_POINT_HUD("hud"),
    ENTRY_POINT_EXIT("exit"),
    ENTRY_POINT_FAIL(C3411b4.g.f36610e),
    ENTRY_POINT_COMPLETE(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE),
    ENTRY_POINT_INBOX("inbox"),
    ENTRY_POINT_INIT("initialisation"),
    ENTRY_POINT_STORE(C3411b4.i.U);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53033a;

    TJEntryPoint(String str) {
        this.f53033a = str;
    }

    public static TJEntryPoint fromOrdinal(int i10) {
        return values()[i10];
    }

    public static TJEntryPoint fromString(String str) {
        str.getClass();
        switch (str) {
            case "complete":
                return ENTRY_POINT_COMPLETE;
            case "main_menu":
                return ENTRY_POINT_MAIN_MENU;
            case "hud":
                return ENTRY_POINT_HUD;
            case "exit":
                return ENTRY_POINT_EXIT;
            case "fail":
                return ENTRY_POINT_FAIL;
            case "inbox":
                return ENTRY_POINT_INBOX;
            case "other":
                return ENTRY_POINT_OTHER;
            case "store":
                return ENTRY_POINT_STORE;
            case "initialisation":
                return ENTRY_POINT_INIT;
            default:
                return ENTRY_POINT_UNKNOWN;
        }
    }

    public String getValue() {
        return this.f53033a;
    }
}
