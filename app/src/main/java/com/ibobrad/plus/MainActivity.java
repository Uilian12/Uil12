
package com.ibobrad.plus;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(20, 20, 20));

        TextView titulo = new TextView(this);
        titulo.setText("IBO BRAD PLUS");
        titulo.setTextSize(28);
        titulo.setTextColor(Color.WHITE);
        titulo.setGravity(Gravity.CENTER);

        EditText usuario = new EditText(this);
        usuario.setHint("Usuário");
        usuario.setSingleLine(true);

        EditText senha = new EditText(this);
        senha.setHint("Senha");
        senha.setInputType(129);

        Button entrar = new Button(this);
        entrar.setText("ENTRAR");

        layout.addView(titulo);
        layout.addView(usuario);
        layout.addView(senha);
        layout.addView(entrar);

        setContentView(layout);
    }
}
