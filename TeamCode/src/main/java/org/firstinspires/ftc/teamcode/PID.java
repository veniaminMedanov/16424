package org.firstinspires.ftc.teamcode.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class PID extends LinearOpMode {
    DcMotorEx motor;
    Servo servo;
    double p = 0;
    double i = 0;
    double d = 0;
    double f = 10.2;
    @Override
    public void runOpMode() {
        // INIT
        motor = hardwareMap.get(DcMotorEx.class, "pollenShooter");
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        update();
        servo = hardwareMap.get(Servo.class, "indexerLeft");
        servo.setPosition(0.3);
        motor.setVelocity(1460);
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        //START
        telemetry.addData("Status", "Running");
        telemetry.update();

        while (opModeIsActive()) {
            //ITERATIVE
            if (gamepad1.dpadUpWasPressed()) {
                f += 0.1;
                update();
            }
            if (gamepad1.dpadDownWasPressed()) {
                f-= 0.1;
                update();
            }
            if (gamepad1.dpadRightWasPressed()) {
                p += 5;
                update();
            }
            if (gamepad1.dpadLeftWasPressed()) {
                p -= 5;
                update();
            }
            servo.setPosition(gamepad1.a ? 0.65 : 0.3);

            telemetry.addData("velocity", motor.getVelocity());
            telemetry.addData("p", p);
            telemetry.addData("i", i);
            telemetry.addData("d", d);
            telemetry.addData("f", f);
            telemetry.update();
        }
        //DEINIT
    }
    void update() {
        motor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(p, i, d, f));
    }
}
