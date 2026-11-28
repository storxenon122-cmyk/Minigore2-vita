package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.chartboost.sdk.Libraries.CBLogging;
import org.json.JSONObject;

@SuppressLint({"ViewConstructor"})
public class v extends u {
    private final z c;
    private final Button d;
    private bb e;
    private JSONObject f;

    public v(z zVar, Context context) {
        super(zVar, context);
        this.c = zVar;
        this.d = new Button(context);
        this.d.setTextColor(-14571545);
        this.d.setText("Preview");
        this.d.setOnClickListener(new 1());
        addView(this.d, 2);
    }

    class 1 implements View.OnClickListener {
        1() {
        }

        @Override
        public void onClick(View v) {
            v.this.c();
        }
    }

    @Override
    public void a(JSONObject jSONObject, int i) {
        super.a(jSONObject, i);
        this.f = jSONObject;
    }

    void c() {
        CBLogging.c(this, "play the video");
        if (this.e == null) {
            this.e = new bb(getContext());
            this.c.e().addView(this.e, new RelativeLayout.LayoutParams(-1, -1));
            this.e.setVisibility(8);
        }
        bc bcVar = this.c.f.a.j.a;
        bb bbVar = this.e;
        bbVar.a().a(new 2(bcVar, bbVar));
        bcVar.a(true, bbVar);
        bbVar.a().a();
    }

    class 2 implements MediaPlayer.OnCompletionListener {
        final bc a;
        final bb b;

        2(bc bcVar, bb bbVar) {
            this.a = bcVar;
            this.b = bbVar;
        }

        @Override
        public void onCompletion(MediaPlayer arg0) {
            this.a.a(false, this.b);
        }
    }
}
