package org.firstinspires.ftc.teamcode.friends.subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;
import commands.base.Subsystem;

public class TurretSubsystem implements Subsystem {
    private final CRServo turretServo1;
    private final CRServo turretServo2;
    private final DcMotorEx encoder;
    private final DigitalChannel homeSensor; //REV Touch Sensor in config
    private boolean homingSucceeded = false;

    enum TurretState{
        Homing,
        Ready,
        Fault
    }

    public TurretSubsystem(HardwareMap hardwareMap) {
        turretServo1 = hardwareMap.get(CRServo.class, "turret2");
        turretServo2 = hardwareMap.get(CRServo.class, "turret1");
        encoder = hardwareMap.get(DcMotorEx.class, "turretEncoder");
        homeSensor =hardwareMap.get(DigitalChannel.class, "switch");

        homeSensor.setMode(DigitalChannel.Mode.INPUT);
    }

    public void ManualTurret(double power) {
        SetPower(power);
    }

    public void SetPower(double power) {
        power = Range.clip(power, -1.0, 1.0);

        turretServo1.setPower(power);
        turretServo2.setPower(power);
    }

    public void Stop() {
        SetPower(0);
    }

    public double GetPos() { return encoder.getCurrentPosition(); }
    public double GetPower() { return turretServo1.getPower(); }
    public void SetHominngSuccess()
    {
        homingSucceeded = true;
    }



    public boolean IsAtHome() {
        return !homeSensor.getState();
        //False means the magnet is found
    }




}
