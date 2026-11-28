package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.internal.es;
import java.util.Map;
import java.util.UUID;
import org.w3c.dom.Document;

public class TJCurrency {
    private static TJGetCurrencyBalanceListener d;
    private static TJSpendCurrencyListener e;
    private static TJAwardCurrencyListener f;
    private static TJEarnedCurrencyListener g;
    String a = null;
    int b = 0;
    Context c;

    static void a(TJCurrency tJCurrency, TapjoyHttpURLResponse tapjoyHttpURLResponse) {
        tJCurrency.a(tapjoyHttpURLResponse);
    }

    static void b(TJCurrency tJCurrency, TapjoyHttpURLResponse tapjoyHttpURLResponse) {
        tJCurrency.b(tapjoyHttpURLResponse);
    }

    static void c(TJCurrency tJCurrency, TapjoyHttpURLResponse tapjoyHttpURLResponse) {
        tJCurrency.c(tapjoyHttpURLResponse);
    }

    public TJCurrency(Context applicationContext) {
        this.c = applicationContext;
    }

    public void saveCurrencyBalance(int balance) {
        SharedPreferences.Editor editorEdit = this.c.getSharedPreferences("tjcPrefrences", 0).edit();
        editorEdit.putInt("last_currency_balance", balance);
        editorEdit.commit();
    }

    public int getLocalCurrencyBalance() {
        return this.c.getSharedPreferences("tjcPrefrences", 0).getInt("last_currency_balance", -9999);
    }

    final class 1 implements Runnable {
        1() {
        }

        @Override
        public final void run() {
            TJCurrency.a(TJCurrency.this, new TapjoyURLConnection().getResponseFromURL(TapjoyConnectCore.getHostURL() + "get_vg_store_items/user_account?", TapjoyConnectCore.getURLParams()));
        }
    }

    public void getCurrencyBalance(TJGetCurrencyBalanceListener listener) {
        d = listener;
        new Thread(new 1()).start();
    }

