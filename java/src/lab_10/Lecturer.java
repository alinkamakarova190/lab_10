package lab_10;

import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {

    public Lecturer(int ssNo, String name, String fieldOfStudy) {
        super(ssNo, name, fieldOfStudy);
    }

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }
}
