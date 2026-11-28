package com.tapjoy;

import android.app.Activity;
import android.content.Context;
import android.opengl.GLSurfaceView;
import com.tapjoy.internal.du;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;

public final class Tapjoy {
    public static final String INTENT_EXTRA_PUSH_PAYLOAD = "com.tapjoy.PUSH_PAYLOAD";

    public static String getVersion() {
        return du.a().b();
    }

    public static void setDebugEnabled(boolean enable) {
        du.a().a(enable);
    }

    public static boolean connect(Context context, String sdkKey) {
        return du.a().a(context, sdkKey);
    }

    public static boolean connect(Context context, String sdkKey, Hashtable hashtable) {
        return du.a().a(context, sdkKey, hashtable, (TJConnectListener) null);
    }

    public static synchronized boolean connect(Context applicationContext, String sdkKey, Hashtable hashtable, TJConnectListener publisherListener) {
        return du.a().a(applicationContext, sdkKey, hashtable, publisherListener);
    }

    public static TJPlacement getPlacement(String placementName, TJPlacementListener listener) {
        return du.a().a(placementName, listener);
    }

    public static void setActivity(Activity activity) {
        du.a().a(activity);
    }

    public static void getCurrencyBalance(TJGetCurrencyBalanceListener listener) {
        du.a().a(listener);
    }

    public static void spendCurrency(int amount, TJSpendCurrencyListener listener) {
        du.a().a(amount, listener);
    }

    public static void awardCurrency(int amount, TJAwardCurrencyListener listener) {
        du.a().a(amount, listener);
    }

    public static void setEarnedCurrencyListener(TJEarnedCurrencyListener listener) {
        du.a().a(listener);
    }

    @Deprecated
    public static void setCurrencyMultiplier(float multiplier) {
        du.a().a(multiplier);
    }

    @Deprecated
    public static float getCurrencyMultiplier() {
        return du.a().c();
    }

    public static void trackPurchase(String productId, String currencyCode, double price, String campaignId) {
        du.a().a(productId, currencyCode, price, campaignId);
    }

    public static void trackPurchase(String skuDetails, String purchaseData, String dataSignature, String campaignId) {
        du.a().a(skuDetails, purchaseData, dataSignature, campaignId);
    }

    @Deprecated
    public static void trackPurchase(String skuDetails, String campaignId) {
        du.a().a(skuDetails, campaignId);
    }

    public static void trackEvent(String name) {
        du.a().a(name);
    }

    public static void trackEvent(String name, long value) {
        du.a().a(name, value);
    }

    public static void trackEvent(String category, String name, long value) {
        du.a().a(category, name, value);
    }

    public static void trackEvent(String category, String name, String parameter1, String parameter2) {
        du.a().b(category, name, parameter1, parameter2);
    }

    public static void trackEvent(String category, String name, String parameter1, String parameter2, long value) {
        du.a().a(category, name, parameter1, parameter2, value);
    }

    public static void trackEvent(String category, String name, String parameter1, String parameter2, String valueName, long value) {
        du.a().a(category, name, parameter1, parameter2, valueName, value);
    }

    public static void trackEvent(String category, String name, String parameter1, String parameter2, String value1Name, long value1, String value2Name, long value2) {
        du.a().a(category, name, parameter1, parameter2, value1Name, value1, value2Name, value2);
    }

    public static void trackEvent(String category, String name, String parameter1, String parameter2, String value1Name, long value1, String value2Name, long value2, String value3Name, long value3) {
        du.a().a(category, name, parameter1, parameter2, value1Name, value1, value2Name, value2, value3Name, value3);
    }

    public static void trackEvent(String category, String name, String parameter1, String parameter2, Map map) {
        du.a().a(category, name, parameter1, parameter2, map);
    }

    public static void startSession() {
        du.a().d();
    }

    public static void endSession() {
        du.a().e();
    }

    public static void onActivityStart(Activity activity) {
        du.a().b(activity);
    }

    public static void onActivityStop(Activity activity) {
        du.a().c(activity);
    }

    public static void setUserID(String userID) {
        setUserID(userID, null);
    }

    public static void setUserID(String userID, TJSetUserIDListener listener) {
        du.a().a(userID, listener);
    }

    public static void setUserLevel(int userLevel) {
        du.a().a(userLevel);
    }

    public static void setUserFriendCount(int friendCount) {
        du.a().b(friendCount);
    }

    public static void setAppDataVersion(String dataVersion) {
        du.a().b(dataVersion);
    }

    public static void setUserCohortVariable(int variableIndex, String value) {
        du.a().a(variableIndex, value);
    }

    public static Set getUserTags() {
        return du.a().f();
    }

    public static void setUserTags(Set set) {
        du.a().a(set);
    }

    public static void clearUserTags() {
        du.a().g();
    }

    public static void addUserTag(String tag) {
        du.a().c(tag);
    }

    public static void removeUserTag(String tag) {
        du.a().d(tag);
    }

    public static void setVideoListener(TJVideoListener listener) {
        du.a().a(listener);
    }

    public static void enablePaidAppWithActionID(String paidAppPayPerActionID) {
        du.a().e(paidAppPayPerActionID);
    }

    public static void actionComplete(String actionID) {
        du.a().f(actionID);
    }

    public static void setGcmSender(String senderId) {
        du.a().g(senderId);
    }

    public static boolean isPushNotificationDisabled() {
        return du.a().h();
    }

    public static void setPushNotificationDisabled(boolean disabled) {
        du.a().b(disabled);
    }

    public static void loadSharedLibrary() {
        try {
            System.loadLibrary("tapjoy");
        } catch (UnsatisfiedLinkError e) {
        }
    }

    public static void setGLSurfaceView(GLSurfaceView glSurfaceView) {
        du.a().a(glSurfaceView);
    }

    public static String getSupportURL() {
        return du.a().h(null);
    }

    public static String getSupportURL(String currencyId) {
        return du.a().h(currencyId);
    }

    public static boolean isConnected() {
        return du.a().i();
    }
}
