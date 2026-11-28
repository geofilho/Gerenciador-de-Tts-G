package br.com.geofilho.ttsg;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Como usar: explicação de todas as funções, em seções. Cada título é marcado como cabeçalho (dá para
 * pular de seção em seção pela navegação por títulos do leitor de tela) e cada parágrafo é um item.
 */
public class HelpActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_named_buttons);
        LinearLayout list = findViewById(R.id.named_list);
        try {
            BufferedReader r = new BufferedReader(new InputStreamReader(
                    getResources().openRawResource(R.raw.como_usar), "UTF-8"));
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                boolean heading = line.startsWith("# ");
                TextView t = (TextView) getLayoutInflater().inflate(R.layout.item_named_text, list, false);
                t.setText(heading ? line.substring(2) : line);
                if (heading) {
                    t.setTypeface(t.getTypeface(), android.graphics.Typeface.BOLD);
                    t.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 22);
                    if (Build.VERSION.SDK_INT >= 28) {
                        t.setAccessibilityHeading(true);
                    }
                }
                list.addView(t);
            }
            r.close();
        } catch (Exception ignored) {
        }
    }
}
