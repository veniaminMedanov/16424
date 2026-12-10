import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPathsOg {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(7.8125, 34.775, 90);
    private final Pose leftCornerToStart = poseFactory.of(61, 8.875, 90);
    private final Pose startToGarden = poseFactory.of(7.8125, 8.875, 90);
    private final Pose startToGardenControl1 = poseFactory.of(7.8125, 36, 0);
    private final Pose point3 = poseFactory.of(33, 127, 90);
    private final Pose point4 = poseFactory.of(38.7294, 129.6912, -65);
    private final Pose point5 = poseFactory.of(38.7369, 104.5434, -65);
    private final Pose point6 = poseFactory.of(15.7857, 91.1657, 0);

    public Path leftCornerToStart() {
        return Paths.line(start, leftCornerToStart).constant(leftCornerToStart);
    }

    public Path startToGarden() {
        return Paths.curve(leftCornerToStart, startToGardenControl1, startToGarden).constant(startToGarden);
    }

    public Path path3() {
        return Paths.line(startToGarden, point3).constant(point3);
    }

    public Path path4() {
        return Paths.line(point3, point4).constant(point4);
    }

    public Path path5() {
        return Paths.line(point4, point5).constant(point5);
    }

    public Path path6() {
        return Paths.line(point5, point6).constant(point6);
    }
}
