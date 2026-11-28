package com.fyber.b;

import android.support.annotation.NonNull;
import com.fyber.Fyber;
import com.fyber.ads.a.c;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.StringUtils;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class c<V extends com.fyber.ads.a.c<V>> extends o<List<V>> {
    protected boolean a;
    protected final String b;

    @NonNull
    protected abstract com.fyber.ads.a.c a(String str, String str2);

    protected c(@NonNull com.fyber.utils.u uVar, @NonNull String str) {
        super(uVar);
        this.a = false;
        this.b = str;
    }

    @Override
    public List a(com.fyber.utils.k kVar) throws IOException {
        int iC;
        String strB;
        LinkedList linkedList = new LinkedList();
        String str = (String) kVar.c();
        if (StringUtils.notNullNorEmpty(str)) {
            if (this.a) {
                com.fyber.utils.i iVarA = Fyber.getConfigs().a();
                strB = iVarA.b();
                iC = iVarA.c();
            } else {
                iC = 0;
                strB = null;
            }
            FyberLogger.d(e(), "Parsing ads response\n" + str);
            try {
                JSONArray jSONArray = new JSONObject(str).getJSONArray("ads");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    com.fyber.ads.a.c cVarA = a(jSONObject.getString("provider_type"), jSONObject.getString("ad_id"));
                    a(cVarA, jSONObject.optJSONObject("tracking_params"));
                    JSONArray jSONArrayNames = jSONObject.names();
                    for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                        String string = jSONArrayNames.getString(i2);
                        if (!string.equals("ad_id") && !string.equals("provider_type") && !string.equals("tracking_params")) {
                            cVarA.a(string, jSONObject.getString(string));
                        }
                    }
                    if (this.a) {
                        if (!cVarA.c().containsKey("orientation")) {
                            cVarA.a("orientation", strB);
                        }
                        cVarA.a("rotation", Integer.toString(iC));
                    }
                    linkedList.add(cVarA);
                }
            } catch (JSONException e) {
                FyberLogger.e(e(), e.getMessage(), e);
                return null;
            }
        }
        return linkedList;
    }

    private void a(com.fyber.ads.a.c cVar, JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Object obj = jSONObject.get(next);
                    if (obj != null) {
                        cVar.b(next, obj.toString());
                    }
                } catch (JSONException e) {
                    FyberLogger.e(e(), e.getMessage());
                }
            }
        }
    }
}
