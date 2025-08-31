package com.mypro.model.componets;

import com.mypro.manager.CannonManager;
import com.mypro.model.interfaces.OnClickListener;

/**
 * Logic for the button that decreases the cannon level
 */
public class DownCannonButtonListener implements OnClickListener {

    @Override
    public void onClick() {
        CannonManager.getCannonManager().downCannon();
    }
}
