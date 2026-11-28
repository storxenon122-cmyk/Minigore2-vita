package com.tapjoy.mraid.view;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tapjoy.mraid.controller.Abstract;
import com.tapjoy.mraid.listener.Player;
import com.tapjoy.mraid.util.MraidPlayer;
import com.tapjoy.mraid.util.Utils;
import com.tapjoy.mraid.view.MraidView;
import java.util.HashMap;
import java.util.Map;

public class ActionHandler extends Activity {
    private HashMap a = new HashMap();
    private RelativeLayout b;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        Bundle extras = getIntent().getExtras();
        this.b = new RelativeLayout(this);
        this.b.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.b.setBackgroundColor(-16777216);
        setContentView(this.b);
        String string = extras.getString("action");
        if (string != null) {
            MraidView.Action actionValueOf = MraidView.Action.valueOf(string);
            switch (actionValueOf) {
                case PLAY_AUDIO:
                    a(extras, actionValueOf).playAudio();
                    break;
                case PLAY_VIDEO:
                    a(extras, actionValueOf).playVideo();
                    break;
            }
        }
    }

    private MraidPlayer a(Bundle bundle, MraidView.Action action) {
        RelativeLayout.LayoutParams layoutParams;
        Abstract.PlayerProperties playerProperties = (Abstract.PlayerProperties) bundle.getParcelable("player_properties");
        Abstract.Dimensions dimensions = (Abstract.Dimensions) bundle.getParcelable("expand_dimensions");
        MraidPlayer mraidPlayer = new MraidPlayer(this);
        mraidPlayer.setPlayData(playerProperties, Utils.getData("expand_url", bundle));
        if (!playerProperties.inline && playerProperties.startStyle.equals(Abstract.FULL_SCREEN)) {
            getWindow().setFlags(1024, 1024);
            getWindow().setFlags(16777216, 16777216);
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(dimensions.width, dimensions.height);
            layoutParams.topMargin = dimensions.y;
            layoutParams.leftMargin = dimensions.x;
        }
        mraidPlayer.setLayoutParams(layoutParams);
        this.b.addView(mraidPlayer);
        this.a.put(action, mraidPlayer);
        mraidPlayer.setListener(new 1());
        return mraidPlayer;
    }

    final class 1 implements Player {
        1() {
        }

        @Override
        public final void onPrepared() {
        }

        @Override
        public final void onError() {
            ActionHandler.this.finish();
        }

        @Override
        public final void onComplete() {
            ActionHandler.this.finish();
        }
    }

    @Override
    protected void onStop() {
        for (Map.Entry entry : this.a.entrySet()) {
            switch ((MraidView.Action) entry.getKey()) {
                case PLAY_AUDIO:
                case PLAY_VIDEO:
                    ((MraidPlayer) entry.getValue()).releasePlayer();
                    break;
            }
        }
        super.onStop();
    }
}
