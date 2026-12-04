package ph.edu.nu.campusevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EventDetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        Intent source = getIntent();
        String title = source.getStringExtra(IntentKeys.TITLE);
        int seats = source.getIntExtra(IntentKeys.SEATS, -1);
        String venue = source.getStringExtra(IntentKeys.VENUE);

        TextView titleView = findViewById(R.id.eventTitle);
        TextView seatsView = findViewById(R.id.seatCount);
        TextView venueView = findViewById(R.id.venueText);
        titleView.setText(title == null ? "Untitled event" : title);
        seatsView.setText(seats < 0 ? "Seats unavailable" : "Seats: " + seats);
        venueView.setText(venue == null ? "Venue unavailable" : venue);

        Button openMap = findViewById(R.id.openMap);
        openMap.setEnabled(venue != null && !venue.trim().isEmpty());
        openMap.setOnClickListener(view -> {
            Uri location = Uri.parse("geo:0,0?q=" + Uri.encode(venue));
            Intent maps = new Intent(Intent.ACTION_VIEW, location);
            try {
                startActivity(maps);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No map app available.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}