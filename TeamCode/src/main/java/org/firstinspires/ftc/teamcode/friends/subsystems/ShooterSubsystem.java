package org.firstinspires.ftc.teamcode.friends.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

import Utils.Math;
import commands.base.Subsystem;

public class ShooterSubsystem implements Subsystem {

    private DcMotorEx shooterMotor1;
    private DcMotorEx shooterMotor2;
    private Servo hood;

    private final double FEEDER_UP_POSITION = 0.45;
    private final double FEEDER_DOWN_POSITION = 0.0;
    
    public ShooterSubsystem(com.qualcomm.robotcore.hardware.HardwareMap hardwareMap) {
        shooterMotor1 = hardwareMap.get(DcMotorEx.class, "Shooter1");
        shooterMotor2 = hardwareMap.get(DcMotorEx.class, "Shooter2");

        hood = hardwareMap.get(Servo.class, "hood");
    }

    public void setPower(double power) {
        shooterMotor1.setPower(power);
        shooterMotor2.setPower(power);
    }

    public double getRPM() {
        return (getVelocity() * 60.0) / 28.0;
    }

    public double getVelocity() {
        return (shooterMotor1.getVelocity() + shooterMotor2.getVelocity()) / 2.0;
    }

    private double[] hoodAngles = {15,25,35,45,55};
    private double[] servoPositions = {0.20,0.35,0.50,0.65,0.80};

    public double GetServoPositions(double targetAngle)
    {
        if (targetAngle <= hoodAngles[0])
            return servoPositions[0];

        if(targetAngle >= hoodAngles[hoodAngles.length - 1])
            return servoPositions[servoPositions.length - 1];

        for(int i = 0; i< hoodAngles.length -1; i++)
        {
            if(targetAngle >= hoodAngles[i] && targetAngle <= hoodAngles[i + 1])
            {
                double angle1 = hoodAngles[i];
                double angle2 = hoodAngles[i + 1];

                double position1 = servoPositions[i];
                double position2 = servoPositions[i + 1];

                double t = (targetAngle - angle1) / (angle2 - angle1);

                return Math.lerp(position1, position2, t);
            }
        }

        return servoPositions[0];
    }


    public double getCurrent(CurrentUnit currentUnit) {
        return shooterMotor1.getCurrent(currentUnit)
                + shooterMotor2.getCurrent(currentUnit);
        
    }

}
