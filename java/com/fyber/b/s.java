package com.fyber.b;

import android.content.Context;
import android.os.Handler;
import com.fyber.Fyber;
import com.fyber.currency.VirtualCurrencyErrorResponse;
import com.fyber.currency.VirtualCurrencyResponse;
import com.fyber.requesters.VirtualCurrencyCallback;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.StringUtils;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

public final class s extends r<a, Void> {
    private static final com.fyber.currency.a.a b = new com.fyber.currency.a.a();
    private final VirtualCurrencyCallback e;
    private boolean f;
    private String g;
    private String h;
    private String i;
    private Context j;
    private Handler k;
    private boolean l;

    public interface a {
    }

    static VirtualCurrencyCallback a(s sVar) {
        return sVar.e;
    }

    static Context b(s sVar) {
        return sVar.j;
    }

    @Override
    protected final Object a(Object obj) {
        boolean z;
        a aVar = (a) obj;
        if (aVar instanceof VirtualCurrencyResponse) {
            VirtualCurrencyResponse virtualCurrencyResponse = (VirtualCurrencyResponse) aVar;
            com.fyber.currency.a.b bVarA = com.fyber.currency.a.b.a(this.j);
            String strA = bVarA.a();
            String currencyId = virtualCurrencyResponse.getCurrencyId();
            if (StringUtils.nullOrEmpty(this.g) && StringUtils.notNullNorEmpty(strA) && !strA.equalsIgnoreCase(currencyId)) {
                bVarA.a(currencyId);
                String strB = bVarA.b(currencyId);
                s sVar = new s(this);
                sVar.d(strB);
                sVar.d.a("currency_id", this.g);
                Fyber.getConfigs().a((Callable) sVar);
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                return null;
            }
            String strA2 = com.fyber.currency.a.b.a(this.j).a();
            String currencyId2 = virtualCurrencyResponse.getCurrencyId();
            b.a(new VirtualCurrencyResponse(0.0d, virtualCurrencyResponse.getLatestTransactionId(), currencyId2, virtualCurrencyResponse.getCurrencyName(), virtualCurrencyResponse.isDefault()), currencyId2, strA2);
            com.fyber.currency.a.b.a(this.j).a(virtualCurrencyResponse);
            if (virtualCurrencyResponse.getDeltaOfCoins() > 0.0d && this.f) {
                String currencyName = virtualCurrencyResponse.getCurrencyName();
                if (!StringUtils.notNullNorEmpty(currencyName)) {
                    currencyName = com.fyber.utils.t.a(Fyber.Settings.UIStringIdentifier.VCS_DEFAULT_CURRENCY);
                }
                a((com.fyber.utils.c) new u(this, String.format(Locale.ENGLISH, com.fyber.utils.t.a(Fyber.Settings.UIStringIdentifier.VCS_COINS_NOTIFICATION), Double.valueOf(virtualCurrencyResponse.getDeltaOfCoins()), currencyName)));
            }
            a(virtualCurrencyResponse);
            return null;
        }
        VirtualCurrencyErrorResponse virtualCurrencyErrorResponse = (VirtualCurrencyErrorResponse) aVar;
        String strA3 = com.fyber.currency.a.b.a(this.j).a();
        b.a(virtualCurrencyErrorResponse, StringUtils.nullOrEmpty(this.g) ? strA3 : this.g, strA3);
        a(virtualCurrencyErrorResponse);
        return null;
    }

    @Override
    protected final Object a(String str) {
        return e(str);
    }

    private s(s sVar) {
        super(sVar.d, sVar.a);
        this.l = true;
        this.e = sVar.e;
        this.j = sVar.j;
        this.f = sVar.f;
        this.g = sVar.g;
        this.h = sVar.h;
        this.i = sVar.i;
        this.k = sVar.k;
        this.l = false;
    }

    public s(com.fyber.utils.u uVar, VirtualCurrencyCallback virtualCurrencyCallback, String str, Context context) {
        super(uVar, str);
        this.l = true;
        this.e = virtualCurrencyCallback;
        this.j = context.getApplicationContext();
    }

