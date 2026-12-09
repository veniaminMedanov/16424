package org.firstinspires.ftc.teamcode.teamcode;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPathsOg {
    static final PoseFactory poseFactory = PoseFactory.degrees();
    static final Pose startScoring = poseFactory.of(61, 9, 90);
    static final Pose start = poseFactory.of(9, 9, 90);
    static final Pose path1Control1 = poseFactory.of(30.913, 29.7624, 0);
    static final Pose oppositeScoring = poseFactory.of(59.1, 132.5, -90);
    static final Pose oppositeScoringControl1 = poseFactory.of(24.3586, 35.9429, 0);
    static final Pose oppositeScoringControl2 = poseFactory.of(10.8764, 127.6923, 0);
    static final Pose oppositeScoringControl3 = poseFactory.of(69.0675, 99.0022, 0);

    static final Pose point3Control1 = poseFactory.of(68.2832, 116.002, 0);
    static final Pose point3Control2 = poseFactory.of(22.8322, 81.8766, 0);
    static final Pose point3Control23 = poseFactory.of(11.8, 29.57, 0);


    static final Pose point4Control1 = poseFactory.of(32.3972, 94.288, 0);
    static final Pose park = poseFactory.of(16, 96, 0);
    static final Pose park2 = poseFactory.of(12, 100, 0);
    static final Pose parkControl1 = poseFactory.of(68.2832, 116.002, 0);
    static final Pose parkControl2 = poseFactory.of(22.8322, 81.8766, 0);

    static Path path1() {
        return Paths.curve(startScoring, path1Control1, start).constant(start);
    }
    static Path forward() {
        return Paths.line(poseFactory.of(0, 0, 90), poseFactory.of(0, 24, 90)).constant(poseFactory.of(0, 0, 90));
    }

    static Path path2() {
        return Paths.curve(start, oppositeScoringControl1, oppositeScoringControl2, oppositeScoringControl3, oppositeScoring).linear(start, oppositeScoring);
    }
    static Path path2_alt() {
        return Paths.curve(start, path1Control1, startScoring).constant(start);
    }
    static Path path3() {
        return Paths.curve(oppositeScoring, point3Control1, point3Control2, park2).linear(oppositeScoring, park);
    }
    static Path path3_alt() {
        return Paths.curve(startScoring, point3Control23, point4Control1, park).linear(startScoring, park);
    }
}
