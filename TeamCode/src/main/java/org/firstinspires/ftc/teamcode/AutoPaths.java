package org.firstinspires.ftc.teamcode.teamcode;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.Robot;

public class AutoPaths {
    static final PoseFactory poseFactory = PoseFactory.degrees();
    static final Pose init = poseFactory.of(org.firstinspires.ftc.teamcode.Robot.width/2, 44 - (org.firstinspires.ftc.teamcode.Robot.length /2), 90);
    static final Pose audienceScoring = poseFactory.of(61, org.firstinspires.ftc.teamcode.Robot.length /2, 90);
    static final Pose garden = poseFactory.of(org.firstinspires.ftc.teamcode.Robot.width/2, org.firstinspires.ftc.teamcode.Robot.length /2, 90);
    static final Pose startToGardenControl1 = poseFactory.of(7.8125, 36, 0);
    //    static final Pose oppositeScoring = poseFactory.of(56+(Robot.width/2), Robot.fieldLength-(Robot.length), -90);
    static final Pose oppositeScoring = poseFactory.of(61.5, 128, -95);
    static final Pose gardenToOppositeScoringControl1 = poseFactory.of(56.1793, 28.5991, 0);
    static final Pose gardenToOppositeScoringControl2 = poseFactory.of(5.3126, 137.6475, 0);
    static final Pose gardenToOppositeScoringControl3 = poseFactory.of(6.3797, 133.8852, 0);
    static final Pose control1 = poseFactory.of(72, 118, 0);
    static final Pose gardenToOppositeScoringControl4 = poseFactory.of(88.1518, 79.6597, 0);
    static final Pose oppositePark = poseFactory.of(15, 93, 0);
    static final Pose gardenToOppositeParkControl1 = poseFactory.of(27, 25, 0);
    static final Pose park = poseFactory.of(13, 120, 0);
    static final Pose oppositeScoringToStartControl1 = poseFactory.of(83.794, 110.6712, 0);
    static final Pose backFlowerPrep = poseFactory.of(46.75, 118.5, -90);
    static final Pose backFlowerIntake = poseFactory.of(46.75, org.firstinspires.ftc.teamcode.Robot.fieldLength-(5.5 + (Robot.length/2)), -90);
    static Path oppositeScoringToBackFlowerIntakePrep() {
        return Paths.curve(oppositeScoring, control1, backFlowerPrep).constant(oppositeScoring);
    }
    static Path backFlowerPrepToOppositeScoring() {
        return Paths.curve(backFlowerPrep, control1, oppositeScoring).constant(backFlowerPrep);
    }
    static Path backFlowerPrepToBackFlowerIntake() {
        return Paths.line(backFlowerPrep, backFlowerIntake).constant(backFlowerPrep);
    }
    static Path backFlowerIntakeToBackFlowerPrep() {
        return Paths.line(backFlowerIntake, backFlowerPrep).constant(backFlowerIntake);
    }
    static Path oppositeScoringToPark() {
        return Paths.curve(oppositeScoring, oppositeScoringToStartControl1, park).linear(oppositeScoring, park);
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
        return Paths.curve(garden, gardenToOppositeScoringControl1, gardenToOppositeScoringControl2, gardenToOppositeScoringControl3, gardenToOppositeScoringControl4, oppositeScoring).linear(garden, oppositeScoring);
    }
}