    public final s a(boolean z) {
        this.f = z;
        return this;
    }

    public final s a(Map map) {
        this.d.a(map);
        return this;
    }

    public final s b(String str) {
        if (StringUtils.notNullNorEmpty(str)) {
            this.g = str;
            this.d.a("currency_id", str);
        }
        return this;
    }

    public final s c(String str) {
        this.h = str;
        this.d.b(str);
        return this;
    }

    public final s d(String str) {
        this.i = str;
        this.d.a("ltid", str);
        return this;
    }

    public final s a(Handler handler) {
        this.k = handler;
        return this;
    }

    private void a(com.fyber.utils.c cVar) {
        if (this.k != null) {
            this.k.post(cVar);
        } else {
            Fyber.getConfigs();
            Fyber.a.a(cVar);
        }
    }

    private static a e(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new VirtualCurrencyResponse(jSONObject.getDouble("delta_of_coins"), jSONObject.getString("latest_transaction_id"), jSONObject.getString("currency_id"), jSONObject.getString("currency_name"), jSONObject.getBoolean("is_default"));
        } catch (Exception e) {
            return new VirtualCurrencyErrorResponse(VirtualCurrencyErrorResponse.ErrorType.ERROR_INVALID_RESPONSE, null, e.getMessage());
        }
    }

    private static VirtualCurrencyErrorResponse f(String str) {
        Exception exc;
        String string;
        VirtualCurrencyErrorResponse.ErrorType errorType;
        String message;
        try {
            JSONObject jSONObject = new JSONObject(str);
            string = jSONObject.getString("code");
            try {
                message = jSONObject.getString("message");
                errorType = VirtualCurrencyErrorResponse.ErrorType.SERVER_RETURNED_ERROR;
            } catch (Exception e) {
                exc = e;
                FyberLogger.w("VirtualCurrencyNetworkOperation", "An exception was triggered while parsing error response", exc);
                errorType = VirtualCurrencyErrorResponse.ErrorType.ERROR_OTHER;
                message = exc.getMessage();
            }
        } catch (Exception e2) {
            exc = e2;
            string = null;
        }
        return new VirtualCurrencyErrorResponse(errorType, string, message);
    }

    @Override
    protected final boolean a() {
        if (this.l) {
            com.fyber.currency.a.b bVarA = com.fyber.currency.a.b.a(this.j);
            a aVarA = b.a(this.g, bVarA.a());
            if (aVarA != null && !aVarA.equals(com.fyber.currency.a.a.a)) {
                if (aVarA instanceof VirtualCurrencyResponse) {
                    a((VirtualCurrencyResponse) aVarA);
                } else {
                    a((VirtualCurrencyErrorResponse) aVarA);
                }
                return false;
            }
            String strB = this.i;
            if (StringUtils.nullOrEmpty(strB)) {
                strB = bVarA.b(this.g);
            }
            this.d.a("ltid", strB);
        }
        return true;
    }

    @Override
    protected final String e() {
        return "VirtualCurrencyNetworkOperation";
    }

    private void a(VirtualCurrencyErrorResponse virtualCurrencyErrorResponse) {
        a((com.fyber.utils.c) new v(this, virtualCurrencyErrorResponse));
    }

    private void a(VirtualCurrencyResponse virtualCurrencyResponse) {
        a((com.fyber.utils.c) new w(this, virtualCurrencyResponse));
    }

    @Override
    protected final Object a(int i, String str, String str2) {
        if (a(i)) {
            return f(str);
        }
        return new VirtualCurrencyErrorResponse(VirtualCurrencyErrorResponse.ErrorType.ERROR_INVALID_RESPONSE_SIGNATURE, null, "The signature received in the request did not match the expected one");
    }

    @Override
    protected final Object a(IOException iOException) {
        a((com.fyber.utils.c) new t(this));
        return null;
    }
}
