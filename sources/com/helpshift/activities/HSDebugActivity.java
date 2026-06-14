package com.helpshift.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.webkit.internal.AssetHelper;
import com.helpshift.R$id;
import com.helpshift.R$layout;
import com.helpshift.log.LogCollector;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Arrays;
import r4.c;
import r4.e;

/* JADX INFO: loaded from: classes7.dex */
public class HSDebugActivity extends AppCompatActivity {
    private String D() {
        try {
            return getApplicationInfo().loadLabel(getPackageManager()).toString();
        } catch (Exception unused) {
            return "";
        }
    }

    private void E(File file, StringBuilder sb2) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return;
                    } else {
                        sb2.append(line);
                        sb2.append("\n");
                    }
                } finally {
                }
            }
        } catch (Exception e10) {
            Log.e("Helpshift_DebugAct", "Error reading log file: " + file.getName(), e10);
        }
    }

    private void F(String str, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"bugs@helpshift.com"});
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.putExtra("android.intent.extra.SUBJECT", str2 + " / " + str3 + " / " + getPackageName());
        startActivity(Intent.createChooser(intent, "Send email..."));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.f30916b);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        TextView textView = (TextView) findViewById(R$id.f30899a);
        textView.setText("Preparing logs...");
        try {
            c cVar = new c(new e(this, "__hs_lite_sdk_store", 0));
            String str = cVar.getDomain() + "." + cVar.getHost();
            String strD = D();
            File file = new File(getFilesDir() + File.separator + LogCollector.f31004g);
            StringBuilder sb2 = new StringBuilder();
            File[] fileArrListFiles = file.listFiles();
            if (file.exists() && fileArrListFiles != null && fileArrListFiles.length > 0) {
                Arrays.sort(fileArrListFiles);
                for (File file2 : fileArrListFiles) {
                    sb2.append("Log File: ");
                    sb2.append(file2.getName());
                    sb2.append("\n \n");
                    E(file2, sb2);
                    sb2.append("\n \n");
                }
            }
            F(sb2.toString(), str, strD);
            finish();
        } catch (Exception e10) {
            Log.e("Helpshift_DebugAct", "Error when sharing/reading log", e10);
            textView.setText("Error preparing logs: " + e10.getMessage());
        }
    }
}
