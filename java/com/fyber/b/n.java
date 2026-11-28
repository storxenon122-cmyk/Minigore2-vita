package com.fyber.b;

import android.app.Activity;
import android.content.SharedPreferences;
import com.fyber.Fyber;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.StringUtils;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class n extends r<String, Map<String, Map<String, Object>>> {
    private SharedPreferences b;

    public static Future a(com.fyber.a.a aVar, Activity activity) {
        com.fyber.utils.u uVarC = com.fyber.utils.u.a(com.fyber.utils.d.a("config"), aVar).c();
        if (Fyber.getConfigs().d()) {
            return Fyber.getConfigs().a((Callable) new n(uVarC, aVar.c(), activity));
        }
        return null;
    }

    private n(com.fyber.utils.u uVar, String str, Activity activity) {
        super(uVar, str);
        this.b = activity.getSharedPreferences("MediationConfigurationNetworkOperation", 0);
    }

    @Override
    public Map a(String str) {
        if (StringUtils.nullOrEmpty(str)) {
            FyberLogger.d("MediationConfigurationNetworkOperation", "No configs from the server, fallback to cached version.");
            str = this.b.getString("MediationConfigurationNetworkOperation", "");
            if (StringUtils.nullOrEmpty(str)) {
                FyberLogger.d("MediationConfigurationNetworkOperation", "There were no cached version to use.");
            } else {
                FyberLogger.d("MediationConfigurationNetworkOperation", "Using cached json file.");
            }
        }
        return c(str);
    }

    @Override
    protected final String e() {
        return "MediationConfigurationNetworkOperation";
    }

    private static Map c(String str) {
        FyberLogger.d("MediationConfigurationNetworkOperation", "Reading config file");
        HashMap map = new HashMap();
        if (StringUtils.notNullNorEmpty(str)) {
            try {
                FyberLogger.d("MediationConfigurationNetworkOperation", "Parsing configurations");
                JSONArray jSONArray = new JSONObject(str).getJSONArray("adapters");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String lowerCase = jSONObject.getString("name").toLowerCase(Locale.ENGLISH);
                    if (jSONObject.has("settings")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("settings");
                        HashMap map2 = new HashMap(jSONObject2.length());
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map2.put(next, jSONObject2.get(next));
                        }
                        map.put(lowerCase, map2);
                    } else {
                        map.put(lowerCase, Collections.emptyMap());
                    }
                }
                FyberLogger.d("MediationConfigurationNetworkOperation", "configuration loaded successfully");
            } catch (JSONException e) {
                FyberLogger.e("MediationConfigurationNetworkOperation", "A JSON error occurred while parsing the configuration file, there will be no mediation configurations.", e);
            }
        } else {
            FyberLogger.d("MediationConfigurationNetworkOperation", "Configuration was not found, there will be no mediation configurations.");
        }
        return map;
    }

    @Override
    protected final Object a(String str) {
        FyberLogger.d("MediationConfigurationNetworkOperation", "The signature is valid, proceeding...");
        if (!StringUtils.notNullNorEmpty(str)) {
            return "";
        }
        if (this.b.edit().putString("MediationConfigurationNetworkOperation", str).commit()) {
            FyberLogger.d("MediationConfigurationNetworkOperation", "Server Side Configuration has been saved successfully.");
            return str;
        }
        FyberLogger.d("MediationConfigurationNetworkOperation", "Failed to save Server Side Configuration.");
        return str;
    }

    @Override
    protected final Object a(int i, String str, String str2) {
        if (!a(str, str2)) {
            FyberLogger.d("MediationConfigurationNetworkOperation", "Invalid signature, those configs will not be used.");
            return "";
        }
        return "";
    }

    @Override
    protected final Object a(IOException iOException) {
        FyberLogger.d("MediationConfigurationNetworkOperation", "Connection error - " + iOException.getMessage());
        return a("");
    }
}
