package org.firstinspires.ftc.teamcode.friends.subsystems;

import com.pedropathing.revhub.localizers.Encoder;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;

import commands.base.Subsystem;

public class TurretSubsystem implements Subsystem {

    private final CRServo turretServo;
    private final Encoder encoder;

    public TurretSubsystem(HardwareMap hardwareMap) {
        turretServo = hardwareMap.get(CRServo.class, "turret");
        encoder = hardwareMap.get(Encoder.class, "turretEncoder");
    }

    public void ManualTurret(double power)
    {
        Range.clip(power, 0.1, 0.5);
        turretServo.setPower(power);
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
