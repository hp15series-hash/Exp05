package com.example.exp05;

import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import java.util.*;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    List<String> items = Arrays.asList("Item 1","Item 2","Item 3","Item 4");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        listView = findViewById(R.id.listView);
        FloatingActionButton fab = findViewById(R.id.fab);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );

        listView.setAdapter(adapter);
        registerForContextMenu(listView);

        findViewById(R.id.btnSimpleDialog).setOnClickListener(v -> showSimpleDialog());
        findViewById(R.id.btnCustomDialog).setOnClickListener(v -> showCustomDialog());

        fab.setOnClickListener(v ->
                Snackbar.make(v, "Snackbar message", Snackbar.LENGTH_LONG).show());
    }

    private void showSimpleDialog() {
        new MaterialAlertDialogBuilder(this)
                .setTitle("Simple Dialog")
                .setMessage("This is a simple dialog")
                .setPositiveButton("OK", (d, w) ->
                        Toast.makeText(this, "OK clicked", Toast.LENGTH_SHORT).show())
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showCustomDialog() {
        View view = getLayoutInflater().inflate(R.layout.dialog_custom, null);

        new MaterialAlertDialogBuilder(this)
                .setTitle("Custom Dialog")
                .setView(view)
                .setPositiveButton("Submit", (d, w) ->
                        Toast.makeText(this, "Submitted", Toast.LENGTH_SHORT).show())
                .setNegativeButton("Cancel", null)
                .show();
    }

    // Option Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        Toast.makeText(this, item.getTitle()+" clicked", Toast.LENGTH_SHORT).show();
        return true;
    }

    // Context Menu
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        Toast.makeText(this, item.getTitle()+" selected", Toast.LENGTH_SHORT).show();
        return true;
    }
}