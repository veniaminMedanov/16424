package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPaths {
    static final PoseFactory poseFactory = PoseFactory.degrees();
    static final Pose init = poseFactory.of(Robot.width/2, 44 - (Robot.length /2), 90);
    static final Pose audienceScoring = poseFactory.of(61, Robot.length /2, 90);
    static final Pose garden = poseFactory.of(Robot.width/2, Robot.length /2, 90);
    static final Pose startToGardenControl1 = poseFactory.of(7.8125, 36, 0);
//    static final Pose oppositeScoring = poseFactory.of(56+(Robot.width/2), Robot.fieldLength-(Robot.length), -90);
    static final Pose oppositeScoring = poseFactory.of(38.5369, 130.0439, -65);
    static final Pose gardenToOppositeScoringControl1 = poseFactory.of(30.4366, 0, 0);
    static final Pose gardenToOppositeScoringControl2 = poseFactory.of(15.9014, 90.0723, 0);
    static final Pose oppositePark = poseFactory.of(15, 93, 0);
    static final Pose gardenToOppositeParkControl1 = poseFactory.of(27, 25, 0);
    static final Pose park = poseFactory.of(13, 120, 0);
    static final Pose oppositeScoringToStartControl1 = poseFactory.of(83.794, 110.6712, 0);
    static final Pose backFlowerPrep = poseFactory.of(46.75, 118.5, -90);
    static final Pose oppositeScoringToBackFlowerPrepControl1 = poseFactory.of(31.5166, 122.1085, 0);
    static final Pose backFlowerIntake = poseFactory.of(46.75, Robot.fieldLength-(5.75 + (Robot.length/2)), -90);
    static Path oppositeScoringToBackFlowerIntakePrep() {
        return Paths.curve(oppositeScoring, oppositeScoringToBackFlowerPrepControl1, backFlowerPrep).linear(oppositeScoring, backFlowerPrep);
    }
    static Path backFlowerPrepToOppositeScoring() {
        return Paths.curve(backFlowerPrep, oppositeScoringToBackFlowerPrepControl1, oppositeScoring).linear(backFlowerPrep, oppositeScoring);
    }
    static Path backFlowerPrepToBackFlowerIntake() {
        return Paths.line(backFlowerPrep, backFlowerIntake).constant(backFlowerPrep);
    }
    static Path backFlowerIntakeToBackFlowerPrep() {
        return Paths.line(backFlowerIntake, backFlowerPrep).constant(backFlowerIntake);
    }
    static Path oppositeScoringToPark() {
        return Paths.line(oppositeScoring, park).linear(oppositeScoring, park);
    }

    static Path startToGarden() {
        return Paths.curve(audienceScoring, startToGardenControl1, garden).constant(garden);
    }

    static Path gardenToOppositePark() {
        return Paths.curve(garden, gardenToOppositeParkControl1, oppositePark).linear(garden, oppositePark);
    }

    static Path initToStart() {
        return Paths.line(init, audienceScoring).constant(audienceScoring);
    }

    static Path gardenToOppositeScoring() {
        return Paths.curve(garden, gardenToOppositeScoringControl1, gardenToOppositeScoringControl2, oppositeScoring).linear(garden, oppositeScoring);
//        return Paths.line(garden, oppositeScoring).tangent();
    }
}

