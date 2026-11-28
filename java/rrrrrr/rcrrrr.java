package rrrrrr;

import com.immersion.hapticmediasdk.controllers.MediaController;

public class rcrrrr implements Runnable {
    public final MediaController bС04210421042104210421;

    public rcrrrr(MediaController mediaController) {
        this.bС04210421042104210421 = mediaController;
    }

    @Override
    public void run() {
        if (!this.bС04210421042104210421.isPlaying() || MediaController.bъ044A044Aъъъ(this.bС04210421042104210421) == null) {
            return;
        }
        MediaController.bъ044A044Aъъъ(this.bС04210421042104210421).syncUpdate(this.bС04210421042104210421.getCurrentPosition(), this.bС04210421042104210421.getReferenceTimeForCurrentPosition());
        MediaController.bъ044A044Aъъъ(this.bС04210421042104210421).getHandler().removeCallbacks(this);
        MediaController.bъ044A044Aъъъ(this.bС04210421042104210421).getHandler().postDelayed(this, 1000L);
    }
}
