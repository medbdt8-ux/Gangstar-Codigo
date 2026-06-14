package com.kpadplayer.general.database;

import com.kpadplayer.general.utils.PropertiesObj;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class ServerConfigStorage {
    private static final ServerConfigStorage INSTANCE = new ServerConfigStorage();
    private PropertiesObj serverConfig;

    private ServerConfigStorage() {
    }

    public static ServerConfigStorage getInstance() {
        return INSTANCE;
    }

    public synchronized void insertAppProperties(PropertiesObj propertiesObj) {
        this.serverConfig = propertiesObj;
    }

    public synchronized void insertProperties(String str, JSONObject jSONObject) {
        try {
            this.serverConfig.getData().put(str, jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public synchronized PropertiesObj loadAppProperties() {
        return this.serverConfig;
    }

    public synchronized JSONObject loadProperties(String str) {
        try {
            if (!this.serverConfig.getData().has(str)) {
                return null;
            }
            return (JSONObject) this.serverConfig.getData().get(str);
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
