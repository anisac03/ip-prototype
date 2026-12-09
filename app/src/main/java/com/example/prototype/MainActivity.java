package com.example.prototype;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.EditText;
import android.widget.Button;
import android.view.View;

import java.util.ArrayList;
import android.widget.ListView;
import android.widget.ArrayAdapter;

/*
 * Android application prototype - application logic.
 * Generated activity structure retained from Android Studio (B1.6).
 * Official Android documentation and GeeksForGeeks tutorial examples adapted.
 * See Appendix B.1 and Appendix C.
 */

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Initialises the activity and load its XML containing the application's interface.
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Android Studio generated window insets handling (B1.6).
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            // Adds padding to prevent content from overlapping the system status and navigation bars.
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Gets references to the views declared in activity_main.XML (B1.1, B1.4).
        EditText itemInput = findViewById(R.id.itemInput);
        Button addButton = findViewById(R.id.addButton);
        ListView itemListView = findViewById(R.id.itemListView);

        // Store item names in memory using a dynamic list and created outside onClick
        // to retain previously added items between button presses.
        ArrayList<String> items = new ArrayList<>();

        // Creates an ArrayAdapter to connect the ArrayList data to the ListView, adapted from B1.1.
        // simple_list_item_1 provides a basic Android layout for displaying each item.
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, items);

        // Connects the adapter to the ListView so that stored items can be displayed.
        itemListView.setAdapter(adapter);

        // Button click handling and inputted text retrieval, adapted from B1.4.
        // OnClickListener detects when the user presses the Add Item button.
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Retrieves the current input when the button is pressed and removes surrounding whitespace.
                String itemName = itemInput.getText().toString().trim();

                // Rejects empty or whitespace only input.
                if (itemName.isEmpty()) {
                    itemInput.setError("Please enter an item name"); // Displays an error message underneath the input field.
                } else {
                    items.add(itemName); // Adds the valid item name to the ArrayList.
                    adapter.notifyDataSetChanged(); // Updates the ListView to display the newly added item (B1.1).
                    itemInput.setText(""); // Clears the input field for the next item.
                }

            }
        });
    }
}

