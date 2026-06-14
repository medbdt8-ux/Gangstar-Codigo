package com.helpshift.user;

import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public class j implements t4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f31230a;

    public j(s sVar) {
        this.f31230a = sVar;
    }

    @Override // t4.h
    public void update(Boolean bool) throws JSONException {
        this.f31230a.setPushTokenSynced(bool.booleanValue());
    }
}
