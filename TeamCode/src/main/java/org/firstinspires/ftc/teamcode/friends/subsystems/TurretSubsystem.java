package org.firstinspires.ftc.teamcode.friends.subsystems;

import com.pedropathing.revhub.localizers.Encoder;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;

import commands.base.Subsystem;

public class TurretSubsystem implements Subsystem {

    private final CRServo turretServo;
    private final DcMotorEx encoder;

    public TurretSubsystem(HardwareMap hardwareMap) {
        turretServo = hardwareMap.get(CRServo.class, "turret");
        encoder = hardwareMap.get(DcMotorEx.class, "turretEncoder");
    }

    public void ManualTurret(double power) {
        power = Range.clip(power, -1.0, 1.0);
        turretServo.setPower(power);
    }

    public double GetPos() {return encoder.getCurrentPosition();}
    public double GetPower() {return turretServo.getPower();}
    public void SetPower(double power) {turretServo.setPower(power);}




}
