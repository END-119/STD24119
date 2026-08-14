package school.hei.blocnotes.model;

import java.time.Instant;
import java.util.List;

public record Note(
        String id,
        String title,
        String content,
        Instant createdAt,
        Instant updatedAt,
        boolean important,
        List<Tag> tags
) {
}