    public void spendCurrency(int amount, TJSpendCurrencyListener listener) {
        if (amount < 0) {
            TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "Amount must be a positive number for the spendCurrency API"));
            return;
        }
        this.a = String.valueOf(amount);
        e = listener;
        new Thread(new 2()).start();
    }

    final class 2 implements Runnable {
        2() {
        }

        @Override
        public final void run() {
            Map uRLParams = TapjoyConnectCore.getURLParams();
            TapjoyUtil.safePut(uRLParams, "tap_points", TJCurrency.this.a, true);
            TJCurrency.b(TJCurrency.this, new TapjoyURLConnection().getResponseFromURL(TapjoyConnectCore.getHostURL() + "points/spend?", uRLParams));
        }
    }

    public void awardCurrency(int amount, TJAwardCurrencyListener listener) {
        if (amount < 0) {
            TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "Amount must be a positive number for the awardCurrency API"));
            return;
        }
        this.b = amount;
        f = listener;
        new Thread(new 3()).start();
    }

    final class 3 implements Runnable {
        3() {
        }

        @Override
        public final void run() {
            String string = UUID.randomUUID().toString();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Map genericURLParams = TapjoyConnectCore.getGenericURLParams();
            TapjoyUtil.safePut(genericURLParams, "tap_points", String.valueOf(TJCurrency.this.b), true);
            TapjoyUtil.safePut(genericURLParams, "guid", string, true);
            TapjoyUtil.safePut(genericURLParams, "timestamp", String.valueOf(jCurrentTimeMillis), true);
            TapjoyUtil.safePut(genericURLParams, "verifier", TapjoyConnectCore.getAwardCurrencyVerifier(jCurrentTimeMillis, TJCurrency.this.b, string), true);
            TJCurrency.c(TJCurrency.this, new TapjoyURLConnection().getResponseFromURL(TapjoyConnectCore.getHostURL() + "points/award?", genericURLParams));
        }
    }

    public void setEarnedCurrencyListener(TJEarnedCurrencyListener listener) {
        g = listener;
    }

    private synchronized void a(TapjoyHttpURLResponse tapjoyHttpURLResponse) {
        if (tapjoyHttpURLResponse.response != null) {
            Document documentBuildDocument = TapjoyUtil.buildDocument(tapjoyHttpURLResponse.response);
            if (documentBuildDocument != null) {
                String nodeTrimValue = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("Success"));
                if (nodeTrimValue != null && nodeTrimValue.equals("true")) {
                    String nodeTrimValue2 = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("TapPoints"));
                    String nodeTrimValue3 = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("CurrencyName"));
                    if (nodeTrimValue2 != null && nodeTrimValue3 != null) {
                        try {
                            int i = Integer.parseInt(nodeTrimValue2);
                            int localCurrencyBalance = getLocalCurrencyBalance();
                            if (g != null && localCurrencyBalance != -9999 && i > localCurrencyBalance) {
                                TapjoyLog.i("TJCurrency", "earned: " + (i - localCurrencyBalance));
                                g.onEarnedCurrency(nodeTrimValue3, i - localCurrencyBalance);
                            }
                            saveCurrencyBalance(i);
                            if (d != null) {
                                d.onGetCurrencyBalanceResponse(nodeTrimValue3, i);
                            }
                        } catch (Exception e2) {
                            TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SERVER_ERROR, "Error parsing XML and calling listener: " + e2.toString()));
                            if (d != null) {
                                d.onGetCurrencyBalanceResponseFailure("Failed to get currency balance");
                            }
                        }
                    } else {
                        TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SERVER_ERROR, "getCurrencyBalance response is invalid -- missing tags."));
                    }
                } else {
                    TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SERVER_ERROR, "getCurrencyBalance response is invalid -- missing <Success> tag."));
                }
            }
        } else {
            TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SERVER_ERROR, "getCurrencyBalance response is NULL"));
        }
        if (d != null) {
            d.onGetCurrencyBalanceResponseFailure("Failed to get currency balance");
        }
    }

    private synchronized void b(TapjoyHttpURLResponse tapjoyHttpURLResponse) {
        String nodeTrimValue = "Failed to spend currency";
        if (tapjoyHttpURLResponse.response != null) {
            Document documentBuildDocument = TapjoyUtil.buildDocument(tapjoyHttpURLResponse.response);
            if (documentBuildDocument != null) {
                String nodeTrimValue2 = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("Success"));
                if (nodeTrimValue2 != null && nodeTrimValue2.equals("true")) {
                    String nodeTrimValue3 = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("TapPoints"));
                    String nodeTrimValue4 = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("CurrencyName"));
                    if (nodeTrimValue3 != null && nodeTrimValue4 != null) {
                        int i = Integer.parseInt(nodeTrimValue3);
                        saveCurrencyBalance(i);
                        if (e != null) {
                            e.onSpendCurrencyResponse(nodeTrimValue4, i);
                        }
                    } else {
                        TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SERVER_ERROR, "spendCurrency response is invalid -- missing tags."));
                    }
                } else if (nodeTrimValue2 != null && nodeTrimValue2.endsWith("false")) {
                    nodeTrimValue = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("Message"));
                    TapjoyLog.i("TJCurrency", nodeTrimValue);
                    if ("BalanceTooLowError".equals(TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("MessageCode")))) {
                        es.a();
                    }
                } else {
                    TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SERVER_ERROR, "spendCurrency response is invalid -- missing <Success> tag."));
                }
            }
        } else {
            TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SERVER_ERROR, "spendCurrency response is NULL"));
        }
        if (e != null) {
            e.onSpendCurrencyResponseFailure(nodeTrimValue);
        }
    }

    private synchronized void c(TapjoyHttpURLResponse tapjoyHttpURLResponse) {
        String nodeTrimValue = "Failed to award currency";
        if (tapjoyHttpURLResponse.response != null) {
            Document documentBuildDocument = TapjoyUtil.buildDocument(tapjoyHttpURLResponse.response);
            if (documentBuildDocument != null) {
                String nodeTrimValue2 = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("Success"));
                if (nodeTrimValue2 != null && nodeTrimValue2.equals("true")) {
                    String nodeTrimValue3 = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("TapPoints"));
                    String nodeTrimValue4 = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("CurrencyName"));
                    if (nodeTrimValue3 != null && nodeTrimValue4 != null) {
                        int i = Integer.parseInt(nodeTrimValue3);
                        saveCurrencyBalance(i);
                        if (f != null) {
                            f.onAwardCurrencyResponse(nodeTrimValue4, i);
                        }
                    } else {
                        TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SERVER_ERROR, "awardCurrency response is invalid -- missing tags."));
                    }
                } else if (nodeTrimValue2 != null && nodeTrimValue2.endsWith("false")) {
                    nodeTrimValue = TapjoyUtil.getNodeTrimValue(documentBuildDocument.getElementsByTagName("Message"));
                    TapjoyLog.i("TJCurrency", nodeTrimValue);
                } else {
                    TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SERVER_ERROR, "awardCurrency response is invalid -- missing <Success> tag."));
                }
            }
        } else {
            TapjoyLog.e("TJCurrency", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SERVER_ERROR, "awardCurrency response is NULL"));
        }
        if (f != null) {
            f.onAwardCurrencyResponseFailure(nodeTrimValue);
        }
    }
}
