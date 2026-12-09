package org.firstinspires.ftc.teamcode.teamcode;

import static com.pedropathing.ivy.pedro.PedroCommands.hold;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.AutoPaths;
import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;

import java.util.ArrayList;

@TeleOp(name = "TeleOp")
public class TeleOpAutoAlignAprilTag extends LinearOpMode {
    org.firstinspires.ftc.teamcode.Robot robot;
    boolean shooterOn = false;
    boolean descorerOn = false;
    Command activeCommand = null;
    org.firstinspires.ftc.teamcode.Team team = org.firstinspires.ftc.teamcode.Team.BLUE;
    @Override
    public void runOpMode() {
        // INIT
        Scheduler.reset();
        robot = new Robot(hardwareMap);
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        while (!isStarted() && !isStopRequested()) {
            robot.follower.update();
            telemetry.addData("position", "x: %.2f y %.2f", robot.follower.pose().x(), robot.follower.pose().y());
            telemetry.addData("Team (a for red, b for blue)", team.name());
            telemetry.update();
            if (gamepad1.aWasPressed()) {
                team = org.firstinspires.ftc.teamcode.Team.RED;
            } else if (gamepad1.bWasPressed()) {
                team = org.firstinspires.ftc.teamcode.Team.BLUE;
            }
            telemetry.update();
        }
        if (isStopRequested()) {
            return;
        }
        //START
        telemetry.addData("Status", "Running");
        telemetry.update();

        while (opModeIsActive()) {
            //ITERATIVE
            robot.follower.update();
            Scheduler.execute();
            boolean isDriving = ((Math.abs(gamepad1.left_stick_x)>0.05) || (Math.abs(gamepad1.left_stick_y)>0.05) || (Math.abs(gamepad1.right_stick_x)>0.05));
            if (gamepad1.bWasPressed() && !isDriving) {
                if (activeCommand == null){
                    AprilTagClusterDetection result = null;
                    ArrayList<AprilTagDetection> detections = robot.aprilTagProcessor.getDetections();
                    for (AprilTagDetection detection: detections) {
                        if (detection instanceof AprilTagClusterDetection) {
                            AprilTagClusterDetection clusterDetection = (AprilTagClusterDetection) detection;
                            if (
                                    clusterDetection.metadata != null &&
                                    clusterDetection.metadata.name.startsWith(team == org.firstinspires.ftc.teamcode.Team.BLUE ? "B" : "R") &&
                                    clusterDetection.ftcPose != null &&
                                    clusterDetection.ftcPose.roll > -90 &&
                                    clusterDetection.ftcPose.roll < 90) {
                                result = clusterDetection;
                            }
                        }
                    }
                    if (result != null) {
                        double offset = result.ftcPose.bearing;
                        Pose pose = AutoPaths.poseFactory.of(robot.follower.pose().x(), robot.follower.pose().y(), Math.toDegrees(robot.follower.pose().heading()) + offset - 15);
                        activeCommand = align(pose);
                        Scheduler.schedule(activeCommand);
                    }
                }
            }
            if (isDriving && activeCommand != null) {
                activeCommand.cancel();
                activeCommand = null;
            }
            if (activeCommand == null){
                robot.drive(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);
                if (activeCommand != null) {
                    activeCommand.cancel();
                    activeCommand = null;
                    robot.setIndexerOpen(false);
                    robot.setShooterOn(false);
                }
            }
            if (gamepad1.leftBumperWasPressed()) {
                shooterOn = !shooterOn;
            }

            robot.setIndexerOpen(gamepad1.right_trigger_pressed);
//
            if (gamepad2.b) {
                robot.intake.setPower(-1);
            } else {
                robot.intake.setPower(gamepad1.right_bumper ? 0.7 : 0);
            }
            robot.setShooterOn(shooterOn);
            robot.setDescorerOn(gamepad2.a);
        }
        //DEINIT
    }

    Command align(Pose pose) {
        return hold(robot.follower, pose);
    }
}
