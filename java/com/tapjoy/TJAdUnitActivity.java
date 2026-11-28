package com.tapjoy;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.internal.fn;
import com.tapjoy.internal.fz;
import com.tapjoy.mraid.view.BasicWebView;
import com.tapjoy.mraid.view.MraidView;
import java.util.Timer;
import java.util.TimerTask;

public class TJAdUnitActivity extends Activity implements View.OnClickListener {
    private static TJAdUnitActivity a;
    private TJAdUnit b;
    private TJPlacementData c;
    private a d;
    private TJCloseButton g;
    private ProgressBar h;
    private TJAdUnitSaveStateData e = new TJAdUnitSaveStateData();
    private RelativeLayout f = null;
    private boolean i = false;

    static TJAdUnit a(TJAdUnitActivity tJAdUnitActivity) {
        return tJAdUnitActivity.b;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        TapjoyLog.d("TJAdUnitActivity", "TJAdUnitActivity onCreate: " + savedInstanceState);
        super.onCreate(savedInstanceState);
        a = this;
        if (savedInstanceState != null) {
            this.e = (TJAdUnitSaveStateData) savedInstanceState.getSerializable("ad_unit_bundle");
            if (this.e != null && this.e.isVideoComplete) {
                TapjoyLog.d("TJAdUnitActivity", "finishing TJAdUnitActivity");
                finish();
                return;
            }
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.getSerializable("placement_data") != null) {
            this.c = (TJPlacementData) extras.getSerializable("placement_data");
            if (this.c.getContentViewId() != null) {
                TapjoyConnectCore.viewWillOpen(this.c.getContentViewId(), 1);
            }
            if (TJPlacementManager.a(this.c.getKey()) != null) {
                this.b = TJPlacementManager.a(this.c.getKey()).getAdUnit();
            } else {
                this.b = new TJAdUnit();
            }
            if (!this.b.hasCalledLoad()) {
                TapjoyLog.d("TJAdUnitActivity", "No content loaded for ad unit -- loading now");
                this.b.load(this.c, false, this);
            }
            this.b.setAdUnitActivity(this);
            if (Build.VERSION.SDK_INT < 11) {
                setTheme(16973829);
            } else {
                requestWindowFeature(1);
                getWindow().setFlags(1024, 1024);
                getWindow().setFlags(16777216, 16777216);
            }
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            if (!TapjoyConnectCore.isUnitTestMode()) {
                this.d = new a(this, (byte) 0);
                registerReceiver(this.d, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            this.f = new RelativeLayout(this);
            this.f.setLayoutParams(layoutParams);
            this.f.setBackgroundColor(0);
            BasicWebView backgroundWebView = this.b.getBackgroundWebView();
            backgroundWebView.setLayoutParams(layoutParams);
            if (backgroundWebView.getParent() != null) {
                ((ViewGroup) backgroundWebView.getParent()).removeView(backgroundWebView);
            }
            MraidView webView = this.b.getWebView();
            webView.setLayoutParams(layoutParams);
            if (webView.getParent() != null) {
                ((ViewGroup) webView.getParent()).removeView(webView);
            }
            VideoView videoView = this.b.getVideoView();
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(13);
            videoView.setLayoutParams(layoutParams2);
            if (videoView.getParent() != null) {
                ((ViewGroup) videoView.getParent()).removeView(videoView);
            }
            this.f.addView(backgroundWebView);
            this.f.addView(videoView);
            this.f.addView(webView);
            this.h = new ProgressBar(this, null, 16842874);
            if (this.c.hasProgressSpinner()) {
                setProgressSpinnerVisibility(true);
            } else {
                setProgressSpinnerVisibility(false);
            }
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(13);
            this.h.setLayoutParams(layoutParams3);
            this.f.addView(this.h);
            if (!this.b.getWebView().isMraid()) {
                this.g = new TJCloseButton(this);
                this.g.setOnClickListener(this);
                this.f.addView(this.g);
            }
            setContentView(this.f);
            this.b.setVisible(true);
            TJCorePlacement tJCorePlacementA = TJPlacementManager.a(this.c.getKey());
            if (tJCorePlacementA != null) {
                tJCorePlacementA.f();
                return;
            }
            return;
        }
        TapjoyLog.e("TJAdUnitActivity", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Failed to launch AdUnit Activity"));
        finish();
    }

    public void setCloseButtonVisibility(boolean visibility) {
        if (visibility) {
            this.g.setVisibility(0);
        } else {
            this.g.setVisibility(4);
        }
    }

    public void setProgressSpinnerVisibility(boolean visibility) {
        if (visibility) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(4);
        }
    }

    @Override
    public void onBackPressed() {
        handleClose();
    }

    public void handleClose() {
        handleClose(false);
    }

    public void handleClose(boolean shouldForceClose) {
        if (!this.b.getCloseRequested()) {
            TapjoyLog.d("TJAdUnitActivity", "closeRequested");
            this.b.closeRequested(shouldForceClose);
            new Timer().schedule(new 1(), 1000L);
        }
    }

    final class 1 extends TimerTask {
        1() {
        }

        @Override
        public final void run() {
            if (TJAdUnitActivity.a(TJAdUnitActivity.this).getCloseRequested()) {
                TapjoyLog.d("TJAdUnitActivity", "Did not receive callback from content. Closing ad.");
                TJAdUnitActivity.this.finish();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        a = null;
        TapjoyLog.d("TJAdUnitActivity", "onDestroy");
        if (this.b != null) {
            this.b.destroy();
        }
        if (this.d != null && !TapjoyConnectCore.isUnitTestMode()) {
            unregisterReceiver(this.d);
        }
        if (this.c != null && this.c.isBaseActivity()) {
            if (this.c.getContentViewId() != null) {
                TapjoyConnectCore.viewDidClose(this.c.getContentViewId());
            }
            TJCorePlacement tJCorePlacementA = TJPlacementManager.a(this.c.getKey());
            if (tJCorePlacementA != null) {
                tJCorePlacementA.e();
            }
        }
    }

    @Override
    protected void onResume() {
        TapjoyLog.d("TJAdUnitActivity", "onResume");
        super.onResume();
        if (this.b.isLockedOrientation()) {
            setRequestedOrientation(this.b.getOrientation());
        }
        this.b.resume(this.e);
    }

    @Override
    protected void onStart() {
        super.onStart();
        TapjoyLog.d("TJAdUnitActivity", "onStart");
        if (fz.a().n) {
            this.i = true;
            fn.a(this);
        }
        if (!this.c.isBaseActivity()) {
            setResult(-1, getIntent());
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        TapjoyLog.d("TJAdUnitActivity", "onPause");
        this.b.pauseVideo();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        TapjoyLog.d("TJAdUnitActivity", "onSaveInstanceState");
        this.e.seekTime = this.b.getVideoSeekTime();
        this.e.isVideoComplete = this.b.isVideoComplete();
        outState.putSerializable("ad_unit_bundle", this.e);
    }

    @Override
    protected void onStop() {
        if (this.i) {
            this.i = false;
            fn.b(this);
        }
        super.onStop();
        TapjoyLog.d("TJAdUnitActivity", "onStop");
    }

    class a extends BroadcastReceiver {
        private a() {
        }

        a(TJAdUnitActivity tJAdUnitActivity, byte b) {
            this();
        }

        @Override
        public final void onReceive(Context context, Intent intent) {
            if (intent.getBooleanExtra("noConnectivity", false)) {
                TapjoyLog.i("TJAdUnitActivity", "Network connectivity lost during ad unit activity");
                TJAdUnitActivity.this.showErrorDialog();
            }
        }
    }

    public void showErrorDialog() {
        if (!isFinishing()) {
            new AlertDialog.Builder(this).setMessage("An error occured. Please try again later.").setPositiveButton("OK", new 2()).create().show();
        }
    }

    final class 2 implements DialogInterface.OnClickListener {
        2() {
        }

        @Override
        public final void onClick(DialogInterface dialog, int which) {
            TJAdUnitActivity.this.handleClose();
            dialog.cancel();
        }
    }

    @Override
    public void onClick(View v) {
        handleClose();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 327 && data != null && data.hasExtra("placement_data") && this.b != null) {
            this.b.invokeBridgeCallback(((TJPlacementData) data.getSerializableExtra("placement_data")).getCallbackID(), Boolean.TRUE);
        }
    }

    static void a() {
        TJAdUnitActivity tJAdUnitActivity = a;
        if (tJAdUnitActivity != null) {
            tJAdUnitActivity.handleClose(true);
        }
    }
}
