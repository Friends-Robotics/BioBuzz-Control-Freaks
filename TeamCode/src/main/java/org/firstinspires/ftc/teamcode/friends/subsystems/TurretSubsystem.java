package org.firstinspires.ftc.teamcode.friends.subsystems;

import com.pedropathing.revhub.localizers.Encoder;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import commands.base.Subsystem;

public class TurretSubsystem implements Subsystem {

    private final DcMotor turretMotor;
    private final Encoder encoder;

    public TurretSubsystem(HardwareMap hardwareMap)
    {
        turretMotor = hardwareMap.get(DcMotor.class,"turret");

        turretMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        turretMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        encoder = hardwareMap.get(Encoder.class, "turretEncoder");

    }

    public void ResetEncoder()
    {
        encoder.reset();
    }

    public void UpdateEncoder()
    {
        encoder.update();
    }




}
