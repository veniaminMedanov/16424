//package org.firstinspires.ftc.teamcode;
//
//import static com.pedropathing.ivy.commands.Commands.instant;
//import static com.pedropathing.ivy.commands.Commands.waitMs;
//import static com.pedropathing.ivy.groups.Groups.sequential;
//import static com.pedropathing.ivy.pedro.PedroCommands.follow;
//
//import com.pedropathing.ivy.Command;
//import com.pedropathing.ivy.Scheduler;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//
//import org.firstinspires.ftc.teamcode.AutoPathsOg;
//import org.firstinspires.ftc.teamcode.Robot;
//
//@Autonomous
//public class AutoAlt extends LinearOpMode {
//    org.firstinspires.ftc.teamcode.Robot robot;
//    org.firstinspires.ftc.teamcode.Team team = org.firstinspires.ftc.teamcode.Team.BLUE;
//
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
//            telemetry.addData("Team (a for red, b for blue", team.name());
//            telemetry.update();
//            if (gamepad1.aWasPressed()) {
//                team = org.firstinspires.ftc.teamcode.Team.RED;
//            } else if (gamepad1.bWasPressed()) {
//                team = org.firstinspires.ftc.teamcode.Team.BLUE;
//            }
//        }
//        if (isStopRequested()) {
//            return;
//        }
//        //START
//        telemetry.addData("Status", "Running");
//        telemetry.update();
//
//        Scheduler.schedule(run());
//
//        while (opModeIsActive()) {
//            //ITERATIVE
//            robot.follower.update();
//            Scheduler.execute();
//        }
//        //DEINIT
//    }
//
//    Command run() {
//        return sequential(
//                instant(() -> robot.setShooterOn(true)),
//                waitMs(7000),
//                instant(() -> robot.setIndexerOpen(true)),
//                waitMs(7000),
//                instant(() -> robot.setShooterOn(false)),
//                instant(() -> robot.setIndexerOpen(false)),
//                follow(robot.follower, AutoPathsOg.path3())
////                follow(robot.follower, Paths.forward())
//        );
//    }
//}
