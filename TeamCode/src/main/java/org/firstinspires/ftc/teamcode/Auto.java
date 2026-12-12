package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.commands.Commands.*;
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
                hold(robot.follower, audienceScoring),
                // Shoot
                sequential(
                        setShooterOn(true, 1400),
                        waitMs(500).raceWith(waitUntil(() -> robot.pollen.getVelocity() == 1460)),
                        setIndexerOn(true),
                        waitMs(3500),
                        setIndexerOn(false),
                        setShooterOn(false)
                ),
                // Garden
                parallel(
                        follow(robot.follower, startToGarden()).raceWith(waitMs(2500)),
                        setIntakeOn(true)
                ),
                waitMs(1000),
                // Opposite shoot
                parallel(
                        follow(robot.follower, gardenToOppositeScoring()).raceWith(waitMs(3500)),
                        setShooterOn(true)
                ),
                parallel(
                        setIntakeOn(false),
                        setIndexerOn(true)
                ),
                waitMs(3500),
                // Flower Intake
                parallel(
                        setIndexerOn(false),
                        setShooterOn(false),
                        setIntakeOn(true),
                        follow(robot.follower, oppositeScoringToBackFlowerIntakePrep()).raceWith(waitMs(1500))
                ),
                parallel(
                        setDescorerOn(true),
                        waitMs(500)
                ),
                parallel(
                        follow(robot.follower, backFlowerPrepToBackFlowerIntake()).raceWith(waitMs(1000)),
                        waitMs(4000)
                ),
                follow(robot.follower, backFlowerIntakeToBackFlowerPrep()).raceWith(waitMs(1000)),
                setDescorerOn(false),
                // Shoot
                parallel(
                        setShooterOn(true),
                        follow(robot.follower, backFlowerPrepToOppositeScoring()).raceWith(waitMs(1500))
                ),
                setIndexerOn(true),
                waitMs(3500),
                // Park
                parallel(
                        setIndexerOn(false),
                        setShooterOn(false),
                        follow(robot.follower, oppositeScoringToPark()).raceWith(waitMs(2500))
                )
        );
    }

    Command setShooterOn(boolean on) {
        return instant(() -> robot.setShooterOn(on));
    }

    Command setShooterOn(boolean on, double speed) {return instant(() -> robot.setShooterOn(on, speed));}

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
