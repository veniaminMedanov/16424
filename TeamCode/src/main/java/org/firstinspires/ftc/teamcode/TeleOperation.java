package org.firstinspires.ftc.teamcode.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Robot;

@TeleOp(name = "TeleOp")
@Disabled
public class TeleOperation extends LinearOpMode {
    org.firstinspires.ftc.teamcode.Robot robot;
    @Override
    public void runOpMode() {
        // INIT
        robot = new Robot(hardwareMap);
        boolean shooterOn = false;
        boolean descorerOn = false;

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        //START
        telemetry.addData("Status", "Running");
        telemetry.update();

        while (opModeIsActive()) {
            robot.follower.update();
            //ITERATIVE
            robot.drive(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);
            if (gamepad2.a) {
                robot.intake.setPower(-1);
            } else {
                robot.intake.setPower(gamepad1.right_bumper ? 0.7 : 0);
            }
            if (gamepad1.leftBumperWasPressed()) {
                shooterOn = !shooterOn;
                robot.setShooterOn(shooterOn);
            }
            robot.setIndexerOpen(gamepad1.right_trigger_pressed);
            if (gamepad1.xWasPressed()) {
                descorerOn = !descorerOn;
                robot.setDescorerOn(descorerOn);
            }
        }
        // DEINIT
    }
}
