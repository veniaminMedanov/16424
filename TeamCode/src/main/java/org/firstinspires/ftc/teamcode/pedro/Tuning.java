package org.firstinspires.ftc.teamcode.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.pedro.procedures.ForesightTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.MecanumTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.PinpointTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.Tests;

public class Tuning {
    @Tuner
    public static Procedure mecanumTuner() {
        return new MecanumTuner();
    }

    /*@Tuner
    public static Procedure tests() {
        return new Tests(hardwareMap -> new Mecanum(hardwareMap, Constants.drivetrainConfig), null, null);
    }*/

    @Tuner
    public static Procedure pinpointTuner() {
        return new PinpointTuner();
    }

    @Tuner
    public static Procedure tests() {
        return new Tests(hardwareMap -> new Mecanum(hardwareMap, org.firstinspires.ftc.teamcode.pedro.Constants.drivetrainConfig), (hardwareMap -> new PinpointLocalizer(hardwareMap, org.firstinspires.ftc.teamcode.pedro.Constants.localizerConfig)), () -> new Foresight(org.firstinspires.ftc.teamcode.pedro.Constants.foresightConfig));
    }

    @Tuner
    public static Procedure testForesight() {
        return new ForesightTuner((hardwareMap -> new PinpointLocalizer(hardwareMap, org.firstinspires.ftc.teamcode.pedro.Constants.localizerConfig)), (hardwareMap) -> new Mecanum(hardwareMap, Constants.drivetrainConfig));
    }
}
