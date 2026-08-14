package school.hei.blocnotes.model;

import java.util.List;

public record User (
        String id,
        String firstName,
        String lastName,
        String userName,
        String email,
        UserStatus status,
        List<Note> notes
){
}
