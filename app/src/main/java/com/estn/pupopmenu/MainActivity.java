package com.estn.pupopmenu;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Récupérer le bouton
        Button btnOpen = findViewById(R.id.buttonOpenPopup);

        // 2. Définir l'action au clic
        btnOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showPopupMenu(view);
            }
        });
    }

    private void showPopupMenu(View view) {
        // A. Création du PopupMenu attaché à la vue (le bouton)
        PopupMenu popup = new PopupMenu(this, view);

        // B. On "gonfle" (inflate) le XML
        popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());

        // C. Gestion du clic sur les options du menu
        popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.pop_edit) {
                    Toast.makeText(MainActivity.this, "Modification...", Toast.LENGTH_SHORT).show();
                    return true;
                }
                else if (id == R.id.pop_share) {
                    Toast.makeText(MainActivity.this, "Partage...", Toast.LENGTH_SHORT).show();
                    return true;
                }
                else if (id == R.id.pop_delete) {
                    Toast.makeText(MainActivity.this, "Suppression effectuée", Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            }
        });

        // D. IMPORTANT : Ne pas oublier d'afficher le menu !
        popup.show();
    }
}