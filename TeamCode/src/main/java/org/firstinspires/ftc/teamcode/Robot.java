package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.hardware.Servo.Direction.FORWARD;
import static com.qualcomm.robotcore.hardware.Servo.Direction.REVERSE;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

public class Robot {

  static double width = 16.176;
  static double length = 17.75;
  static double extensionLength = 19.857-length;
  static double fieldLength = 141.5;
  // Follower
  Follower follower;

  // Shooters
  DcMotorEx pollen;
  DcMotorEx nectar;

  // Indexers
  Servo leftIndexer;
  Servo rightIndexer;

  // Descorer
  Servo leftDescorer;
  Servo rightDescorer;

  // Intake
  DcMotorEx intake;

  // AprilTags
  AprilTagProcessor aprilTagProcessor;
  VisionPortal visionPortal;

  void drive(double forward, double strafe, double turn) {
    DrivePowers drivePowers = ManualDrive.fieldCentric(
      forward,
      strafe,
      turn,
      follower.pose().heading(),
      -Math.PI / 2
    );
    follower.manual(drivePowers);
  }

  void setShooterOn(boolean shooterOn) {
    pollen.setVelocity(shooterOn ? 1460 : 0);
    // nectar.setPower(shooterOn ? 0.45 : 0);
  }
  void setShooterOn(boolean shooterOn, double speed) {
    pollen.setVelocity(shooterOn ? speed : 0);
    // nectar.setPower(shooterOn ? 0.45 : 0);
  }

  void setIndexerOpen(boolean open) {
    leftIndexer.setPosition(open ? 0.65 : 0.3);
    // rightIndexer.setPosition(open ? 0.55 : 0.2);
  }

  void  setDescorerOn(boolean on) {
    leftDescorer.setPosition(on ? 0 : 0.6);
    rightDescorer.setPosition(on ? 0 : 0.6);
  }

  boolean isDistance(Pose pose, double distance) {
    return (
      pose.toVector2D().distance(follower.pose().toVector2D()) < distance &&
      Math.abs(
        Math.atan2(
          Math.sin(pose.heading() - follower.pose().heading()),
          Math.cos(pose.heading() - follower.pose().heading())
        )
      ) <
        Math.PI / 2
    );
  }

  // Init
  Robot(HardwareMap h) {
    // Follower
    PoseFactory p = PoseFactory.degrees();
    follower = Constants.create(h);
    //        follower.setPose(p.of(width/2, height/2, 90));
    follower.setPose(AutoPaths.init);
    // Shooters
    pollen = h.get(DcMotorEx.class, "pollenShooter");
    // nectar = h.get(DcMotorEx.class, "nectarShooter");
    pollen.setDirection(DcMotorSimple.Direction.FORWARD);
    // nectar.setDirection(DcMotorSimple.Direction.REVERSE);
    pollen.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    // nectar.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    //        pollen.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(55, 0,0, 13.3));
    pollen.setPIDFCoefficients(
      DcMotor.RunMode.RUN_USING_ENCODER,
      new PIDFCoefficients(70, 0, 0, 12.5)
    );
    // nectar.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(10, 3, 1, 0));

    // Indexers
    leftIndexer = h.get(Servo.class, "indexerLeft");
    // rightIndexer = h.get(Servo.class, "indexerRight");
    leftIndexer.setDirection(FORWARD);
    // rightIndexer.setDirection(Servo.Direction.REVERSE);
    setIndexerOpen(false);

    // Descorer
    leftDescorer = h.get(Servo.class, "leftDescorer");
    leftDescorer.setDirection(REVERSE);
    rightDescorer = h.get(Servo.class, "rightDescorer");
    rightDescorer.setDirection(FORWARD);
    setDescorerOn(false);

    // Intake
    intake = h.get(DcMotorEx.class, "intake");
    intake.setDirection(DcMotorSimple.Direction.FORWARD);
    intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

    // AprilTags
    aprilTagProcessor = new AprilTagProcessor.Builder()
      .setDrawTagID(true)
      .setDrawTagOutline(true)
      .setDrawAxes(true)
      .setDrawCubeProjection(true)
      .build();
    visionPortal = new VisionPortal.Builder()
      .setCamera(h.get(WebcamName.class, "Webcam 1"))
      .addProcessor(aprilTagProcessor)
      .build();
  }
}
