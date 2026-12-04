package ph.edu.nu.campusevents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        EditText eventInput = findViewById(R.id.eventInput);
        EditText seatInput = findViewById(R.id.seatInput);

        findViewById(R.id.openDetails).setOnClickListener(view -> {
            String title = eventInput.getText().toString().trim();
            if (title.isEmpty()) {
                eventInput.setError("Enter an event title");
                eventInput.requestFocus();
                return;
            }

            String rawSeats = seatInput.getText().toString().trim();
            int seats;
            try {
                seats = Integer.parseInt(rawSeats);
                if (seats < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                seatInput.setError("Enter a whole number of 0 or more");
                seatInput.requestFocus();
                return;
            }

            Intent details = new Intent(this, EventDetailsActivity.class);
            details.putExtra(IntentKeys.TITLE, title);
            details.putExtra(IntentKeys.SEATS, seats);
            details.putExtra(IntentKeys.VENUE, "National University Manila");
            startActivity(details);
        });
    }
}