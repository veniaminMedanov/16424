package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.deadline;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.ivy.pedro.PedroCommands.hold;
import static org.firstinspires.ftc.teamcode.AutoPaths.*;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous
public class Auto extends LinearOpMode {
    Robot robot;
    Team team = Team.BLUE;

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
                team = Team.RED;
            } else if (gamepad1.bWasPressed()) {
                team = Team.BLUE;
            }
        }
        if (isStopRequested()) {
            return;
        }
        //START
        telemetry.addData("Status", "Running");
        telemetry.update();

        Scheduler.schedule(run());

        while (opModeIsActive()) {
            //ITERATIVE
            robot.follower.update();
            Scheduler.execute();
            telemetry.addData("position", "x: %.2f y %.2f", robot.follower.pose().x(), robot.follower.pose().y());
            telemetry.addData("mode", robot.follower.mode().name());
            telemetry.update();
        }
        //DEINIT
    }

    Command run() {
        return sequential(
                instant(() -> robot.follower.holdEnd.set(false)),
                deadline(
                        sequential(
                                setShooterOn(true),
                                waitMs(1000).raceWith(waitUntil(() -> robot.pollen.getVelocity() == 1460)),
                                setIndexerOn(true),
                                waitMs(5000),
                                setIndexerOn(false),
                                setShooterOn(false)
                        ),
                        hold(robot.follower, audienceScoring)
                ),
                parallel(
                        follow(robot.follower, startToGarden()),
                        setIntakeOn(true)
                ),
                hold(robot.follower, garden),
                waitMs(1000),
                parallel(
                        follow(robot.follower, gardenToOppositeScoring()),
                        setShooterOn(true)
                ),
                parallel(
                        setIntakeOn(false),
//                        hold(robot.follower, robot.follower.pose()).raceWith(waitMs(5000)),
                        setIndexerOn(true)
                ),
                parallel(
                        setIndexerOn(false),
                        setShooterOn(false),
                        setIntakeOn(true),
                        follow(robot.follower, oppositeScoringToBackFlowerIntakePrep())
                ),
                parallel(
                        setDescorerOn(true),
                        waitMs(500)
                ),
                parallel(
                        follow(robot.follower, backFlowerPrepToBackFlowerIntake()),
                        waitMs(4000)
                ),
                follow(robot.follower, backFlowerIntakeToBackFlowerPrep()),
                parallel(
                        setDescorerOn(false),
                        waitMs(500)
                ),
                parallel(
                        setShooterOn(true),
                        follow(robot.follower, backFlowerPrepToOppositeScoring())
                ),
                parallel(
                        hold(robot.follower).raceWith(waitMs(5000)),
                        setIndexerOn(true)
                ),
                parallel(
                        setIndexerOn(false),
                        setShooterOn(false),
                        follow(robot.follower, oppositeScoringToPark())
                ),
                hold(robot.follower)
        );
    }
    Command setShooterOn(boolean on) {
        return instant(() -> robot.setShooterOn(on));
    }
    Command setIndexerOn(boolean on) {
        return instant(() -> robot.setIndexerOpen(on));
    }
    Command setIntakeOn(boolean on) {
        return instant(() -> robot.intake.setPower(on ? 1 : 0));
    }
    Command setDescorerOn(boolean on) {
        return instant(() -> robot.setDescorerOn(on));
    }
}

enum Team {
    RED,
    BLUE
}
