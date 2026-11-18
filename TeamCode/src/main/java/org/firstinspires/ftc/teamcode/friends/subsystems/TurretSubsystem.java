package org.firstinspires.ftc.teamcode.friends.subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;
import commands.base.Subsystem;

public class TurretSubsystem implements Subsystem {
    private final CRServo turretServo1;
    private final CRServo turretServo2;
    private final DcMotorEx encoder;

    public TurretSubsystem(HardwareMap hardwareMap) {
        turretServo1 = hardwareMap.get(CRServo.class, "turret2");
        turretServo2 = hardwareMap.get(CRServo.class, "turret1");
        encoder = hardwareMap.get(DcMotorEx.class, "turretEncoder");
    }

    public void ManualTurret(double power) {
        power = Range.clip(power, -1.0, 1.0);
        turretServo1.setPower(power);
        turretServo2.setPower(power);
    }

    public double GetPos() { return encoder.getCurrentPosition(); }
    public double GetPower() { return turretServo1.getPower(); }
    public void SetPower(double power) {
        turretServo1.setPower(power);
        turretServo2.setPower((power));
    }
}
