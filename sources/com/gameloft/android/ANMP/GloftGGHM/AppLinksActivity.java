package com.gameloft.android.ANMP.GloftGGHM;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public class AppLinksActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (isTaskRoot()) {
            Intent intent = getIntent();
            intent.setClassName(this, "com.gameloft.android.ANMP.GloftGGHM.MainActivity");
            startActivity(intent);
            finish();
            return;
        }
        if (MainActivity.G != null) {
            MainActivity.G.onNewIntent(getIntent());
        }
        finish();
    }
}
