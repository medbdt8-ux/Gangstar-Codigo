package com.helpshift.user;

import com.helpshift.util.JsonUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class b extends t {
    public b(r4.c cVar) {
        super(cVar);
    }

    @Override // com.helpshift.user.t, com.helpshift.user.c
    protected boolean g(Map map) {
        return d.d(map, JsonUtils.jsonStringToMap((String) d("user_login_config", "")));
    }
}
