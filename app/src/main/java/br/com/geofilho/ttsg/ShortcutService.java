package br.com.geofilho.ttsg;

import android.accessibilityservice.AccessibilityButtonController;
import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

/**
 * Atalho de acessibilidade opcional "Dar nome ao botão": quem quiser escolhe este serviço no botão de
 * acessibilidade, nas teclas de volume ou no botão lateral da Samsung. Fica separado do serviço principal
 * (GboardService), que assim continua ligado sem precisar estar em atalho nenhum.
 */
public class ShortcutService extends AccessibilityService {

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        try {
            getAccessibilityButtonController().registerAccessibilityButtonCallback(
                    new AccessibilityButtonController.AccessibilityButtonCallback() {
                        @Override
                        public void onClicked(AccessibilityButtonController c) {
                            Intent i = new Intent(ShortcutService.this, NameButtonActivity.class);
                            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            try {
                                startActivity(i);
                            } catch (Exception ignored) {
                            }
                        }
                    });
        } catch (Exception ignored) {
        }
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
    }

    @Override
    public void onInterrupt() {
    }
}
