//package org.firstinspires.ftc.teamcode;
//
//import static com.pedropathing.ivy.pedro.PedroCommands.hold;
//
//import com.pedropathing.ivy.Command;
//import com.pedropathing.ivy.Scheduler;
//import com.pedropathing.math.Pose;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//@TeleOp(name = "TeleOpAutoalign")
//public class TeleOpAutoAlign extends LinearOpMode {
//    Robot robot;
//    boolean shooterOn;
//    Command activeCommand = null;
//    @Override
//    public void runOpMode() {
//        // INIT
//        Scheduler.reset();
//        robot = new Robot(hardwareMap);
//        telemetry.addData("Status", "Initialized");
//        telemetry.update();
//
//        while (!isStarted() && !isStopRequested()) {
//            robot.follower.update();
//            telemetry.addData("position", "x: %.2f y %.2f", robot.follower.pose().x(), robot.follower.pose().y());
//            telemetry.update();
//        }
//        if (isStopRequested()) {
//            return;
//        }
//        //START
//        telemetry.addData("Status", "Running");
//        telemetry.update();
//
//        while (opModeIsActive()) {
//            //ITERATIVE
//            robot.follower.update();
//            Scheduler.execute();
//            boolean isDriving = ((Math.abs(gamepad1.left_stick_x)>0.05) || (Math.abs(gamepad1.left_stick_y)>0.05) || (Math.abs(gamepad1.right_stick_x)>0.05));
//            if (gamepad1.bWasPressed() && !isDriving) {
//                if (activeCommand == null){
//                    Pose[] poses = {AutoPathsOg.oppositeScoring, AutoPathsOg.startScoring};
//                    Pose closest = null;
//                    for (Pose pose : poses) {
//                        if (robot.isDistance(pose, 12)) {
//                            closest = pose;
//                        }
//                    }
//                    if (closest != null) {
//                        activeCommand = align(closest);
//                        Scheduler.schedule(activeCommand);
//                    }
//                }
//            }
//            if (isDriving && activeCommand != null) {
//                activeCommand.cancel();
//                activeCommand = null;
//            }
//            if (activeCommand == null){
//                robot.drive(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);
//                if (activeCommand != null) {
//                    activeCommand.cancel();
//                    activeCommand = null;
//                    robot.setIndexerOpen(false);
//                    robot.setShooterOn(false);
//                }
//            }
//            if (gamepad1.leftBumperWasPressed()) {
//                shooterOn = !shooterOn;
//            }
//
//            robot.setIndexerOpen(gamepad1.a);
////
//            if (gamepad2.a) {
//                robot.intake.setPower(-1);
//            } else {
//                robot.intake.setPower(gamepad1.right_bumper ? 0.7 : 0);
//            }
//            robot.setShooterOn(shooterOn);
//        }
//        //DEINIT
//    }
//
//    Command align(Pose pose) {
//        return hold(robot.follower, pose);
//    }
//}
